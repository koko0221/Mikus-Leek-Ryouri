package io.github.koko0221.mikusleekryouri.loot;

import com.mojang.serialization.Codec;
import io.github.koko0221.mikusleekryouri.registry.ModItems;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import javax.annotation.Nonnull;
import java.util.Set;

public class AddLeekSeedsModifier extends LootModifier {

    public static final Codec<AddLeekSeedsModifier> CODEC = Codec.unit(AddLeekSeedsModifier::new);

    private static final ResourceLocation SHIPWRECK_SUPPLY =
            new ResourceLocation("minecraft:chests/shipwreck_supply");
    private static final ResourceLocation PILLAGER_OUTPOST =
            new ResourceLocation("minecraft:chests/pillager_outpost");
    private static final ResourceLocation ZOMBIE =
            new ResourceLocation("minecraft:entities/zombie");
    private static final ResourceLocation HUSK =
            new ResourceLocation("minecraft:entities/husk");
    private static final ResourceLocation ZOMBIE_VILLAGER =
            new ResourceLocation("minecraft:entities/zombie_villager");
    private static final Set<ResourceLocation> ZOMBIE_FAMILY = Set.of(ZOMBIE, HUSK, ZOMBIE_VILLAGER);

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

        if (table.equals(SHIPWRECK_SUPPLY)) {
            applyRolls(loot, random, random.nextInt(3, 11), 7f / 84f);
        } else if (table.equals(PILLAGER_OUTPOST)) {
            applyRolls(loot, random, random.nextInt(2, 6), 5f / 17f);
        }

        if (ZOMBIE_FAMILY.contains(table) && random.nextFloat() < 0.01f) {
            loot.add(new ItemStack(ModItems.LEEK_SEEDS.get()));
        }
        return loot;
    }

    private void applyRolls(ObjectArrayList<ItemStack> loot, RandomSource random, int rolls, float chance) {
        for (int i = 0; i < rolls; i++) {
            if (random.nextFloat() < chance) {
                loot.add(new ItemStack(ModItems.LEEK_SEEDS.get(), random.nextInt(3, 7)));
            }
        }
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
