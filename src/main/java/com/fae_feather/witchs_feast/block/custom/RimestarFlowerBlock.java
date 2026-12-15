package com.fae_feather.witchs_feast.block.custom;

import net.minecraft.block.Blocks;
import net.minecraft.entity.effect.StatusEffects;

public class RimestarFlowerBlock extends HabitatFlowerBlock {
  public RimestarFlowerBlock(Settings settings) {
    super(StatusEffects.FIRE_RESISTANCE, 10, settings, Blocks.SNOW_BLOCK, Blocks.PACKED_ICE, Blocks.POWDER_SNOW);
  }
}