# SkyWarsBots

> **当前版本：v1.7.5**
> **服务端要求：Minecraft 1.8.8 PaperSpigot / Spigot（NMS `v1_8_R3`）**
> **适配插件：HSkyWars（当前按 2.0.7 反编译适配）**

SkyWarsBots 是一个空岛战争（SkyWars）服务端假人插件。它通过 NMS `EntityPlayer` 创建服务端假人实体（不是外部客户端机器人），让假人进入 HSkyWars 对局，执行开箱搜刮、拿装备与桥块、搭桥去中岛和近身战斗等行为，可用于竞技场补位或给真人当练习对手。

插件不内置反作弊，不做数据包注入或绕过服务端规则的机制；攻击、方块放置和右键交互走服务端接口并触发对应的 Bukkit 事件。

---

## 功能特性

### 补位与假人生命周期
- 使用 NMS `EntityPlayer` 加假连接创建假人，附近玩家能看到其实体、名字、装备与挥击动作，假人参与碰撞与伤害结算。
- 通过反射调用 HSkyWars 的 `Arena#addPlayer` 加入对局（`plugin.yml` 中 `HSkyWars` 为 `softdepend`；未安装或反射失败时只生成独立假人，不加入竞技场胜负流程）。
- `/swbots full` 补满竞技场至目标人数；支持真人退出后自动补位（只对执行过 `full` 且仍有真人的等待中竞技场生效）。
- 清人（`/swbots clear`）与插件关闭时走静默解绑，不触发 HSkyWars 的 `removePlayer/checkWin`，避免清人时误判真人胜利。
- 正常战死保留 HSkyWars 死亡结算与胜负判断，随后延迟清理假人实体和残留的观察者缓存，防止幽灵实体。
- 死亡掉落物在真实死亡点掉落：**掉进虚空死亡时装备直接随虚空吞噬**，不会回收到安全岛面上。

### 本岛优先开箱与重试
- **先搜箱再决定去向**：优先搜本岛的未开箱子；本岛没有可选箱之后，有桥块（≥2 块）就去搭桥到中岛或箱子多的岛找更好装备，桥块不足再转入战斗。
- **贴合 HSkyWars 懒加载开箱**：模拟右键触发 `PlayerInteract` 事件链，由 HSkyWars 首次开箱监听器生成 `ChestGame` 并填充物品；不会绕过它直接改原生箱子库存。
- **保持箱盖开启、不重复刷物**：拿完物资后调用 `ChestGame.open(true)` 保持箱盖开启（不关盖、不把空箱重新填满），并用 `ChestLocator` 共享已搜记录加 `hasChestGame` 排除本局已开过的箱子，多只 Bot 不会反复开关同一箱。
- **没拿到装备就移位重开（最多 5 次）**：单次开箱没拿到更好的武器/护甲（或库存未成功生成）时，小幅侧移 0.6–1 秒后再次右键，**每只箱子最多尝试 5 次**；拿到装备或满 5 次才正式跳过该箱。
- **移动时间最多 10 秒**：走向单个目标箱累计移动超过 200 tick（10 秒）仍未进入开箱距离，自动放弃该箱换下一个（日志 `CHEST_MOVE_TIMEOUT`）。
- 拾取时会对比并替换更好的武器/护甲，同时拿桥块、金苹果/食物和雪球/鸡蛋。

### 作战倾向与战斗
- 三种作战倾向按权重随机抽取，默认：**内斗打其它 Bot 75%**、**打真人 5%**、**当傻子（附近闲逛/看风景）20%**（傻子权重 = 100 − 前两项之和）。
- **每 60 秒重新随机选择一次**：在主循环统一计时（1200 tick），不受当前处于开箱、搭桥还是战斗状态影响，因此抽到傻子的 Bot 最多傻 60 秒就会重新随机。
- 遵循 1.8 战斗机制（无 1.9 攻击冷却条）：攻击间隔 `10–14 tick`，攻击距离上限 `3.0` 格（按眼位到目标碰撞箱最近点计算，需视线畅通）。
- 偏好近战距离由 `minReach` / `maxReach` 配置（限制在 1.5–3.0 格之间），战斗中带侧移环绕、记仇反击、雪球/鸡蛋中距投掷和低血吃食物/金苹果。

### 击退与防坠落虚空
- **服务端击退物理**：原版对玩家型实体主要通过发包给客户端模拟击退，假人收不到包，因此插件在 Bot 受击时直接在服务端写入击退初速（水平约 0.42、竖直约 0.40），按原版空气/地面阻力衰减与重力积分，通过 `PlayerMoveEvent` 碰撞位移。
- **空中不乱游**：被击退飞在空中且击退速度尚未衰减时，不叠加自身移动输入，Bot 按击退抛物线飞出；正常跳跃和跳搭不受影响。
- **防自走虚空护栏**：
  - 地面追击/找箱移动在落脚点无支撑时会沿安全轴滑步或停步。
  - 往下跳追击仅在目标水平距离与高差都在 6 格以内、且起跳点正下方/前方落点确认有实体地面时触发，跳下后不做长距离空中横漂。
  - 空中快速下落期间不启动搭桥或原地垫砖。

### 搭桥、跳搭与爬楼梯（`SimpleBridge`）
- 默认消耗背包里真实拿到的桥块走原版 `ItemStack.placeItem` 放置链（触发方块放置事件并扣物品），也可配置开启无限桥块。
- 支持朝目标方向的斜向主轴架桥、1 格地形台阶直接跳/走上去、断桥处跳跃搭路（跳搭）自救，以及目标比自身高或遇高墙时**原地起跳往脚底垫砖向上搭**。
- 半砖和楼梯按半格高度识别碰撞，设置 NMS 实体 `stepHeight` 为 0.6，让 Bot 直接走上楼梯/半砖而不是乱跳或误判卡墙。

---

## 环境要求与部署

- Java：8（字节码目标 Java 8）
- 服务端：1.8.8 Spigot / PaperSpigot（`v1_8_R3`），其他版本 NMS 不兼容
- 安装：
  1. 编译得到 `target/SkyWarsBots.jar`。
  2. 在**关服状态**下复制覆盖到服务器的 `plugins/SkyWarsBots.jar`。
  3. 启动服务器，确认控制台显示 `Enabling SkyWarsBots v1.7.5`。
  4. 配置文件位于 `plugins/SkyWarsBots/config.yml`。配置只在启动时读取一次，修改后需重启服务器生效（无 `/reload` 子命令）。

## 命令与权限

权限节点：`swbots.admin`（默认仅 OP，支持 Tab 补全）。

| 命令 | 说明 |
| --- | --- |
| `/swbots full` | 向当前所在或最佳可加入的等待中竞技场补齐假人 |
| `/swbots clear` | 清除所有假人（静默解绑，不触发胜负结算） |
| `/swbots list` | 查看所有假人的状态、血量、方块与坐标 |

## 配置项说明

`Settings` 与 `Config` 实际读取并生效的主要配置键：

| 配置键 | 默认值 | 说明 |
| --- | --- | --- |
| `max-total-players` | `16` | 单个竞技场总人数上限（含真人和假人） |
| `target-players` | `16` | `/swbots full` 补位目标人数 |
| `auto-refill-on-quit` | `true` | 真人退出后自动补位 |
| `refill-delay-ticks` | `60` | 退出后延迟多少 tick 检查补位 |
| `infinite-bridge-blocks` | `false` | `true` 时搭桥不消耗背包方块 |
| `hunt-chance` | `0.10` | 保留参数（当前精简战斗流程主要由作战倾向和目标筛选接管） |
| `minReach` | `1.5` | 近战偏好距离下限，夹在 `[1.5, 3.0]` |
| `maxReach` | `3.0` | 近战偏好距离上限，夹在 `[minReach, 3.0]` |
| `bot-infight-percent` | `75` | 内斗权重（0–100） |
| `bot-human-percent` | `5` | 打真人权重，不超过 `100 - bot-infight-percent`；剩余即傻子权重 |
| `update.max-active-bots` | `16` | 单 tick 驱动的最大假人数量（位于 YAML 的 `update:` 段下） |

> 注意：`config.yml` 中沿用了早期版本的 `loot:`、`bridge:`、`combat:`、`path:`、`schedule-rules:` 等段落。当前精简后的 `Bot` 主流程**不读取**其中的 CPS 区间、会话时长、撤退血量等参数，改它们不会生效，请以上表核心键为准。
> 另外 `Scheduler` 中 `max-active-bots`（位于 `update:` 段，默认 16）限制单 tick 驱动的 Bot 名额；`decision-interval-ticks` 传入的节流开关目前未被 `Bot.tickFrame` 使用，因此建议保持 `max-active-bots` 不小于场上 Bot 数。

## 调试日志 `botdebug.log`

文件位置：`plugins/SkyWarsBots/botdebug.log`。
每次插件启用时重写该文件（UTF-8、逐行实时写入），记录精确 tick、Bot 名、阶段标签与坐标。

| 日志标签 | 用途 |
| --- | --- |
| `STATE` / `HEARTBEAT` | 状态机切换 / 每 20 tick 状态快照 |
| `MOOD` | 倾向抽取结果与下次重抽时间（每 60 秒一次） |
| `LOOT_RESULT` / `CHEST_RETRY_MOVE` | 开箱收获汇总 / 未拿装备时移位重试 |
| `CHEST_MOVE_TIMEOUT` | 前往箱子超过 10 秒主动换箱 |
| `BRIDGE_PLACE_OK` / `BRIDGE_PLACE_FAIL` | 搭桥放置结果统计 |
| `BRIDGE_STEP_UP` / `BRIDGE_PILLAR_PLACE` | 跳上地形台阶 / 往脚底垫砖 |
| `DIRECT_KB` | 受击写入的直接击退向量 |
| `VOID_EDGE_STOP` / `VOID_FALL` | 边缘护栏拦截 / 掉入虚空（Y<0） |
| `DEATH_DROPS` | 死亡掉落堆数与实际撒落位置（含是否随虚空吞噬提示） |

## 项目结构

```text
src/main/java/com/example/swbots/
├── SkyWarsBots.java        # 插件主类入口
├── Scheduler.java          # 主循环驱动与异常隔离
├── Bot.java                # 假人状态机：搜箱、搭桥、战斗、物理与防虚空
├── BotManager.java         # 假人生成/清理、补位、死亡掉落与事件监听
├── BotCommand.java         # /swbots 命令处理
├── SimpleBridge.java       # 架桥、跳搭、台阶与向上垫砖
├── LocalNavigator.java     # 网格 A* 局部寻路
├── ChestLocator.java       # 箱子缓存与已搜去重
├── HSkyWarsHook.java       # HSkyWars 反射桥接（含 ChestGame 读取与 open(true)）
├── VanillaActionService.java # 移动/放置/攻击/开箱事件校验与执行
├── Config.java / Settings.java # 配置加载
└── nms/                    # NMS 封装（BotBody、NmsActionGateway 等）

src/main/java/com/utils/     # 物品装备对比、方块与碰撞高度检查、坐标工具
```

## 构建

项目使用 Maven（编译目标 Java 8）：

```bash
mvn clean package
```

构建产物：`target/SkyWarsBots.jar`。核心逻辑测试位于 `src/test/java/com/example/swbots/CoreLogicTest.java`（JUnit 4），可在本地直接运行。

## 已知限制与注意事项

- 当前是斜向贪心轴向窄桥，复杂折返地形下桥面可能出现侧枝（宽度和走向不像规整直桥），后续如需美观桥体可再做单前沿脊线重构。
- 太深的坑洞多层平台若需连续下落超过 A* 单步高度，部分深坑箱会被判为不可达并跳过（会优先搜其它本岛箱）。
- 第三方附属插件（例如按在线列表判胜、定时改观察者等逻辑）如果只看真人列表，可能把假人忽略；插件内已做部分兼容保护，但彻底解决需调整对应第三方插件配置或逻辑。
- 假人只存在于服务端，不会主动连接你的客户端；请确保在允许的测试/自有服务器环境使用。
