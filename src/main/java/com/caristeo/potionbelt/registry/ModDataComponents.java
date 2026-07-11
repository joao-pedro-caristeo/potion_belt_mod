package com.caristeo.potionbelt.registry;

import com.caristeo.potionbelt.PotionBeltMod;
import com.caristeo.potionbelt.belt.BeltContents;
import net.minecraft.core.component.DataComponentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

public final class ModDataComponents {
    public static final DeferredRegister.DataComponents COMPONENTS = DeferredRegister.createDataComponents(PotionBeltMod.MOD_ID);
    public static final Supplier<DataComponentType<BeltContents>> BELT_CONTENTS = COMPONENTS.registerComponentType(
            "belt_contents", builder -> builder.persistent(BeltContents.CODEC).networkSynchronized(BeltContents.STREAM_CODEC).cacheEncoding());
    private ModDataComponents() {}
}
