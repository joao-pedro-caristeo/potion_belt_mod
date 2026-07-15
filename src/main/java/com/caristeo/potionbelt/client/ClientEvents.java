package com.caristeo.potionbelt.client;

import com.caristeo.potionbelt.PotionBeltMod;
import com.caristeo.potionbelt.client.screen.AdvancedAlchemyBenchScreen;
import com.caristeo.potionbelt.network.UseBeltPotionPayload;
import com.caristeo.potionbelt.registry.ModEnchantments;
import com.caristeo.potionbelt.registry.ModMenus;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.minecraft.resources.ResourceLocation;

public final class ClientEvents {
    @EventBusSubscriber(modid = PotionBeltMod.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
    public static final class ModBus {
        @SubscribeEvent public static void keys(RegisterKeyMappingsEvent event) { for (var key : ModKeyMappings.USE_SLOT) event.register(key); }
        @SubscribeEvent public static void screens(RegisterMenuScreensEvent event) { event.register(ModMenus.ADVANCED_ALCHEMY_BENCH.get(), AdvancedAlchemyBenchScreen::new); }
        @SubscribeEvent public static void guiLayers(RegisterGuiLayersEvent event) {
            event.registerAbove(VanillaGuiLayers.HOTBAR,
                    ResourceLocation.fromNamespaceAndPath(PotionBeltMod.MOD_ID, "potion_slots"), PotionBeltHud::render);
        }
    }

    @EventBusSubscriber(modid = PotionBeltMod.MOD_ID, value = Dist.CLIENT)
    public static final class GameBus {
        @SubscribeEvent public static void tick(ClientTickEvent.Post event) {
            for (int i = 0; i < 5; i++) while (ModKeyMappings.USE_SLOT[i].consumeClick()) PacketDistributor.sendToServer(new UseBeltPotionPayload(i));
        }

        @SubscribeEvent public static void tooltip(ItemTooltipEvent event) {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.level == null) return;
            Holder<Enchantment> magicGulp = ModEnchantments.magicGulp(minecraft.level.registryAccess());
            int level = ModEnchantments.magicGulpLevel(minecraft.level.registryAccess(), event.getItemStack());
            if (level <= 0) return;
            String enchantmentName = Enchantment.getFullname(magicGulp, level).getString();
            int index = event.getToolTip().size();
            for (int i = 0; i < event.getToolTip().size(); i++) {
                if (event.getToolTip().get(i).getString().equals(enchantmentName)) {
                    index = i + 1;
                    break;
                }
            }
            event.getToolTip().add(index, Component.translatable(
                    "enchantment.potionbelt.magic_gulp.description." + level).withStyle(ChatFormatting.DARK_GRAY));
        }
    }
    private ClientEvents() {}
}
