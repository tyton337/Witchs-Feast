package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.effect.ModEffects;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FlowerBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class NetherrackFlowerBlock extends FlowerBlock {
  public NetherrackFlowerBlock(Settings settings) {
    super(ModEffects.MIDAS_TOUCH, 10, settings);
  }

  @Override
  protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
    return super.canPlantOnTop(floor, world, pos) || floor.isOf(Blocks.NETHERRACK);
  }
}