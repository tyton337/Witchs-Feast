package com.tyton.witchs_feast.block.custom;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FlowerBlock;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class LushCaveFlowerBlock extends FlowerBlock {
  public LushCaveFlowerBlock(Settings settings) {
    super(StatusEffects.INVISIBILITY, 10, settings);
  }

  @Override
  protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
    return super.canPlantOnTop(floor, world, pos)
        || floor.isOf(Blocks.MOSS_BLOCK)
        || floor.isOf(Blocks.CLAY)
        || floor.isOf(Blocks.ROOTED_DIRT);
  }
}