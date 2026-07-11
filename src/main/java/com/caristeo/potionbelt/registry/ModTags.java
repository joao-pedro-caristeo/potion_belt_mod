package com.caristeo.potionbelt.registry;

import com.caristeo.potionbelt.PotionBeltMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class ModTags {
    public static final TagKey<Item> BELT_POTIONS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(PotionBeltMod.MOD_ID, "belt_potions"));
    public static final TagKey<Item> BELTS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(PotionBeltMod.MOD_ID, "belts"));
    private ModTags() {}
}
