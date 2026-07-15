package com.caristeo.potionbelt.belt;

import com.caristeo.potionbelt.config.CommonConfig;
import com.caristeo.potionbelt.item.AbstractPotionBeltItem;
import com.caristeo.potionbelt.registry.ModEnchantments;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.stats.Stats;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@EventBusSubscriber
public final class BeltUseManager {
    public enum State { IDLE, STARTING, DRINKING, COMPLETED, CANCELLED }
    private record Use(ItemStack belt, int slot, ItemStack potion, int startedAt, int completeAt, State state) {}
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
            if (potion.is(Items.SPLASH_POTION) || potion.is(Items.LINGERING_POTION)) {
                startCooldown(server, belt, tick);
                throwPotion(server, belt, slot, potion);
                return;
            }
            int magicGulpLevel = ModEnchantments.magicGulpLevel(server.registryAccess(), server);
            int duration = MagicGulp.adjustedUseDuration(
                    potion.getUseDuration(server), CommonConfig.DURATION_MULTIPLIER.get(), magicGulpLevel);
            ACTIVE.put(server.getUUID(), new Use(belt, slot, potion, tick, tick + duration, State.DRINKING));
            playDrinkingFeedback(server, potion);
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
            if (tick < use.completeAt) {
                if (tick - use.startedAt >= 4 && (tick - use.startedAt) % 4 == 0) {
                    playDrinkingFeedback(player, use.potion);
                }
                return false;
            }
            ItemStack consumed = use.potion.copyWithCount(1);
            consumed.finishUsingItem(player.level(), player);
            startCooldown(player, equipped, tick);
            ItemStack remaining = BeltStorage.get(equipped, use.slot);
            remaining.shrink(1);
            BeltStorage.set(equipped, use.slot, remaining);
            ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
            if (!player.getInventory().add(bottle)) player.drop(bottle, false);
            player.level().playSound(null, player.blockPosition(), SoundEvents.GENERIC_DRINK, SoundSource.PLAYERS, .7f, 1f);
            return true;
        });
    }

    private static void startCooldown(ServerPlayer player, ItemStack belt, int tick) {
        int duration = CommonConfig.COOLDOWN_TICKS.get();
        LAST_REQUEST.put(player.getUUID(), tick);
        player.getCooldowns().addCooldown(belt.getItem(), duration);
    }

    private static void playDrinkingFeedback(ServerPlayer player, ItemStack potion) {
        player.level().playSound(null, player.blockPosition(), potion.getItem().getDrinkingSound(),
                SoundSource.PLAYERS, .5F, .9F + player.getRandom().nextFloat() * .1F);
        player.swing(InteractionHand.OFF_HAND, true);
    }

    private static void throwPotion(ServerPlayer player, ItemStack belt, int slot, ItemStack storedPotion) {
        ItemStack projectileStack = storedPotion.copyWithCount(1);
        ThrownPotion projectile = new ThrownPotion(player.level(), player);
        projectile.setItem(projectileStack);
        projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), -20.0F, 0.5F, 1.0F);
        player.level().addFreshEntity(projectile);

        boolean lingering = storedPotion.is(Items.LINGERING_POTION);
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                lingering ? SoundEvents.LINGERING_POTION_THROW : SoundEvents.SPLASH_POTION_THROW,
                lingering ? SoundSource.NEUTRAL : SoundSource.PLAYERS,
                0.5F, 0.4F / (player.getRandom().nextFloat() * 0.4F + 0.8F));
        player.awardStat(Stats.ITEM_USED.get(storedPotion.getItem()));
        player.swing(InteractionHand.OFF_HAND, true);

        ItemStack remaining = BeltStorage.get(belt, slot);
        remaining.shrink(1);
        BeltStorage.set(belt, slot, remaining);
    }
}
