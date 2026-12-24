package io.github.koko0221.mikusleekryouri.registry;

import io.github.koko0221.mikusleekryouri.MikusLeekRyouri;
import io.github.koko0221.mikusleekryouri.item.ContainerFoodItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SwordItem;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MikusLeekRyouri.MODID);

    public static final RegistryObject<Item> LEEK =
            ITEMS.register("leek", () -> new Item(food(1, 0.3F)));

    public static final RegistryObject<Item> LEEK_SEEDS =
            ITEMS.register("leek_seeds", () -> new ItemNameBlockItem(ModBlocks.LEEK_CROP.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> LEEK_BUNDLE =
            ITEMS.register("leek_bundle", () -> new BlockItem(ModBlocks.LEEK_BUNDLE.get(), new Item.Properties()));

    public static final RegistryObject<Item> BAKED_LEEK =
            ITEMS.register("baked_leek", () -> new Item(food(2, 0.3F)));

    public static final RegistryObject<Item> LEEK_SALMON =
            ITEMS.register("leek_salmon", () -> new Item(food(8, 0.8F)));

    public static final RegistryObject<Item> LEEK_BREAD =
            ITEMS.register("leek_bread", () -> new Item(food(6, 0.6F)));

    public static final RegistryObject<Item> LEEK_CHICKEN =
            ITEMS.register("leek_chicken", () -> new Item(food(8, 0.6F)));

    public static final RegistryObject<Item> GOLDEN_LEEK =
            ITEMS.register("golden_leek", () -> new Item(food(6, 1.2F)));

    public static final RegistryObject<Item> LEEK_PORK_CHOP =
            ITEMS.register("leek_pork_chop", () -> new Item(food(10, 0.8F)));

    public static final RegistryObject<Item> LEEK_STEAK =
            ITEMS.register("leek_steak", () -> new Item(food(10, 0.8F)));

    public static final RegistryObject<Item> LEEK_RAMEN =
            ITEMS.register("leek_ramen", () -> new ContainerFoodItem(food(12, 0.8F), Items.BOWL));

    public static final RegistryObject<Item> LEEK_STIR_FRIED_MUTTON =
            ITEMS.register("leek_stir_fried_mutton", () -> new ContainerFoodItem(food(8, 0.8F), Items.BOWL));

    public static final RegistryObject<Item> YAMINABE =
            ITEMS.register("yaminabe", () -> new ContainerFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .food(new FoodProperties.Builder()
                                    .nutrition(12)
                                    .saturationMod(0.1F)
                                    .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 600, 0), 1.0F)
                                    .build()),
                    Items.BUCKET,
                    78));

    public static final RegistryObject<Item> MIKU_LEEK_SWORD =
            ITEMS.register("miku_leek_sword", () -> new SwordItem(ModItemTiers.MIKU_LEEK_MATERIAL, 3, -2.4F, new Item.Properties()));

    private static Item.Properties food(int nutrition, float saturation) {
        return new Item.Properties().food(new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationMod(saturation)
                .build());
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
