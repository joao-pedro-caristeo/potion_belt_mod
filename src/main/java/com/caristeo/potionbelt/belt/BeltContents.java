package com.caristeo.potionbelt.belt;

import com.mojang.serialization.Codec;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public record BeltContents(List<ItemStack> stacks) {
    private static final int MAX_STORED_STACK_SIZE = 16;
    public static final BeltContents EMPTY = new BeltContents(List.of());
    public static final Codec<BeltContents> CODEC = ItemStack.OPTIONAL_CODEC.listOf().xmap(BeltContents::new, BeltContents::stacks);
    public static final StreamCodec<RegistryFriendlyByteBuf, BeltContents> STREAM_CODEC = ItemStack.OPTIONAL_STREAM_CODEC
            .apply(net.minecraft.network.codec.ByteBufCodecs.list())
            .map(BeltContents::new, BeltContents::stacks);

    public BeltContents {
        List<ItemStack> safe = new ArrayList<>(Math.min(5, stacks.size()));
        for (int i = 0; i < Math.min(5, stacks.size()); i++) safe.add(normalize(stacks.get(i)));
        stacks = Collections.unmodifiableList(safe);
    }

    private static ItemStack normalize(ItemStack stack) {
        if (stack.isEmpty()) return ItemStack.EMPTY;
        ItemStack copy = stack.copy();
        copy.setCount(Math.min(copy.getCount(), MAX_STORED_STACK_SIZE));
        return copy;
    }

    public ItemStack get(int slot) {
        return slot >= 0 && slot < stacks.size() ? stacks.get(slot).copy() : ItemStack.EMPTY;
    }

    public BeltContents with(int slot, ItemStack value, BeltTier tier) {
        if (slot < 0 || slot >= tier.capacity()) return this;
        List<ItemStack> result = new ArrayList<>(Collections.nCopies(tier.capacity(), ItemStack.EMPTY));
        for (int i = 0; i < Math.min(tier.capacity(), stacks.size()); i++) result.set(i, stacks.get(i).copy());
        ItemStack normalized = normalize(value);
        if (!normalized.isEmpty()) normalized.setCount(Math.min(normalized.getCount(), tier.maxPotionsPerSlot()));
        result.set(slot, normalized);
        return new BeltContents(result);
    }
}
