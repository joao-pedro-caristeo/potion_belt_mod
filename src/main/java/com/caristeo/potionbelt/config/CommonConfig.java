package com.caristeo.potionbelt.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class CommonConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue PARTICLES, ALLOW_SPRINTING, ALLOW_IN_COMBAT, ALLOW_MODDED;
    public static final ModConfigSpec.IntValue COOLDOWN_TICKS;
    public static final ModConfigSpec.DoubleValue DURATION_MULTIPLIER;
    public static final LootConfig VILLAGE_CLERIC_LOOT;
    public static final LootConfig STRONGHOLD_LIBRARY_LOOT;
    public static final LootConfig TRIAL_CHAMBERS_LOOT;
    public static final LootConfig WOODLAND_MANSION_LOOT;
    public static final LootConfig ANCIENT_CITY_LOOT;
    static {
        ModConfigSpec.Builder b = new ModConfigSpec.Builder();
        PARTICLES = b.define("particles", true);
        DURATION_MULTIPLIER = b.defineInRange("durationMultiplier", 1.0, 0.25, 4.0);
        ALLOW_MODDED = b.define("allowModdedPotionsFromTag", true);
        COOLDOWN_TICKS = b.defineInRange("activationCooldownTicks", 100, 1, 1200);
        ALLOW_SPRINTING = b.define("allowWhileSprinting", true);
        ALLOW_IN_COMBAT = b.define("allowWhileInCombat", true);
        b.push("magicGulpLoot");
        VILLAGE_CLERIC_LOOT = loot(b, "villageCleric", 6.0, 0.75, 0.0, false);
        STRONGHOLD_LIBRARY_LOOT = loot(b, "strongholdLibrary", 7.0, 2.0, 0.25, true);
        TRIAL_CHAMBERS_LOOT = loot(b, "trialChambers", 5.0, 1.5, 0.5, true);
        WOODLAND_MANSION_LOOT = loot(b, "woodlandMansion", 4.0, 1.0, 0.35, true);
        ANCIENT_CITY_LOOT = loot(b, "ancientCity", 3.0, 1.0, 0.75, true);
        b.pop();
        SPEC = b.build();
    }

    private static LootConfig loot(ModConfigSpec.Builder builder, String name, double level1, double level2,
                                   double level3, boolean allowLevel3) {
        builder.push(name);
        ModConfigSpec.BooleanValue enabled = builder.define("enabled", true);
        ModConfigSpec.DoubleValue first = chance(builder, "level1ChancePercent", level1);
        ModConfigSpec.DoubleValue second = chance(builder, "level2ChancePercent", level2);
        ModConfigSpec.DoubleValue third = builder.defineInRange(
                "level3ChancePercent", level3, 0.0, allowLevel3 ? 100.0 : 0.0);
        builder.pop();
        return new LootConfig(enabled, first, second, third);
    }

    private static ModConfigSpec.DoubleValue chance(ModConfigSpec.Builder builder, String name, double value) {
        return builder.defineInRange(name, value, 0.0, 100.0);
    }

    public record LootConfig(ModConfigSpec.BooleanValue enabled,
                             ModConfigSpec.DoubleValue level1Percent,
                             ModConfigSpec.DoubleValue level2Percent,
                             ModConfigSpec.DoubleValue level3Percent) {}
    private CommonConfig() {}
}
