package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.effect.ModEffects;
import net.minecraft.block.Blocks;

public class CrystalClusterFlowerBlock extends HabitatFlowerBlock {
  public CrystalClusterFlowerBlock(Settings settings) {
    super(ModEffects.FORTUITOUS, 10, settings, Blocks.MOSS_BLOCK, Blocks.CLAY, Blocks.ROOTED_DIRT);
  }
}