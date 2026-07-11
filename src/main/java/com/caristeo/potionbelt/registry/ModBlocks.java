package com.caristeo.potionbelt.registry;

import com.caristeo.potionbelt.PotionBeltMod;
import com.caristeo.potionbelt.block.AdvancedAlchemyBenchBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, PotionBeltMod.MOD_ID);
    public static final DeferredRegister<Item> BLOCK_ITEMS = DeferredRegister.create(Registries.ITEM, PotionBeltMod.MOD_ID);
    public static final Supplier<Block> ADVANCED_ALCHEMY_BENCH = BLOCKS.register("advanced_alchemy_bench", () -> new AdvancedAlchemyBenchBlock(BlockBehaviour.Properties.of().strength(2.5f).sound(SoundType.WOOD)));
    public static final Supplier<Item> ADVANCED_ALCHEMY_BENCH_ITEM = BLOCK_ITEMS.register("advanced_alchemy_bench", () -> new BlockItem(ADVANCED_ALCHEMY_BENCH.get(), new Item.Properties()));
    private ModBlocks() {}
}
