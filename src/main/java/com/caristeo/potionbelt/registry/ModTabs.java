package com.caristeo.potionbelt.registry;

import com.caristeo.potionbelt.PotionBeltMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

public final class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PotionBeltMod.MOD_ID);
    public static final Supplier<CreativeModeTab> MAIN = TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.potionbelt")).icon(() -> ModItems.ALCHEMISTS_BELT.get().getDefaultInstance())
            .displayItems((parameters, output) -> { output.accept(ModItems.ALCHEMISTS_BELT.get()); output.accept(ModItems.MASTER_ALCHEMISTS_BELT.get()); output.accept(ModItems.GRANDMASTER_ALCHEMISTS_BELT.get()); output.accept(ModBlocks.ADVANCED_ALCHEMY_BENCH_ITEM.get()); }).build());
    private ModTabs() {}
}
