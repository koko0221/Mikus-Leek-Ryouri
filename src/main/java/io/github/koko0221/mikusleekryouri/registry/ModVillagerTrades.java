package io.github.koko0221.mikusleekryouri.registry;

import io.github.koko0221.mikusleekryouri.MikusLeekRyouri;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import java.util.List;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.event.village.WandererTradesEvent;

@Mod.EventBusSubscriber(modid = MikusLeekRyouri.MODID)
public class ModVillagerTrades {

    @SubscribeEvent
    public static void onVillagerTrades(VillagerTradesEvent event) {
        if (event.getType() == VillagerProfession.FARMER) {
            List<VillagerTrades.ItemListing> level1Trades = event.getTrades().get(1);
            level1Trades.add((trader, random) -> new MerchantOffer(
                    new ItemStack(ModItems.LEEK.get(), 16),
                    new ItemStack(Items.EMERALD),
                    12, 1, 0.05F));
        }
    }

    @SubscribeEvent
    public static void onWandererTrades(WandererTradesEvent event) {
        event.getGenericTrades().add((trader, random) -> new MerchantOffer(
                new ItemStack(Items.EMERALD),
                new ItemStack(ModItems.LEEK_SEEDS.get()),
                12, 1, 0.05F));
    }
}
