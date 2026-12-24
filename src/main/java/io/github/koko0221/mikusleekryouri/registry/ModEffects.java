package io.github.koko0221.mikusleekryouri.registry;

import io.github.koko0221.mikusleekryouri.MikusLeekRyouri;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import io.github.koko0221.mikusleekryouri.effect.SingerEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;

public class ModEffects {

    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, MikusLeekRyouri.MODID);

    public static final RegistryObject<MobEffect> SINGER =
            EFFECTS.register("singer", SingerEffect::new);

    public static void register(IEventBus bus) {
        EFFECTS.register(bus);
    }
}
