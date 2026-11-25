package com.tyton.witchs_feast.block.custom;

import net.minecraft.block.Blocks;
import net.minecraft.entity.effect.StatusEffects;

public class FarRealmFernBlock extends HabitatFlowerBlock {
  public FarRealmFernBlock(Settings settings) {
    super(StatusEffects.INVISIBILITY, 10, settings, Blocks.END_STONE);
  }
}