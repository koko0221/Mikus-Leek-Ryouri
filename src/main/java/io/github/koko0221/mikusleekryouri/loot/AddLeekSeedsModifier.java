package io.github.koko0221.mikusleekryouri.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import io.github.koko0221.mikusleekryouri.registry.ModItems;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.Set;


public class AddLeekSeedsModifier extends LootModifier {

    // codecStart(...) 已處理 condition 和 priority
    public static final MapCodec<AddLeekSeedsModifier> CODEC =
            RecordCodecBuilder.mapCodec(
                    instance -> LootModifier.codecStart(instance)
                            .apply(instance, (condition, priority) ->
                                    new AddLeekSeedsModifier(
                                            condition,
                                            java.util.Objects.requireNonNull(priority).intValue()
                                    ))
            );

    // Loot Table IDs
    private static final Identifier SHIPWRECK_SUPPLY =
            Identifier.parse("minecraft:chests/shipwreck_supply");

    private static final Identifier PILLAGER_OUTPOST =
            Identifier.parse("minecraft:chests/pillager_outpost");

    private static final Set<Identifier> ZOMBIE_FAMILY =
            Set.of(
                    Identifier.parse("minecraft:entities/zombie"),
                    Identifier.parse("minecraft:entities/husk"),
                    Identifier.parse("minecraft:entities/zombie_villager")
            );


    // 沉船補給箱：3~10 次，每次機率 7/84
    private static final int SHIPWRECK_ROLLS_MIN = 3;
    private static final int SHIPWRECK_ROLLS_MAX = 10;
    private static final float SHIPWRECK_LEEK_CHANCE = 7f / 84f;

    // 掠奪者前哨站：2~5 次，每次機率 5/17
    private static final int OUTPOST_ROLLS_MIN = 2;
    private static final int OUTPOST_ROLLS_MAX = 5;
    private static final float OUTPOST_LEEK_CHANCE = 5f / 17f;

    // 種子掉落數量
    private static final int SEED_STACK_MIN = 3;
    private static final int SEED_STACK_MAX = 6;

    // 殭屍類
    private static final float ZOMBIE_CHANCE = 0.01f;


    public AddLeekSeedsModifier(
            Optional<Holder<LootItemCondition>> condition,
            int priority
    ) {
        super(condition, priority);
    }


    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(
            @NotNull ObjectArrayList<ItemStack> loot,
            @NotNull LootContext context
    ) {

        Identifier table = context.getQueriedLootTableId();
        RandomSource random = context.getRandom();

        // 寶箱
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

        // 殭屍類
        if (ZOMBIE_FAMILY.contains(table) && random.nextFloat() < ZOMBIE_CHANCE) {
            loot.add(new ItemStack(ModItems.LEEK_SEEDS.get()));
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
                int count = random.nextInt(SEED_STACK_MIN, SEED_STACK_MAX + 1);
                loot.add(new ItemStack(ModItems.LEEK_SEEDS.get(), count));
            }
        }
    }


    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}