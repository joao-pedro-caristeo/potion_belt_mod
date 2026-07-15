package com.caristeo.potionbelt.registry;

import com.caristeo.potionbelt.PotionBeltMod;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.entity.LivingEntity;

public final class ModEnchantments {
    public static final ResourceKey<Enchantment> MAGIC_GULP = ResourceKey.create(
            Registries.ENCHANTMENT,
            ResourceLocation.fromNamespaceAndPath(PotionBeltMod.MOD_ID, "magic_gulp"));

    private ModEnchantments() {}

    public static Holder<Enchantment> magicGulp(RegistryAccess registries) {
        return registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(MAGIC_GULP);
    }

    public static int magicGulpLevel(RegistryAccess registries, ItemStack stack) {
        return EnchantmentHelper.getEnchantmentsForCrafting(stack).getLevel(magicGulp(registries));
    }

    public static int magicGulpLevel(RegistryAccess registries, LivingEntity entity) {
        return EnchantmentHelper.getEnchantmentLevel(magicGulp(registries), entity);
    }

}
