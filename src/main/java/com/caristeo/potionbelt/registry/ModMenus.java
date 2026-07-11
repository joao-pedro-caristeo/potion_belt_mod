package com.caristeo.potionbelt.registry;

import com.caristeo.potionbelt.PotionBeltMod;
import com.caristeo.potionbelt.menu.AdvancedAlchemyBenchMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

public final class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, PotionBeltMod.MOD_ID);
    public static final Supplier<MenuType<AdvancedAlchemyBenchMenu>> ADVANCED_ALCHEMY_BENCH = MENUS.register("advanced_alchemy_bench", () -> IMenuTypeExtension.create((id, inv, data) -> new AdvancedAlchemyBenchMenu(id, inv, data.readBlockPos())));
    private ModMenus() {}
}
