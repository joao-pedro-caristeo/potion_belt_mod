package com.caristeo.potionbelt.belt;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

final class MagicGulpTest {
    @Test
    void reducesPotionUseTimeByTwentyPercentPerLevel() {
        assertEquals(32, MagicGulp.adjustedUseDuration(32, 1.0, 0));
        assertEquals(26, MagicGulp.adjustedUseDuration(32, 1.0, 1));
        assertEquals(20, MagicGulp.adjustedUseDuration(32, 1.0, 2));
        assertEquals(13, MagicGulp.adjustedUseDuration(32, 1.0, 3));
    }

    @Test
    void respectsConfigurationAndSafeBounds() {
        assertEquals(64, MagicGulp.adjustedUseDuration(32, 2.0, 0));
        assertEquals(4, MagicGulp.adjustedUseDuration(32, 0.25, 3));
        assertEquals(13, MagicGulp.adjustedUseDuration(32, 1.0, 99));
        assertEquals(32, MagicGulp.adjustedUseDuration(32, 1.0, -5));
    }
}
