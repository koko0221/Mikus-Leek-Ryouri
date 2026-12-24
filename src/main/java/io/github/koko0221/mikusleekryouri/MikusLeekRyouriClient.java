package io.github.koko0221.mikusleekryouri;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = MikusLeekRyouri.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class MikusLeekRyouriClient {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        MikusLeekRyouri.LOGGER.info("HELLO FROM CLIENT SETUP");
        MikusLeekRyouri.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
