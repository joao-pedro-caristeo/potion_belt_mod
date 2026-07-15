package com.caristeo.potionbelt.belt;

public enum BeltTier {
    ALCHEMIST(3, 4, "basic"), MASTER(4, 8, "master"), GRANDMASTER(5, 16, "grandmaster");

    private final int capacity;
    private final int maxPotionsPerSlot;
    private final String translationSuffix;

    BeltTier(int capacity, int maxPotionsPerSlot, String translationSuffix) {
        this.capacity = capacity;
        this.maxPotionsPerSlot = maxPotionsPerSlot;
        this.translationSuffix = translationSuffix;
    }

    public int capacity() { return capacity; }
    public int maxPotionsPerSlot() { return maxPotionsPerSlot; }
    public String translationSuffix() { return translationSuffix; }
}
