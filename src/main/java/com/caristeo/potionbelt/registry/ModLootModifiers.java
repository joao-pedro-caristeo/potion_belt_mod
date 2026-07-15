package com.caristeo.potionbelt.registry;

import com.caristeo.potionbelt.PotionBeltMod;
import com.caristeo.potionbelt.loot.MagicGulpLootModifier;
import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class ModLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, PotionBeltMod.MOD_ID);

    public static final Supplier<MapCodec<MagicGulpLootModifier>> MAGIC_GULP =
            SERIALIZERS.register("magic_gulp", () -> MagicGulpLootModifier.CODEC);

    private ModLootModifiers() {}
}
