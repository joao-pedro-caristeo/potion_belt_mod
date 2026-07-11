package com.caristeo.potionbelt.belt;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

final class BeltTierTest {
    @Test void capacitiesAreFixedByTier() {
        assertEquals(3, BeltTier.ALCHEMIST.capacity());
        assertEquals(4, BeltTier.MASTER.capacity());
        assertEquals(5, BeltTier.GRANDMASTER.capacity());
    }
}
