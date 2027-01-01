package com.axeelheaven.spigot.api;

/**
 * Compile-time stub of HSkyWars' optional party library.
 *
 * <p>HSkyWars exposes {@code public PartyAPI getPartyAPI()} on its main
 * class, so resolving that class' method table - which any reflection call
 * such as {@code Class#getMethod} does - requires this type to be loadable.
 * The real library is not shipped with this server and the party feature is
 * disabled, so HSkyWars itself never touches these code paths; without a
 * loadable class, however, integrating plugins fail with
 * {@code NoClassDefFoundError} during signature resolution.</p>
 *
 * <p>This stub only satisfies signature resolution. If the party feature were
 * ever enabled and actually invoked, calls would fail loudly with
 * {@link NoSuchMethodError} instead of breaking classloading - which is the
 * signal to install the real library.</p>
 */
public class PartyAPI {
}
