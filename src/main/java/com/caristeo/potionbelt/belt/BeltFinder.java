package com.caristeo.potionbelt.belt;

import com.caristeo.potionbelt.item.AbstractPotionBeltItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CuriosApi;
import java.util.Optional;

public final class BeltFinder {
    private BeltFinder() {}
    public static Optional<ItemStack> equipped(LivingEntity entity) {
        return CuriosApi.getCuriosInventory(entity).flatMap(handler -> handler.findFirstCurio(stack -> stack.getItem() instanceof AbstractPotionBeltItem)).map(result -> result.stack());
    }
}
