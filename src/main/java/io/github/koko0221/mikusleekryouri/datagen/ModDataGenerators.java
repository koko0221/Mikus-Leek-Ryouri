
package io.github.koko0221.mikusleekryouri.datagen;

import io.github.koko0221.mikusleekryouri.MikusLeekRyouri;

import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.data.loot.LootTableProvider;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = MikusLeekRyouri.MODID)
public class ModDataGenerators {

    @SubscribeEvent
    public static void onGatherData(GatherDataRegistryEntriesEvent event) {
        event.lootTable(
                new LootTableProvider.SubProviderEntry(
                        ModBlockLootTableProvider::new,
                        LootContextParamSets.BLOCK
                )
        );
    }
}
