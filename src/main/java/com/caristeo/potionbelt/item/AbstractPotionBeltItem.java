package com.caristeo.potionbelt.item;

import com.caristeo.potionbelt.belt.BeltStorage;
import com.caristeo.potionbelt.belt.BeltTier;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import top.theillusivec4.curios.api.type.capability.ICurioItem;
import java.util.List;

public class AbstractPotionBeltItem extends Item implements ICurioItem {
    private final BeltTier tier;

    public AbstractPotionBeltItem(BeltTier tier) {
        super(new Properties().stacksTo(1));
        this.tier = tier;
    }

    public BeltTier tier() { return tier; }

    @Override public boolean isEnchantable(ItemStack stack) { return true; }

    @Override public int getEnchantmentValue(ItemStack stack) { return 18; }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.potionbelt.tier", Component.translatable("tooltip.potionbelt.tier." + tier.translationSuffix())).withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.potionbelt.capacity", tier.capacity()).withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.potionbelt.stack_size", tier.maxPotionsPerSlot()).withStyle(ChatFormatting.GRAY));
        for (int i = 0; i < tier.capacity(); i++) {
            ItemStack potion = BeltStorage.get(stack, i);
            Component potionName = potion.isEmpty() ? Component.translatable("tooltip.potionbelt.empty")
                    : Component.translatable("tooltip.potionbelt.potion_count", potion.getHoverName(), potion.getCount());
            tooltip.add(Component.translatable("tooltip.potionbelt.slot", i + 1, potionName)
                    .withStyle(potion.isEmpty() ? ChatFormatting.DARK_GRAY : ChatFormatting.AQUA));
        }
        if (flag.isAdvanced()) tooltip.add(Component.literal("potionbelt:tier=" + tier.name().toLowerCase() + ", component_slots=" + BeltStorage.contents(stack).stacks().size()).withStyle(ChatFormatting.DARK_GRAY));
    }
}
