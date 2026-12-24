package io.github.koko0221.mikusleekryouri.registry;

import io.github.koko0221.mikusleekryouri.MikusLeekRyouri;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraftforge.registries.ForgeRegistries;

public class ModPaintings {

    public static final DeferredRegister<PaintingVariant> PAINTINGS =
            DeferredRegister.create(ForgeRegistries.PAINTING_VARIANTS, MikusLeekRyouri.MODID);

    public static final RegistryObject<PaintingVariant> PAINTING_MIKU_LEEK =
            PAINTINGS.register("painting_miku_leek", () -> new PaintingVariant(48, 48));

    public static void register(IEventBus bus) {
        PAINTINGS.register(bus);
    }
}
