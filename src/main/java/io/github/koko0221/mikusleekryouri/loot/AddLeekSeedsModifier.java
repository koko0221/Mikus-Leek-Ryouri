package io.github.koko0221.mikusleekryouri.loot;

import com.mojang.serialization.MapCodec;

import io.github.koko0221.mikusleekryouri.registry.ModItems;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

import javax.annotation.Nonnull;

import java.util.Set;


public class AddLeekSeedsModifier extends LootModifier {

    public static final MapCodec<AddLeekSeedsModifier> CODEC =
            MapCodec.unit(AddLeekSeedsModifier::new);

    // =========================
    // Loot Table IDs
    // =========================

    private static final ResourceLocation SHIPWRECK_SUPPLY =
            ResourceLocation.parse("minecraft:chests/shipwreck_supply");

    private static final ResourceLocation PILLAGER_OUTPOST =
            ResourceLocation.parse("minecraft:chests/pillager_outpost");

    private static final ResourceLocation ZOMBIE =
            ResourceLocation.parse("minecraft:entities/zombie");

    private static final ResourceLocation HUSK =
            ResourceLocation.parse("minecraft:entities/husk");

    private static final ResourceLocation ZOMBIE_VILLAGER =
            ResourceLocation.parse("minecraft:entities/zombie_villager");

    private static final Set<ResourceLocation> ZOMBIE_FAMILY =
            Set.of(ZOMBIE, HUSK, ZOMBIE_VILLAGER);

    // =========================
    // Shipwreck Supply（3~10 rolls，單次機率比照原版 Weight 7 物品）
    // =========================

    private static final int SHIPWRECK_ROLLS_MIN = 3;
    private static final int SHIPWRECK_ROLLS_MAX = 10; // inclusive
    private static final float SHIPWRECK_LEEK_CHANCE = 7f / 84f;

    // =========================
    // Pillager Outpost（2~5 rolls，單次機率比照原版該池 Weight 5 物品）
    // =========================

    private static final int OUTPOST_ROLLS_MIN = 2;
    private static final int OUTPOST_ROLLS_MAX = 5; // inclusive
    private static final float OUTPOST_LEEK_CHANCE = 5f / 17f;

    // =========================
    // 蔥種子掉落數量
    // =========================

    private static final int SEED_STACK_MIN = 3;
    private static final int SEED_STACK_MAX = 6; // inclusive

    // =========================
    // Zombie Family
    // =========================

    private static final float ZOMBIE_CHANCE = 0.01f;


    public AddLeekSeedsModifier() {
        super(new LootItemCondition[0]);
    }


    @Override
    protected ObjectArrayList<ItemStack> doApply(
            @Nonnull ObjectArrayList<ItemStack> loot,
            @Nonnull LootContext context
    ) {

        ResourceLocation table = context.getQueriedLootTableId();
        RandomSource random = context.getRandom();

        // =========================
        // Chest Loot
        // =========================

        if (table.equals(SHIPWRECK_SUPPLY)) {
            applyRolls(
                    loot,
                    random,
                    random.nextInt(SHIPWRECK_ROLLS_MIN, SHIPWRECK_ROLLS_MAX + 1),
                    SHIPWRECK_LEEK_CHANCE
            );
        } else if (table.equals(PILLAGER_OUTPOST)) {
            applyRolls(
                    loot,
                    random,
                    random.nextInt(OUTPOST_ROLLS_MIN, OUTPOST_ROLLS_MAX + 1),
                    OUTPOST_LEEK_CHANCE
            );
        }

        // =========================
        // Zombie Family
        // =========================

        if (ZOMBIE_FAMILY.contains(table)) {
            if (random.nextFloat() < ZOMBIE_CHANCE) {
                loot.add(new ItemStack(ModItems.LEEK_SEEDS.get()));
            }
        }

        return loot;
    }


    private void applyRolls(
            ObjectArrayList<ItemStack> loot,
            RandomSource random,
            int rolls,
            float chance
    ) {
        for (int i = 0; i < rolls; i++) {
            if (random.nextFloat() < chance) {
                loot.add(
                        new ItemStack(
                                ModItems.LEEK_SEEDS.get(),
                                random.nextInt(SEED_STACK_MIN, SEED_STACK_MAX + 1)
                        )
                );
            }
        }
    }


    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }

}