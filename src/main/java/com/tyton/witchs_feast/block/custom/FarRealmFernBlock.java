package com.tyton.witchs_feast.block.custom;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FlowerBlock;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class FarRealmFernBlock extends FlowerBlock {
  public FarRealmFernBlock(Settings settings) {
    // Status effect and duration given when made into suspicious stew
    super(StatusEffects.INVISIBILITY, 10, settings);
  }

  @Override
  protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
    // super allows Dirt/Grass; floor.isOf(Blocks.END_STONE) allows the End
    return super.canPlantOnTop(floor, world, pos) || floor.isOf(Blocks.END_STONE);
  }
}