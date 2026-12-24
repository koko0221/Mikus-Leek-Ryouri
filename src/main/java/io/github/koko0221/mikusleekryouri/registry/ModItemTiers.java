package io.github.koko0221.mikusleekryouri.registry;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public class ModItemTiers {

    public static final Tier MIKU_LEEK_MATERIAL = new ForgeTier(
            3, 390, 15F, 1F, 37,
            BlockTags.NEEDS_DIAMOND_TOOL,
            () -> Ingredient.EMPTY);
}
