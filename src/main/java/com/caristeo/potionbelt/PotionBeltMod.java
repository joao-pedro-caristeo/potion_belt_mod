package com.caristeo.potionbelt;

import com.caristeo.potionbelt.registry.ModBlocks;
import com.caristeo.potionbelt.registry.ModDataComponents;
import com.caristeo.potionbelt.registry.ModItems;
import com.caristeo.potionbelt.registry.ModMenus;
import com.caristeo.potionbelt.registry.ModTabs;
import com.caristeo.potionbelt.registry.ModLootModifiers;
import com.caristeo.potionbelt.network.ModPayloads;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(PotionBeltMod.MOD_ID)
public final class PotionBeltMod {
    public static final String MOD_ID = "potionbelt";

    public PotionBeltMod(IEventBus modBus, ModContainer container) {
        ModDataComponents.COMPONENTS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModBlocks.BLOCKS.register(modBus);
        ModBlocks.BLOCK_ITEMS.register(modBus);
        ModMenus.MENUS.register(modBus);
        ModTabs.TABS.register(modBus);
        ModLootModifiers.SERIALIZERS.register(modBus);
        modBus.addListener(ModPayloads::register);
        container.registerConfig(ModConfig.Type.COMMON, com.caristeo.potionbelt.config.CommonConfig.SPEC);
        container.registerConfig(ModConfig.Type.CLIENT, com.caristeo.potionbelt.config.ClientConfig.SPEC);
    }
}
