package com.caristeo.potionbelt.registry;

import com.caristeo.potionbelt.PotionBeltMod;
import com.caristeo.potionbelt.belt.BeltTier;
import com.caristeo.potionbelt.item.AbstractPotionBeltItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, PotionBeltMod.MOD_ID);
    public static final Supplier<Item> ALCHEMISTS_BELT = ITEMS.register("alchemists_belt", () -> new AbstractPotionBeltItem(BeltTier.ALCHEMIST));
    public static final Supplier<Item> MASTER_ALCHEMISTS_BELT = ITEMS.register("master_alchemists_belt", () -> new AbstractPotionBeltItem(BeltTier.MASTER));
    public static final Supplier<Item> GRANDMASTER_ALCHEMISTS_BELT = ITEMS.register("grandmaster_alchemists_belt", () -> new AbstractPotionBeltItem(BeltTier.GRANDMASTER));
    private ModItems() {}
}
