package com.caristeo.potionbelt.loot;

import org.junit.jupiter.api.Test;

import java.util.OptionalInt;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class MagicGulpLootModifierTest {
    private static final int SIMULATIONS = 100_000;

    @Test
    void levelsAreMutuallyExclusiveAtExactChanceBoundaries() {
        var chances = new MagicGulpLootDistribution.Chances(true, 6.0, 0.75, 0.25);
        assertEquals(3, MagicGulpLootDistribution.selectLevel(0.0, chances).orElseThrow());
        assertEquals(2, MagicGulpLootDistribution.selectLevel(0.0025, chances).orElseThrow());
        assertEquals(1, MagicGulpLootDistribution.selectLevel(0.0100, chances).orElseThrow());
        assertEquals(OptionalInt.empty(), MagicGulpLootDistribution.selectLevel(0.0700, chances));
    }

    @Test
    void villageCanNeverSelectLevelThree() {
        var village = new MagicGulpLootDistribution.Chances(true, 6.0, 0.75, 0.0);
        Random random = new Random(0xBEEFL);
        for (int i = 0; i < SIMULATIONS; i++) {
            assertTrue(MagicGulpLootDistribution.selectLevel(random.nextDouble(), village).orElse(0) != 3);
        }
    }

    @Test
    void configuredRatesRemainCloseAcrossEveryTargetLootTable() {
        assertRates("village_cleric", new MagicGulpLootDistribution.Chances(true, 6.0, 0.75, 0.0), 1L);
        assertRates("stronghold_library", new MagicGulpLootDistribution.Chances(true, 7.0, 2.0, 0.25), 2L);
        assertRates("trial_vault", new MagicGulpLootDistribution.Chances(true, 5.0, 1.5, 0.0), 3L);
        assertRates("ominous_trial_vault", new MagicGulpLootDistribution.Chances(true, 5.0, 1.5, 0.5), 4L);
        assertRates("woodland_mansion", new MagicGulpLootDistribution.Chances(true, 4.0, 1.0, 0.35), 5L);
        assertRates("ancient_city", new MagicGulpLootDistribution.Chances(true, 3.0, 1.0, 0.75), 6L);
    }

    private static void assertRates(String name, MagicGulpLootDistribution.Chances chances, long seed) {
        int[] counts = new int[4];
        Random random = new Random(seed);
        for (int i = 0; i < SIMULATIONS; i++) {
            counts[MagicGulpLootDistribution.selectLevel(random.nextDouble(), chances).orElse(0)]++;
        }
        assertClose(name + " I", chances.level1Percent(), counts[1]);
        assertClose(name + " II", chances.level2Percent(), counts[2]);
        assertClose(name + " III", chances.level3Percent(), counts[3]);
    }

    private static void assertClose(String name, double expectedPercent, int count) {
        double actualPercent = count * 100.0 / SIMULATIONS;
        assertEquals(expectedPercent, actualPercent, 0.20, name + " statistical rate");
    }
}
