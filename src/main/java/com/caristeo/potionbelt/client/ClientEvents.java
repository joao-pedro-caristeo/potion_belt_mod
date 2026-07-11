package com.caristeo.potionbelt.client;

import com.caristeo.potionbelt.PotionBeltMod;
import com.caristeo.potionbelt.client.screen.AdvancedAlchemyBenchScreen;
import com.caristeo.potionbelt.network.UseBeltPotionPayload;
import com.caristeo.potionbelt.registry.ModMenus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

public final class ClientEvents {
    @EventBusSubscriber(modid = PotionBeltMod.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
    public static final class ModBus {
        @SubscribeEvent public static void keys(RegisterKeyMappingsEvent event) { for (var key : ModKeyMappings.USE_SLOT) event.register(key); }
        @SubscribeEvent public static void screens(RegisterMenuScreensEvent event) { event.register(ModMenus.ADVANCED_ALCHEMY_BENCH.get(), AdvancedAlchemyBenchScreen::new); }
    }

    @EventBusSubscriber(modid = PotionBeltMod.MOD_ID, value = Dist.CLIENT)
    public static final class GameBus {
        @SubscribeEvent public static void tick(ClientTickEvent.Post event) {
            for (int i = 0; i < 5; i++) while (ModKeyMappings.USE_SLOT[i].consumeClick()) PacketDistributor.sendToServer(new UseBeltPotionPayload(i));
        }
    }
    private ClientEvents() {}
}
