package com.caristeo.potionbelt.loot;

import java.util.OptionalInt;

public final class MagicGulpLootDistribution {
    private MagicGulpLootDistribution() {}

    public static OptionalInt selectLevel(double roll, Chances chances) {
        double cursor = percent(chances.level3Percent());
        if (roll < cursor) return OptionalInt.of(3);
        cursor += percent(chances.level2Percent());
        if (roll < cursor) return OptionalInt.of(2);
        cursor += percent(chances.level1Percent());
        return roll < cursor ? OptionalInt.of(1) : OptionalInt.empty();
    }

    private static double percent(double value) {
        return value / 100.0;
    }

    public record Chances(boolean enabled, double level1Percent, double level2Percent, double level3Percent) {}
}
