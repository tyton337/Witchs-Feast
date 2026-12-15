package com.fae_feather.witchs_feast.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.FlowerBlock;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

import java.util.Arrays;
import java.util.Set;

public class HabitatFlowerBlock extends FlowerBlock {
  private final Set<Block> extraFloors;

  public HabitatFlowerBlock(StatusEffect stewEffect, int effectDuration, Settings settings, Block... extraFloors) {
    super(stewEffect, effectDuration, settings);
    this.extraFloors = Set.copyOf(Arrays.asList(extraFloors));
  }

  @Override
  protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
    return super.canPlantOnTop(floor, world, pos) || extraFloors.contains(floor.getBlock());
  }
}