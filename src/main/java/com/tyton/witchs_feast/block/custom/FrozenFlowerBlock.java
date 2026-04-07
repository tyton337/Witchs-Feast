package com.tyton.witchs_feast.block.custom;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FlowerBlock;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class FrozenFlowerBlock extends FlowerBlock {
  public FrozenFlowerBlock(Settings settings) {
    // Status effect and duration given when made into suspicious stew
    super(StatusEffects.FIRE_RESISTANCE, 10, settings);
  }

  @Override
  protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
    // Allows placement on Snow, Packed Ice, and standard Dirt/Grass
    return super.canPlantOnTop(floor, world, pos)
        || floor.isOf(Blocks.SNOW_BLOCK)
        || floor.isOf(Blocks.PACKED_ICE)
        || floor.isOf(Blocks.POWDER_SNOW);
  }
}