package com.caristeo.potionbelt.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class CommonConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue PARTICLES, ALLOW_SPRINTING, ALLOW_IN_COMBAT, ALLOW_MODDED;
    public static final ModConfigSpec.IntValue COOLDOWN_TICKS;
    public static final ModConfigSpec.DoubleValue DURATION_MULTIPLIER;
    static {
        ModConfigSpec.Builder b = new ModConfigSpec.Builder();
        PARTICLES = b.define("particles", true);
        DURATION_MULTIPLIER = b.defineInRange("durationMultiplier", 1.0, 0.25, 4.0);
        ALLOW_MODDED = b.define("allowModdedPotionsFromTag", true);
        COOLDOWN_TICKS = b.defineInRange("activationCooldownTicks", 5, 1, 100);
        ALLOW_SPRINTING = b.define("allowWhileSprinting", true);
        ALLOW_IN_COMBAT = b.define("allowWhileInCombat", true);
        SPEC = b.build();
    }
    private CommonConfig() {}
}
