package io.github.koko0221.mikusleekryouri.registry;

import net.minecraft.world.level.block.ComposterBlock;

public class ModCompostables {

    public static void register() {
        ComposterBlock.COMPOSTABLES.put(ModItems.LEEK.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(ModItems.LEEK_SEEDS.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ModItems.LEEK_BUNDLE.get(), 0.85F);
    }
}
