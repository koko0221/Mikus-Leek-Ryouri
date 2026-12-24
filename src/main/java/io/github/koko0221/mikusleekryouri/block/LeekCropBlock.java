package io.github.koko0221.mikusleekryouri.block;

import io.github.koko0221.mikusleekryouri.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;

public class LeekCropBlock extends CropBlock {

    public LeekCropBlock(Properties properties) {
        super(properties);
    }

    @Override
    public int getMaxAge() {
        return 7;
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return ModItems.LEEK_SEEDS.get();
    }

    // 光照 >= 9 才能種植和留存
    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (level.getRawBrightness(pos, 0) < 9) {
            return false;
        }
        return super.canSurvive(state, level, pos);
    }
}
