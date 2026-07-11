package com.caristeo.potionbelt.network;

import com.caristeo.potionbelt.belt.BeltUseManager;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public final class ModPayloads {
    private ModPayloads() {}
    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(UseBeltPotionPayload.TYPE, UseBeltPotionPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> BeltUseManager.request(context.player(), payload.slot())));
    }
}
