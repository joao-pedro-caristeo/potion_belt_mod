package com.caristeo.potionbelt.menu;

import com.caristeo.potionbelt.belt.BeltStorage;
import com.caristeo.potionbelt.belt.BeltTier;
import com.caristeo.potionbelt.item.AbstractPotionBeltItem;
import com.caristeo.potionbelt.registry.ModBlocks;
import com.caristeo.potionbelt.registry.ModMenus;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class AdvancedAlchemyBenchMenu extends AbstractContainerMenu {
    public static final int BELT_X = 35;
    public static final int WORK_SLOT_Y = 35;
    public static final int POTION_START_X = 78;
    public static final int PLAYER_INVENTORY_X = 8;
    public static final int PLAYER_INVENTORY_Y = 84;
    public static final int HOTBAR_Y = 142;

    private final Container input = new SimpleContainer(6) {
        @Override
        public int getMaxStackSize(ItemStack stack) {
            // Potion items are vanilla-unstackable, but these six slots are only a menu-side
            // mirror of the belt component, whose highest supported per-slot capacity is 16.
            return BeltTier.GRANDMASTER.maxPotionsPerSlot();
        }
    };
    private final BlockPos pos;
    private boolean updating;

    public AdvancedAlchemyBenchMenu(int id, Inventory inventory, BlockPos pos) {
        super(ModMenus.ADVANCED_ALCHEMY_BENCH.get(), id);
        this.pos = pos;
        addSlot(new Slot(input, 0, BELT_X, WORK_SLOT_Y) {
            public boolean mayPlace(ItemStack stack) { return stack.getItem() instanceof AbstractPotionBeltItem; }
            public void setChanged() { super.setChanged(); loadFromBelt(); }
        });
        for (int i = 0; i < 5; i++) {
            final int beltSlot = i;
            addSlot(new Slot(input, i + 1, POTION_START_X + i * 18, WORK_SLOT_Y) {
                public boolean mayPlace(ItemStack stack) { return enabled(beltSlot) && BeltStorage.isAllowed(stack); }
                @Override public int getMaxStackSize() { return maxPotionsPerSlot(); }
                @Override public int getMaxStackSize(ItemStack stack) { return maxPotionsPerSlot(); }
                @Override public boolean isActive() { return enabled(beltSlot); }
                public boolean mayPickup(Player player) { return enabled(beltSlot); }
                @Override public ItemStack remove(int amount) { return super.remove(Math.min(amount, 1)); }
                @Override public void setChanged() { super.setChanged(); saveToBelt(); }
            });
        }
        for (int row = 0; row < 3; row++) for (int col = 0; col < 9; col++) addSlot(new Slot(inventory, col + row * 9 + 9, PLAYER_INVENTORY_X + col * 18, PLAYER_INVENTORY_Y + row * 18));
        for (int col = 0; col < 9; col++) addSlot(new Slot(inventory, col, PLAYER_INVENTORY_X + col * 18, HOTBAR_Y));
    }

    private boolean enabled(int index) {
        return input.getItem(0).getItem() instanceof AbstractPotionBeltItem belt && index < belt.tier().capacity();
    }

    public boolean isBeltSlotEnabled(int index) {
        return enabled(index);
    }

    private int maxPotionsPerSlot() {
        return input.getItem(0).getItem() instanceof AbstractPotionBeltItem belt ? belt.tier().maxPotionsPerSlot() : 1;
    }

    private void loadFromBelt() {
        if (updating) return;
        updating = true;
        ItemStack belt = input.getItem(0);
        for (int i = 0; i < 5; i++) input.setItem(i + 1, enabled(i) ? BeltStorage.get(belt, i) : ItemStack.EMPTY);
        updating = false;
        broadcastChanges();
    }

    private void saveToBelt() {
        if (updating) return;
        ItemStack belt = input.getItem(0);
        if (belt.getItem() instanceof AbstractPotionBeltItem item) {
            updating = true;
            for (int i = 0; i < item.tier().capacity(); i++) BeltStorage.set(belt, i, input.getItem(i + 1));
            updating = false;
        }
    }

    @Override public boolean stillValid(Player player) {
        return player.level().getBlockState(pos).is(ModBlocks.ADVANCED_ALCHEMY_BENCH.get()) && player.distanceToSqr(pos.getX() + .5, pos.getY() + .5, pos.getZ() + .5) <= 64;
    }

    @Override public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack original = slot.getItem(), result = original.copy();
        if (index > 0 && index < 6) {
            ItemStack singlePotion = original.copyWithCount(1);
            if (!moveItemStackTo(singlePotion, 6, slots.size(), true) || !singlePotion.isEmpty()) return ItemStack.EMPTY;
            original.shrink(1);
            if (original.isEmpty()) slot.setByPlayer(ItemStack.EMPTY); else slot.setChanged();
            // Returning EMPTY prevents vanilla QUICK_MOVE from repeatedly emptying the same slot.
            return ItemStack.EMPTY;
        } else if (index == 0) {
            if (!moveItemStackTo(original, 6, slots.size(), true)) return ItemStack.EMPTY;
        } else if (original.getItem() instanceof AbstractPotionBeltItem) {
            if (!moveItemStackTo(original, 0, 1, false)) return ItemStack.EMPTY;
        } else if (BeltStorage.isAllowed(original)) {
            if (!movePotionToBelt(original)) return ItemStack.EMPTY;
        } else return ItemStack.EMPTY;
        if (original.isEmpty()) slot.setByPlayer(ItemStack.EMPTY); else slot.setChanged();
        return result;
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId > 0 && slotId < 6 && clickType == ClickType.SWAP) {
            moveSinglePotionToInventorySlot(slots.get(slotId), player, button);
            return;
        }
        super.clicked(slotId, button, clickType, player);
    }

    private void moveSinglePotionToInventorySlot(Slot potionSlot, Player player, int inventorySlot) {
        if (!potionSlot.hasItem() || !potionSlot.mayPickup(player) || (inventorySlot != 40 && (inventorySlot < 0 || inventorySlot > 8))) return;
        ItemStack target = player.getInventory().getItem(inventorySlot);
        ItemStack stored = potionSlot.getItem();
        if (!target.isEmpty() && (!ItemStack.isSameItemSameComponents(target, stored) || target.getCount() >= target.getMaxStackSize())) return;
        ItemStack removed = potionSlot.safeTake(1, 1, player);
        if (removed.isEmpty()) return;
        if (target.isEmpty()) player.getInventory().setItem(inventorySlot, removed);
        else target.grow(1);
        broadcastChanges();
    }

    private boolean movePotionToBelt(ItemStack stack) {
        boolean moved = false;
        int limit = maxPotionsPerSlot();
        for (int i = 1; i < 6 && !stack.isEmpty(); i++) {
            Slot slot = slots.get(i);
            ItemStack stored = slot.getItem();
            if (slot.isActive() && !stored.isEmpty() && ItemStack.isSameItemSameComponents(stored, stack) && stored.getCount() < limit) {
                int amount = Math.min(stack.getCount(), limit - stored.getCount());
                stored.grow(amount);
                stack.shrink(amount);
                slot.setChanged();
                moved = true;
            }
        }
        for (int i = 1; i < 6 && !stack.isEmpty(); i++) {
            Slot slot = slots.get(i);
            if (slot.isActive() && slot.getItem().isEmpty() && slot.mayPlace(stack)) {
                slot.setByPlayer(stack.split(Math.min(stack.getCount(), limit)));
                moved = true;
            }
        }
        return moved;
    }

    @Override public void removed(Player player) {
        saveToBelt();
        super.removed(player);
        if (!player.level().isClientSide) {
            // Potion slots mirror the belt component; returning them separately would duplicate them.
            for (int i = 1; i < input.getContainerSize(); i++) input.setItem(i, ItemStack.EMPTY);
            clearContainer(player, input);
        }
    }
}
