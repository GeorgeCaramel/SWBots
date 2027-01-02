# SkyWarsBots

> **当前构建版本：v1.4.0（练习靶子 + 中岛搭桥）**
> 流程：本岛按最近未开箱子做本地网格 A* 寻路（`LocalNavigator`）拿武器、护甲与桥块（`ItemUtils.lootBridgeBlocks`）→ 桥块 ≥24 转 `BRIDGE_TO_MID`，由 `SimpleBridge` 潜行单格放置前往中岛地面（遇实心地面直接走、连通即停搭）→ 上中岛后用可行走部分路径追击真人（`COMBAT`），不再因隔虚空原地卡住。同时修复了 `VanillaActionService.placeBlock` 法线点积写反导致侧搭被拒的问题。详细运行记录见 `plugins/SkyWarsBots/botdebug.log`。

SkyWarsBots 是一个面向 **Paper/Spigot 1.8.8** 的 SkyWars 假人补位插件。它会创建真实的 NMS 假人实体，并尽量让假人像普通玩家一样参与 HSkyWars 对局：加入竞技场、等待开局、开箱、拾取装备、搭路、战斗、追击、吃食物、撤退和死亡退出。

> 本项目强绑定 Minecraft 1.8.8 的 `v1_8_R3` NMS/CraftBukkit，不适用于其他服务端版本。

## 功能特性

- 使用 NMS `EntityPlayer` 创建假人，附近玩家可以看到实体、名称、装备和动作。
- 通过反射集成 **HSkyWars**，假人可作为真实竞技场成员加入对局。
- `/swbots full` 自动补齐竞技场人数，直到达到配置目标或竞技场上限。
- 支持等待/倒计时阶段真实玩家退出后的自动补位。
- 假人会开箱、装备更好的武器/护甲、拾取方块/食物/雪球/鸡蛋。
- 假人会消耗开箱获得的方块搭路；默认不会凭空生成方块。
- 假人具备战斗、追击、游走、低血吃食物、残血撤退等状态。
- 内置简化物理：重力、碰撞、击退、虚空死亡，避免穿墙和悬空。
- 共享"已开箱"记忆，避免多个假人重复打开同一个箱子。
- 支持 `/swbots list` 查看假人状态、生命、方块、食物/弹射物和坐标。
- 支持 `/swbots clear` 清除所有假人。

## 环境要求

- Minecraft 服务端：**Paper/Spigot 1.8.8**
- Java：**Java 8**
- 服务端 NMS：`v1_8_R3`
- HSkyWars：竞技场集成需要；未安装时插件可生成独立假人，但不会加入 HSkyWars 对局
- `plugin.yml` 中声明了 `Vault`、`PlaceholderAPI` 为 softdepend，但当前版本代码未直接使用它们

## 安装

1. 将本项目编译为 jar，并放入服务端 `plugins/` 目录。
2. 安装并启用 **HSkyWars**。
3. 启动服务器，插件会生成 `plugins/SkyWarsBots/config.yml`。
4. 按需修改配置。
5. 重启服务器使配置生效。
6. 进入一个等待中的 SkyWars 竞技场，或直接执行：

```text
/swbots full
```

## 命令与权限

| 命令 | 说明 |
| --- | --- |
| `/swbots full` | 向当前所在竞技场，或最佳可加入的等待中竞技场补充假人 |
| `/swbots clear` | 清除所有假人，并从竞技场中移除 |
| `/swbots list` | 列出当前所有假人及其状态 |

权限：

```yaml
swbots.admin
```

默认仅 OP 拥有。命令支持 Tab 补全。

### `/swbots full` 行为

- 如果命令发送者在某个 HSkyWars 竞技场中，会优先补该竞技场。
- 否则优先选择可加入的 `SOLO` 竞技场，其次选择 `RANKED` 竞技场。
- 目标人数会被以下值截断：
  - 竞技场自身的 `maxPlayers`
  - `max-total-players`
  - `max(target-players, 竞技场 min_players)`
- 不会让竞技场人数超过上限，也不会低于当前人数。
- 如果竞技场已满、状态不允许补位、没有可用假人名称、没有生成位置，或 HSkyWars 拒绝加入，会在命令反馈和日志中说明原因。

## 配置

配置文件：`plugins/SkyWarsBots/config.yml`

| 配置项 | 默认值 | 说明 |
| --- | --- | --- |
| `max-total-players` | `16` | 单个竞技场总人数上限，包含服主、真实玩家和 Bot |
| `target-players` | `16` | `/swbots full` 的补位目标人数 |
| `auto-refill-on-quit` | `true` | 真实玩家退出后是否自动补位 |
| `refill-delay-ticks` | `60` | 退出后延迟多少 tick 检查补位 |
| `infinite-bridge-blocks` | `false` | `true` 时 Bot 使用无限方块搭路；`false` 时必须先从箱子获得方块 |
| `hunt-chance` | `0.10` | 已装备武器和护甲的 Bot 每次决策时主动寻战的概率 |

示例：

```yaml
max-total-players: 16
target-players: 16
auto-refill-on-quit: true
refill-delay-ticks: 60
infinite-bridge-blocks: false
hunt-chance: 0.10
```

> 修改配置后建议重启服务器，而不是依赖 `/reload`。

## Bot 行为说明

Bot 状态包括：

- **开箱**：寻找 7 格内未开过的箱子，分阶段接近、面向、开盖、拿取、关盖。
- **搭路**：拥有足够方块后向中心岛或目标方向搭路。
- **战斗**：发现近距离敌人后进入战斗，使用近战、弹射物和走位。
- **追击**：装备基础武器和护甲后，按 `hunt-chance` 概率主动追击玩家。
- **游走**：没有可开箱子、方块不足或暂时没有目标时在岛上移动。

### 开箱

- 会触发 `PlayerInteractEvent`，以便 HSkyWars 像对真实玩家一样懒填充箱子。
- 会打开箱子容器视图，并播放开盖/关盖动画。
- 优先拿更好的剑和护甲，其次拿方块、雪球/鸡蛋、食物。
- 已经拿走的物品会从箱子中移除；不拾取珍珠、药水、弓等当前不使用的物品。
- 一个箱子被某个 Bot 标记为已开箱后，其他 Bot 不会重复打开。
- 如果箱子无法到达，Bot 会尝试跳跃、绕路，多次失败后暂时忽略该箱子。

### 搭路

- 默认 `infinite-bridge-blocks: false`，Bot 必须先从箱子中取得方块。
- 达到至少 16 个方块后，Bot 会倾向于向中心岛搭路。
- 搭路时会潜行并检查边缘支撑，避免直接掉入虚空。
- 方块不足时不会继续搭路。

### 战斗

- 近战攻击距离约 3.4 格。
- 攻击有冷却和反应延迟，并有一定概率故意空刀，模拟真人。
- 低血量时会吃食物；极低血量时会尝试撤退。
- 中距离会投掷雪球或鸡蛋。
- 被攻击时会受到击退，击退期间 AI 暂停。
- 会检查视线；被墙挡住时不会隔墙攻击。

### 开局突袭

- 无武器 Bot 在开局前 600 tick 内靠近玩家时，有 10% 概率主动攻击。
- 每局最多 2 个 Bot 可以获得开局突袭名额。

### 死亡与退出

- 假人死亡后会被移除。
- 如果假人仍在竞技场成员列表中，会通过 HSkyWars 移除，让 HSkyWars 正常执行胜负检查。
- 非竞技场模式下的假人死亡后会尝试重生。

## 工作原理

- 假人使用 `EntityPlayer` 创建并加入 NMS 世界，附近玩家会通过实体追踪看到它。
- 假人没有真实网络连接，因此插件使用一个 `EmbeddedChannel` 让 `isDisconnected` 等检查通过，但不会真正发包。
- 假人不会被世界正常 tick，插件每 tick 手动推进其物理和 AI。
- 加入 HSkyWars 时调用其 `Arena#addPlayer(Player)`，使假人成为竞技场成员。
- 开箱时模拟右键交互，触发 HSkyWars 的箱子填充逻辑。
- 插件通过反射读取 HSkyWars 的竞技场状态、玩家列表、出生点和成员资格，因此不需要在编译时直接依赖 HSkyWars jar。

## 注意事项与限制

- **仅支持 1.8.8 Paper/Spigot + `v1_8_R3`**，跨版本不可用。
- 假人不是真实客户端，不具备完整客户端行为。
- 假人会出现在 Tab 列表和实体追踪中。
- Bot 之间互为敌人，不会共享资源；但会共享"箱子已开"记忆。
- 自动补位只对执行过 `/swbots full` 且仍处于等待/倒计时阶段的竞技场生效。
- 自动补位要求竞技场中仍有真实玩家；空竞技场不会自动补满。
- `max-total-players` 包含真实玩家和 Bot，配置时不要只按 Bot 数量估算。
- 默认情况下 Bot 需要开箱获得方块才能搭路；如果希望 Bot 始终能搭路，可设置 `infinite-bridge-blocks: true`。
- 请在允许使用假人的服务器中使用。假人补位可能影响服务器规则和玩家体验。

## 故障排查

| 现象 | 可能原因与处理 |
| --- | --- |
| 日志提示 `HSkyWars not found` | 未安装或未启用 HSkyWars；安装并重启服务器 |
| 日志提示 `Could not hook into HSkyWars` | HSkyWars 版本类路径不匹配，或缺少其依赖 |
| Bot 生成后不动 | 可能仍在 `WAITTING` 笼子中等待开局；检查是否进入 `INGAME` |
| Bot 不加入竞技场 | 竞技场状态不是 `WAITTING`/`STARTING`，或已满，或 HSkyWars 拒绝 `addPlayer` |
| 箱子总是空的 | HSkyWars 版本不兼容，未触发其箱子填充逻辑 |
| Bot 不搭路 | 默认需要从箱子获得至少 16 个方块；或开启 `infinite-bridge-blocks` |
| 补位人数不足 | 检查 `max-total-players`、`target-players`、竞技场 `maxPlayers` 和当前状态 |
| Bot 被卡住 | 插件会尝试跳跃和绕路；复杂地形仍可能失败 |
| 修改配置不生效 | 重启服务器，不要只执行 `/reload` |

## 项目结构

```text
src/main/java/com/example/swbots/
├── SkyWarsBots.java        # 插件入口
├── Bot.java                # 单个假人的 AI、物理、开箱、战斗、搭路
├── BotManager.java         # 假人管理、补位、自动补位、箱子共享记忆
├── BotCommand.java         # /swbots 命令
├── FakePlayerFactory.java  # NMS 假人创建、传送、移除
├── HSkyWarsHook.java       # HSkyWars 反射桥接
└── Settings.java           # 配置加载

src/main/java/com/utils/
├── BlockUtils.java         # 方块碰撞/箱子判断
├── LocationUtils.java      # 距离、朝向、方块坐标工具
├── MathUtils.java          # clamp 工具
└── StringUtils.java        # 异常根因消息工具
```

## 构建

使用你的构建环境将项目编译为 jar，并确保编译 classpath 包含 1.8.8 服务端的 CraftBukkit/NMS 依赖。若项目使用 Maven，可执行：

```bash
mvn package
```

将生成的 jar 放入服务端 `plugins/` 目录即可。
