package com.fae_feather.witchs_feast.block.custom;

import net.minecraft.block.Blocks;
import net.minecraft.entity.effect.StatusEffects;

public class DeepDarkFlowerBlock extends HabitatFlowerBlock {
  public DeepDarkFlowerBlock(Settings settings) {
    super(StatusEffects.LUCK, 10, settings, Blocks.DEEPSLATE, Blocks.SCULK);
  }
}