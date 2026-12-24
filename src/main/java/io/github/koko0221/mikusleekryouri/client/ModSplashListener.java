package io.github.koko0221.mikusleekryouri.client;

import io.github.koko0221.mikusleekryouri.MikusLeekRyouri;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.SplashManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.lang.reflect.Field;
import java.util.List;

@Mod.EventBusSubscriber(
        modid = MikusLeekRyouri.MODID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class ModSplashListener {

    private static final String SPLASH = "什麼叫初音是個軟體而已.....想決鬥嗎？！！！！";

    @SubscribeEvent
    public static void onRegisterReloadListeners(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener(
                (ResourceManagerReloadListener) resourceManager -> injectSplash()
        );
    }

    @SuppressWarnings("unchecked")
    private static void injectSplash() {
        SplashManager splashManager = Minecraft.getInstance().getSplashManager();

        try {
            // 用型別找欄位，避免正式版的欄位名稱混淆後找不到
            for (Field field : SplashManager.class.getDeclaredFields()) {
                if (field.getType() == List.class) {
                    field.setAccessible(true);
                    ((List<String>) field.get(splashManager)).add(SPLASH);
                    return;
                }
            }
        } catch (ReflectiveOperationException e) {
            MikusLeekRyouri.LOGGER.error("無法加入閃爍標語", e);
        }
    }
}