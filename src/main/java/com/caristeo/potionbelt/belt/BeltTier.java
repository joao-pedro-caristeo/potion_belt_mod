package com.caristeo.potionbelt.belt;

public enum BeltTier {
    ALCHEMIST(3, "basic"), MASTER(4, "master"), GRANDMASTER(5, "grandmaster");

    private final int capacity;
    private final String translationSuffix;

    BeltTier(int capacity, String translationSuffix) {
        this.capacity = capacity;
        this.translationSuffix = translationSuffix;
    }

    public int capacity() { return capacity; }
    public String translationSuffix() { return translationSuffix; }
}
