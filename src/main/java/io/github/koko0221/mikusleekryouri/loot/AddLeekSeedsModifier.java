package io.github.koko0221.mikusleekryouri.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import io.github.koko0221.mikusleekryouri.registry.ModItems;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

import org.jetbrains.annotations.NotNull;

import java.util.Set;


public class AddLeekSeedsModifier extends LootModifier {

    /*
     * =========================
     * Codec
     * =========================
     *
     * NeoForge 26.x:
     * LootModifier.codecStart(...) already handles:
     * - conditions
     * - priority
     */
    public static final MapCodec<AddLeekSeedsModifier> CODEC =
            RecordCodecBuilder.mapCodec(
                    instance -> LootModifier.codecStart(instance)
                            .apply(instance, AddLeekSeedsModifier::new)
            );


    // =========================
    // Loot Table IDs
    // =========================

    private static final Identifier SHIPWRECK_SUPPLY =
            Identifier.parse("minecraft:chests/shipwreck_supply");

    private static final Identifier PILLAGER_OUTPOST =
            Identifier.parse("minecraft:chests/pillager_outpost");

    private static final Identifier ZOMBIE =
            Identifier.parse("minecraft:entities/zombie");

    private static final Identifier HUSK =
            Identifier.parse("minecraft:entities/husk");

    private static final Identifier ZOMBIE_VILLAGER =
            Identifier.parse("minecraft:entities/zombie_villager");

    private static final Set<Identifier> ZOMBIE_FAMILY =
            Set.of(
                    ZOMBIE,
                    HUSK,
                    ZOMBIE_VILLAGER
            );


    // =========================
    // Modifier Priority
    // =========================
    //
    // Higher priority is applied first.
    //
    // 1000 is NeoForge's typical default priority.
    //
    private static final int PRIORITY = 1000;


    // =========================
    // Shipwreck Supply
    //
    // 3~10 rolls
    // Single-roll chance equivalent to
    // original Weight 7 / total Weight 84
    // =========================

    private static final int SHIPWRECK_ROLLS_MIN = 3;
    private static final int SHIPWRECK_ROLLS_MAX = 10;

    private static final float SHIPWRECK_LEEK_CHANCE =
            7f / 84f;


    // =========================
    // Pillager Outpost
    //
    // 2~5 rolls
    // Single-roll chance equivalent to
    // original Weight 5 / total Weight 17
    // =========================

    private static final int OUTPOST_ROLLS_MIN = 2;
    private static final int OUTPOST_ROLLS_MAX = 5;

    private static final float OUTPOST_LEEK_CHANCE =
            5f / 17f;


    // =========================
    // Leek Seed Drop Amount
    // =========================

    private static final int SEED_STACK_MIN = 3;
    private static final int SEED_STACK_MAX = 6;


    // =========================
    // Zombie Family
    // =========================

    private static final float ZOMBIE_CHANCE = 0.01f;


    // =========================
    // Constructor
    // =========================
    //
    // NeoForge 26.x LootModifier constructor:
    //
    //     LootModifier(LootItemCondition[] conditions, int priority)
    //
    public AddLeekSeedsModifier(
            LootItemCondition[] conditions,
            int priority
    ) {
        super(conditions, priority);
    }


    // =========================
    // Apply Loot Modifier
    // =========================

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(
            @NotNull ObjectArrayList<ItemStack> loot,
            @NotNull LootContext context
    ) {

        Identifier table = context.getQueriedLootTableId();
        RandomSource random = context.getRandom();


        // =========================
        // Chest Loot
        // =========================

        if (table.equals(SHIPWRECK_SUPPLY)) {

            applyRolls(
                    loot,
                    random,
                    random.nextInt(
                            SHIPWRECK_ROLLS_MIN,
                            SHIPWRECK_ROLLS_MAX + 1
                    ),
                    SHIPWRECK_LEEK_CHANCE
            );

        } else if (table.equals(PILLAGER_OUTPOST)) {

            applyRolls(
                    loot,
                    random,
                    random.nextInt(
                            OUTPOST_ROLLS_MIN,
                            OUTPOST_ROLLS_MAX + 1
                    ),
                    OUTPOST_LEEK_CHANCE
            );
        }


        // =========================
        // Zombie Family
        // =========================

        if (ZOMBIE_FAMILY.contains(table)) {

            if (random.nextFloat() < ZOMBIE_CHANCE) {

                loot.add(
                        new ItemStack(
                                ModItems.LEEK_SEEDS.get()
                        )
                );
            }
        }


        return loot;
    }


    // =========================
    // Roll Helper
    // =========================

    private void applyRolls(
            ObjectArrayList<ItemStack> loot,
            RandomSource random,
            int rolls,
            float chance
    ) {
        for (int i = 0; i < rolls; i++) {
            if (random.nextFloat() < chance) {

                int count = random.nextInt(
                        SEED_STACK_MIN,
                        SEED_STACK_MAX + 1
                );

                loot.add(
                        new ItemStack(
                                ModItems.LEEK_SEEDS.get(),
                                count
                        )
                );
            }
        }
    }


    // =========================
    // Codec
    // =========================

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}