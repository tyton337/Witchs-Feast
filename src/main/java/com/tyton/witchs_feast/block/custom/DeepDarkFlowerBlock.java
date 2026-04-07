package com.tyton.witchs_feast.block.custom;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FlowerBlock;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class DeepDarkFlowerBlock extends FlowerBlock {
  public DeepDarkFlowerBlock(Settings settings) {
    super(StatusEffects.LUCK, 10, settings);
  }

  @Override
  protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
    return super.canPlantOnTop(floor, world, pos) || floor.isOf(Blocks.DEEPSLATE) || floor.isOf(Blocks.SCULK);
  }
}