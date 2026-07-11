package com.caristeo.potionbelt.menu;

import com.caristeo.potionbelt.belt.BeltStorage;
import com.caristeo.potionbelt.item.AbstractPotionBeltItem;
import com.caristeo.potionbelt.registry.ModBlocks;
import com.caristeo.potionbelt.registry.ModMenus;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class AdvancedAlchemyBenchMenu extends AbstractContainerMenu {
    private final Container input = new SimpleContainer(6) {
        @Override public void setChanged() { super.setChanged(); saveToBelt(); }
    };
    private final BlockPos pos;
    private boolean updating;

    public AdvancedAlchemyBenchMenu(int id, Inventory inventory, BlockPos pos) {
        super(ModMenus.ADVANCED_ALCHEMY_BENCH.get(), id);
        this.pos = pos;
        addSlot(new Slot(input, 0, 26, 35) {
            public boolean mayPlace(ItemStack stack) { return stack.getItem() instanceof AbstractPotionBeltItem; }
            public void setChanged() { super.setChanged(); loadFromBelt(); }
        });
        for (int i = 0; i < 5; i++) {
            final int beltSlot = i;
            addSlot(new Slot(input, i + 1, 62 + i * 18, 35) {
                public boolean mayPlace(ItemStack stack) { return enabled(beltSlot) && BeltStorage.isAllowed(stack); }
                public int getMaxStackSize() { return 1; }
                public boolean mayPickup(Player player) { return enabled(beltSlot); }
            });
        }
        for (int row = 0; row < 3; row++) for (int col = 0; col < 9; col++) addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
        for (int col = 0; col < 9; col++) addSlot(new Slot(inventory, col, 8 + col * 18, 142));
    }

    private boolean enabled(int index) {
        return input.getItem(0).getItem() instanceof AbstractPotionBeltItem belt && index < belt.tier().capacity();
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
        if (index < 6) {
            if (!moveItemStackTo(original, 6, slots.size(), true)) return ItemStack.EMPTY;
        } else if (original.getItem() instanceof AbstractPotionBeltItem) {
            if (!moveItemStackTo(original, 0, 1, false)) return ItemStack.EMPTY;
        } else if (BeltStorage.isAllowed(original)) {
            if (!moveItemStackTo(original, 1, 6, false)) return ItemStack.EMPTY;
        } else return ItemStack.EMPTY;
        if (original.isEmpty()) slot.setByPlayer(ItemStack.EMPTY); else slot.setChanged();
        return result;
    }

    @Override public void removed(Player player) {
        saveToBelt();
        super.removed(player);
        if (!player.level().isClientSide) clearContainer(player, input);
    }
}
