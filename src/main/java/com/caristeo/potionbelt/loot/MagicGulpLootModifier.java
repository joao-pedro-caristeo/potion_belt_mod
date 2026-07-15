package com.caristeo.potionbelt.loot;

import com.caristeo.potionbelt.config.CommonConfig;
import com.caristeo.potionbelt.registry.ModEnchantments;
import com.caristeo.potionbelt.registry.ModLootModifiers;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Holder;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

import java.util.OptionalInt;

import static com.caristeo.potionbelt.loot.MagicGulpLootDistribution.Chances;
import static com.caristeo.potionbelt.loot.MagicGulpLootDistribution.selectLevel;

public final class MagicGulpLootModifier extends LootModifier {
    public static final MapCodec<MagicGulpLootModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            codecStart(instance).apply(instance, MagicGulpLootModifier::new));

    public static final ResourceLocation VILLAGE_CLERIC = vanilla("chests/village/village_temple");
    public static final ResourceLocation STRONGHOLD_LIBRARY = vanilla("chests/stronghold_library");
    public static final ResourceLocation TRIAL_VAULT = vanilla("chests/trial_chambers/reward");
    public static final ResourceLocation OMINOUS_TRIAL_VAULT = vanilla("chests/trial_chambers/reward_ominous");
    public static final ResourceLocation WOODLAND_MANSION = vanilla("chests/woodland_mansion");
    public static final ResourceLocation ANCIENT_CITY = vanilla("chests/ancient_city");

    public MagicGulpLootModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        Chances chances = chancesFor(context.getQueriedLootTableId());
        if (chances == null || !chances.enabled()) return generatedLoot;

        OptionalInt level = selectLevel(context.getRandom().nextDouble(), chances);
        if (level.isPresent()) {
            generatedLoot.add(createBook(ModEnchantments.magicGulp(context.getLevel().registryAccess()), level.getAsInt()));
        }
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return ModLootModifiers.MAGIC_GULP.get();
    }

    public static ItemStack createBook(Holder<Enchantment> enchantment, int level) {
        if (level < 1 || level > 3) throw new IllegalArgumentException("Magic Gulp level must be between 1 and 3");
        return EnchantedBookItem.createForEnchantment(new EnchantmentInstance(enchantment, level));
    }

    private static Chances chancesFor(ResourceLocation table) {
        if (table.equals(VILLAGE_CLERIC)) return from(CommonConfig.VILLAGE_CLERIC_LOOT, false);
        if (table.equals(STRONGHOLD_LIBRARY)) return from(CommonConfig.STRONGHOLD_LIBRARY_LOOT, true);
        if (table.equals(TRIAL_VAULT)) return from(CommonConfig.TRIAL_CHAMBERS_LOOT, false);
        if (table.equals(OMINOUS_TRIAL_VAULT)) return from(CommonConfig.TRIAL_CHAMBERS_LOOT, true);
        if (table.equals(WOODLAND_MANSION)) return from(CommonConfig.WOODLAND_MANSION_LOOT, true);
        if (table.equals(ANCIENT_CITY)) return from(CommonConfig.ANCIENT_CITY_LOOT, true);
        return null;
    }

    private static Chances from(CommonConfig.LootConfig config, boolean allowLevel3) {
        return new Chances(config.enabled().get(), config.level1Percent().get(), config.level2Percent().get(),
                allowLevel3 ? config.level3Percent().get() : 0.0);
    }

    private static ResourceLocation vanilla(String path) {
        return ResourceLocation.fromNamespaceAndPath("minecraft", path);
    }

}
