package com.caristeo.potionbelt.belt;

import com.caristeo.potionbelt.registry.ModEnchantments;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AnvilUpdateEvent;

@EventBusSubscriber
public final class MagicGulpEvents {
    private MagicGulpEvents() {}

    @SubscribeEvent
    public static void preventInvalidAnvilApplication(AnvilUpdateEvent event) {
        if (event.getLeft().is(ItemTags.CHEST_ARMOR_ENCHANTABLE) || event.getLeft().is(Items.ENCHANTED_BOOK)) return;
        if (ModEnchantments.magicGulpLevel(event.getPlayer().registryAccess(), event.getRight()) > 0) {
            event.setCanceled(true);
        }
    }
}
