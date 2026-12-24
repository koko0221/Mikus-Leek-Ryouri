package io.github.koko0221.mikusleekryouri.registry;

import io.github.koko0221.mikusleekryouri.MikusLeekRyouri;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraftforge.registries.ForgeRegistries;

public class ModPotions {

    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(ForgeRegistries.POTIONS, MikusLeekRyouri.MODID);

    public static final RegistryObject<Potion> MIKU_WATER =
            POTIONS.register("miku_water", () -> new Potion("miku_water",
                    new MobEffectInstance(ModEffects.SINGER.get(), 3780, 0, false, true, true)));

    public static void register(IEventBus bus) {
        POTIONS.register(bus);
    }
}
