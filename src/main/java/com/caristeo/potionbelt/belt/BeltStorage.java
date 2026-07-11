package com.caristeo.potionbelt.belt;

import com.caristeo.potionbelt.item.AbstractPotionBeltItem;
import com.caristeo.potionbelt.registry.ModDataComponents;
import com.caristeo.potionbelt.registry.ModTags;
import net.minecraft.world.item.ItemStack;

public final class BeltStorage {
    private BeltStorage() {}

    public static boolean isAllowed(ItemStack stack) {
        return !stack.isEmpty() && stack.is(ModTags.BELT_POTIONS);
    }

    public static BeltContents contents(ItemStack belt) {
        return belt.getOrDefault(ModDataComponents.BELT_CONTENTS.get(), BeltContents.EMPTY);
    }

    public static ItemStack get(ItemStack belt, int slot) { return contents(belt).get(slot); }

    public static boolean set(ItemStack belt, int slot, ItemStack potion) {
        if (!(belt.getItem() instanceof AbstractPotionBeltItem item) || (!potion.isEmpty() && !isAllowed(potion))) return false;
        belt.set(ModDataComponents.BELT_CONTENTS.get(), contents(belt).with(slot, potion, item.tier().capacity()));
        return true;
    }
}
