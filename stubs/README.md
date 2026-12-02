// Compile-time stand-ins for third-party plugin APIs that GadgetsMenu integrates
// with but does not ship.
//
// GadgetsMenu is a soft-dependency plugin: every integration (Vault, PlayerPoints,
// LibsDisguises, iDisguise, DecentHolograms, TokenManager, CoinsAPI,
// ExcellentEconomy, CloudNet) is guarded by a plugin-present check and only
// touched through these types at runtime.
//
// Only the members the plugin actually calls are declared here, and only the
// signatures it calls them with. This module is `compileOnly` everywhere: it is
// never packaged into the plugin jar and never wins over a real plugin on the
// server classpath.
//
// net.minecraft.util.ARGB is the one exception that is not a plugin: it is a
// colour helper introduced in modern Paper, used by ParticleEffect for the
// 1.21.4+ particle API path.
package com.yapzhenyie.GadgetsMenu.stubs;
