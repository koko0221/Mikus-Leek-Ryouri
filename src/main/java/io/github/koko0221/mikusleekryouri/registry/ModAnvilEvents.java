package io.github.koko0221.mikusleekryouri.registry;

import java.util.Map;
import io.github.koko0221.mikusleekryouri.MikusLeekRyouri;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.event.AnvilUpdateEvent;

@Mod.EventBusSubscriber(modid = MikusLeekRyouri.MODID)
public class ModAnvilEvents {

    @SubscribeEvent
    public static void onAnvilUpdate(AnvilUpdateEvent event) {
        ItemStack left = event.getLeft();
        if (!left.is(ModItems.MIKU_LEEK_SWORD.get())) {
            return;
        }

        Map<Enchantment, Integer> rightEnchants = EnchantmentHelper.getEnchantments(event.getRight());
        if (rightEnchants.isEmpty()) {
            return;
        }

        Map<Enchantment, Integer> merged = EnchantmentHelper.getEnchantments(left);
        int appliedCount = 0;

        for (Map.Entry<Enchantment, Integer> entry : rightEnchants.entrySet()) {
            Enchantment enchantment = entry.getKey();
            if (!enchantment.canEnchant(left)) {
                continue;
            }
            int rightLevel = entry.getValue();
            int leftLevel = merged.getOrDefault(enchantment, 0);
            int newLevel = leftLevel == rightLevel ? leftLevel + 1 : Math.max(leftLevel, rightLevel);
            merged.put(enchantment, Math.min(newLevel, enchantment.getMaxLevel()));
            appliedCount++;
        }

        if (appliedCount == 0) {
            return;
        }

        ItemStack output = left.copy();
        EnchantmentHelper.setEnchantments(merged, output);
        event.setOutput(output);
        event.setCost(Math.max(1, appliedCount));
        event.setMaterialCost(1);
    }
}
