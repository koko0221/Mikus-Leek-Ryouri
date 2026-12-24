package io.github.koko0221.mikusleekryouri.registry;

import io.github.koko0221.mikusleekryouri.MikusLeekRyouri;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod.EventBusSubscriber(modid = MikusLeekRyouri.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModBrewing {

    @SubscribeEvent
    public static void registerBrewing(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            addMix(Potions.WATER, Potions.MUNDANE);
            addMix(Potions.AWKWARD, ModPotions.MIKU_WATER.get());
        });
    }

    private static void addMix(Potion from, Potion to) {
        BrewingRecipeRegistry.addRecipe(new IBrewingRecipe() {
            @Override
            public boolean isInput(ItemStack input) {
                boolean isBottle = input.is(Items.POTION)
                        || input.is(Items.SPLASH_POTION)
                        || input.is(Items.LINGERING_POTION);
                return isBottle && PotionUtils.getPotion(input) == from;
            }

            @Override
            public boolean isIngredient(ItemStack ingredient) {
                return ingredient.is(ModItems.LEEK.get());
            }

            @Override
            public ItemStack getOutput(ItemStack input, ItemStack ingredient) {
                if (!isInput(input) || !isIngredient(ingredient)) {
                    return ItemStack.EMPTY;
                }
                return PotionUtils.setPotion(new ItemStack(input.getItem()), to);
            }
        });
    }
}
