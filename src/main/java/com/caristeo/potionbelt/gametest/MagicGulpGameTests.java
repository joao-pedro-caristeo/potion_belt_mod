package com.caristeo.potionbelt.gametest;

import com.caristeo.potionbelt.PotionBeltMod;
import com.caristeo.potionbelt.belt.BeltStorage;
import com.caristeo.potionbelt.loot.MagicGulpLootModifier;
import com.caristeo.potionbelt.menu.AdvancedAlchemyBenchMenu;
import com.caristeo.potionbelt.registry.ModEnchantments;
import com.caristeo.potionbelt.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(PotionBeltMod.MOD_ID)
@PrefixGameTestTemplate(false)
public final class MagicGulpGameTests {
    private MagicGulpGameTests() {}

    @GameTest(templateNamespace = "minecraft", template = "bastion/mobs/empty")
    public static void enchantedBooksContainExactMagicGulpLevel(GameTestHelper helper) {
        var magicGulp = ModEnchantments.magicGulp(helper.getLevel().registryAccess());
        for (int level = 1; level <= 3; level++) {
            ItemStack book = MagicGulpLootModifier.createBook(magicGulp, level);
            if (!book.is(Items.ENCHANTED_BOOK)) {
                helper.fail("Magic Gulp loot is not an enchanted book at level " + level);
            }
            if (ModEnchantments.magicGulpLevel(helper.getLevel().registryAccess(), book) != level) {
                helper.fail("Magic Gulp book has the wrong level: expected " + level);
            }
        }
        helper.succeed();
    }

    @GameTest(templateNamespace = "minecraft", template = "bastion/mobs/empty")
    public static void beltAcceptsEveryVanillaPotionForm(GameTestHelper helper) {
        ItemStack belt = new ItemStack(ModItems.GRANDMASTER_ALCHEMISTS_BELT.get());
        ItemStack[] potionForms = {
                new ItemStack(Items.POTION),
                new ItemStack(Items.SPLASH_POTION),
                new ItemStack(Items.LINGERING_POTION)
        };
        for (int slot = 0; slot < potionForms.length; slot++) {
            ItemStack potion = potionForms[slot];
            potion.setCount(16);
            if (!BeltStorage.isAllowed(potion) || !BeltStorage.set(belt, slot, potion)) {
                helper.fail("Potion form is not accepted by the belt: " + potion.getItem());
            }
            ItemStack stored = BeltStorage.get(belt, slot);
            if (!ItemStack.isSameItemSameComponents(stored, potion) || stored.getCount() != 16) {
                helper.fail("Potion form or stored count changed in belt slot " + slot);
            }
        }
        helper.succeed();
    }

    @GameTest(templateNamespace = "minecraft", template = "bastion/mobs/empty")
    public static void benchMirrorPreservesPotionStacksAboveTwo(GameTestHelper helper) {
        var player = helper.makeMockPlayer(GameType.CREATIVE);
        var menu = new AdvancedAlchemyBenchMenu(1, player.getInventory(), BlockPos.ZERO);
        ItemStack belt = new ItemStack(ModItems.GRANDMASTER_ALCHEMISTS_BELT.get());
        menu.getSlot(0).set(belt);

        ItemStack potions = new ItemStack(Items.SPLASH_POTION, 3);
        menu.getSlot(1).set(potions);
        if (menu.getSlot(1).getItem().getCount() != 3 || BeltStorage.get(belt, 0).getCount() != 3) {
            helper.fail("Bench reduced a three-potion stack while synchronizing it to the belt");
        }

        menu.getSlot(1).getItem().grow(1);
        menu.getSlot(1).setChanged();
        if (menu.getSlot(1).getItem().getCount() != 4 || BeltStorage.get(belt, 0).getCount() != 4) {
            helper.fail("Bench did not preserve a four-potion stack after another synchronization");
        }
        helper.succeed();
    }
}
