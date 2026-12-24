package io.github.koko0221.mikusleekryouri.registry;

import io.github.koko0221.mikusleekryouri.MikusLeekRyouri;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MikusLeekRyouri.MODID);

    public static final RegistryObject<CreativeModeTab> MIKU_TAB =
            TABS.register("miku", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.mikusleekryouri"))
                    .icon(() -> new ItemStack(ModItems.LEEK.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.LEEK.get());
                        output.accept(ModItems.LEEK_SEEDS.get());
                        output.accept(ModItems.LEEK_BUNDLE.get());
                        output.accept(ModItems.MIKU_LEEK_SWORD.get());
                        output.accept(ModItems.BAKED_LEEK.get());
                        output.accept(ModItems.LEEK_SALMON.get());
                        output.accept(ModItems.LEEK_BREAD.get());
                        output.accept(ModItems.LEEK_CHICKEN.get());
                        output.accept(ModItems.GOLDEN_LEEK.get());
                        output.accept(ModItems.LEEK_RAMEN.get());
                        output.accept(ModItems.LEEK_STIR_FRIED_MUTTON.get());
                        output.accept(ModItems.LEEK_PORK_CHOP.get());
                        output.accept(ModItems.LEEK_STEAK.get());
                        output.accept(ModItems.YAMINABE.get());
                        output.accept(PotionUtils.setPotion(
                                new ItemStack(Items.POTION), ModPotions.MIKU_WATER.get()));
                        output.accept(PotionUtils.setPotion(
                                new ItemStack(Items.SPLASH_POTION), ModPotions.MIKU_WATER.get()));
                        output.accept(PotionUtils.setPotion(
                                new ItemStack(Items.LINGERING_POTION), ModPotions.MIKU_WATER.get()));

                        // 初音蔥畫
                        ItemStack painting = new ItemStack(Items.PAINTING);
                        CompoundTag entityTag = painting.getOrCreateTagElement("EntityTag");
                        entityTag.putString("variant", MikusLeekRyouri.MODID + ":painting_miku_leek");
                        output.accept(painting);
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        TABS.register(eventBus);
        eventBus.addListener(ModCreativeModeTabs::onBuildCreativeModeTabContents);
    }

    private static void onBuildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
        ResourceKey<CreativeModeTab> tab = event.getTabKey();

        if (tab == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(ModItems.LEEK_SEEDS.get());
            event.accept(ModItems.LEEK_BUNDLE.get());
        }
        if (tab == CreativeModeTabs.COMBAT) {
            event.accept(ModItems.MIKU_LEEK_SWORD.get());
        }
        if (tab == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.LEEK.get());
            event.accept(ModItems.BAKED_LEEK.get());
            event.accept(ModItems.LEEK_SALMON.get());
            event.accept(ModItems.LEEK_BREAD.get());
            event.accept(ModItems.LEEK_CHICKEN.get());
            event.accept(ModItems.GOLDEN_LEEK.get());
            event.accept(ModItems.LEEK_RAMEN.get());
            event.accept(ModItems.LEEK_STIR_FRIED_MUTTON.get());
            event.accept(ModItems.LEEK_PORK_CHOP.get());
            event.accept(ModItems.LEEK_STEAK.get());
            event.accept(ModItems.YAMINABE.get());
        }
    }
}
