package io.github.koko0221.mikusleekryouri;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import io.github.koko0221.mikusleekryouri.registry.ModBlocks;
import io.github.koko0221.mikusleekryouri.registry.ModCompostables;
import io.github.koko0221.mikusleekryouri.registry.ModCreativeModeTabs;
import io.github.koko0221.mikusleekryouri.registry.ModEffects;
import io.github.koko0221.mikusleekryouri.registry.ModItems;
import io.github.koko0221.mikusleekryouri.registry.ModLootModifiers;
import io.github.koko0221.mikusleekryouri.registry.ModPaintings;
import io.github.koko0221.mikusleekryouri.registry.ModPotions;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MikusLeekRyouri.MODID)
public class MikusLeekRyouri {

    public static final String MODID = "mikusleekryouri";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MikusLeekRyouri() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);

        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModEffects.register(modEventBus);
        ModPotions.register(modEventBus);
        ModLootModifiers.register(modEventBus);
        ModPaintings.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(ModCompostables::register);
        LOGGER.info("Miku's Leek Ryouri common setup loaded!");
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("Miku's Leek Ryouri server starting!");
    }
}
