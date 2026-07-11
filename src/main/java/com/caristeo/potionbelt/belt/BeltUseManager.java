package com.caristeo.potionbelt.belt;

import com.caristeo.potionbelt.config.CommonConfig;
import com.caristeo.potionbelt.item.AbstractPotionBeltItem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@EventBusSubscriber
public final class BeltUseManager {
    public enum State { IDLE, STARTING, DRINKING, COMPLETED, CANCELLED }
    private record Use(ItemStack belt, int slot, ItemStack potion, int completeAt, State state) {}
    private static final Map<UUID, Use> ACTIVE = new HashMap<>();
    private static final Map<UUID, Integer> LAST_REQUEST = new HashMap<>();
    private BeltUseManager() {}

    public static void request(Player player, int slot) {
        if (!(player instanceof ServerPlayer server) || !server.isAlive() || server.isSpectator() || slot < 0 || slot > 4 || ACTIVE.containsKey(server.getUUID())) return;
        int tick = server.server.getTickCount();
        if (tick - LAST_REQUEST.getOrDefault(server.getUUID(), Integer.MIN_VALUE / 2) < CommonConfig.COOLDOWN_TICKS.get()) return;
        if (!CommonConfig.ALLOW_SPRINTING.get() && server.isSprinting()) return;
        BeltFinder.equipped(server).ifPresent(belt -> {
            if (!(belt.getItem() instanceof AbstractPotionBeltItem item) || slot >= item.tier().capacity()) return;
            ItemStack potion = BeltStorage.get(belt, slot);
            if (!BeltStorage.isAllowed(potion)) return;
            int duration = Math.max(1, (int)Math.ceil(potion.getUseDuration(server) * CommonConfig.DURATION_MULTIPLIER.get()));
            LAST_REQUEST.put(server.getUUID(), tick);
            ACTIVE.put(server.getUUID(), new Use(belt, slot, potion, tick + duration, State.DRINKING));
            server.level().playSound(null, server.blockPosition(), SoundEvents.BOTTLE_FILL, SoundSource.PLAYERS, .35f, 1.15f);
        });
    }

    @SubscribeEvent
    public static void tick(ServerTickEvent.Post event) {
        int tick = event.getServer().getTickCount();
        ACTIVE.entrySet().removeIf(entry -> {
            ServerPlayer player = event.getServer().getPlayerList().getPlayer(entry.getKey());
            Use use = entry.getValue();
            if (player == null || !player.isAlive()) return true;
            ItemStack equipped = BeltFinder.equipped(player).orElse(ItemStack.EMPTY);
            if (equipped != use.belt || !ItemStack.isSameItemSameComponents(BeltStorage.get(equipped, use.slot), use.potion)) return true;
            if (tick < use.completeAt) return false;
            ItemStack consumed = use.potion.copy();
            consumed.finishUsingItem(player.level(), player);
            BeltStorage.set(equipped, use.slot, ItemStack.EMPTY);
            ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
            if (!player.getInventory().add(bottle)) player.drop(bottle, false);
            player.level().playSound(null, player.blockPosition(), SoundEvents.GENERIC_DRINK, SoundSource.PLAYERS, .7f, 1f);
            return true;
        });
    }
}
