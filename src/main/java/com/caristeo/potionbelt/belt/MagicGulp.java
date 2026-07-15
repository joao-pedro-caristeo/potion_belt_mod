package com.caristeo.potionbelt.belt;

public final class MagicGulp {
    private static final double REDUCTION_PER_LEVEL = 0.20;
    private static final int MAX_LEVEL = 3;
    private static final int MINIMUM_DURATION_TICKS = 4;

    private MagicGulp() {}

    public static int adjustedUseDuration(int baseDuration, double configMultiplier, int enchantmentLevel) {
        int level = Math.clamp(enchantmentLevel, 0, MAX_LEVEL);
        double enchantmentMultiplier = 1.0 - REDUCTION_PER_LEVEL * level;
        return Math.max(MINIMUM_DURATION_TICKS, (int)Math.ceil(baseDuration * configMultiplier * enchantmentMultiplier));
    }
}
