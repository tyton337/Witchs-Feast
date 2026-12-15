package com.fae_feather.witchs_feast.block.custom;

import com.fae_feather.witchs_feast.effect.ModEffects;
import net.minecraft.block.Blocks;

public class CorpseGraceFlowerBlock extends HabitatFlowerBlock {
  public CorpseGraceFlowerBlock(Settings settings) {
    super(ModEffects.REPEL_UNDEAD, 10, settings, Blocks.SOUL_SAND, Blocks.SOUL_SOIL);
  }
}