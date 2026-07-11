package com.caristeo.potionbelt.network;

import com.caristeo.potionbelt.PotionBeltMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record UseBeltPotionPayload(int slot) implements CustomPacketPayload {
    public static final Type<UseBeltPotionPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(PotionBeltMod.MOD_ID, "use_belt_potion"));
    public static final StreamCodec<FriendlyByteBuf, UseBeltPotionPayload> STREAM_CODEC = StreamCodec.of((buf, value) -> buf.writeByte(value.slot), buf -> new UseBeltPotionPayload(buf.readByte()));
    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
