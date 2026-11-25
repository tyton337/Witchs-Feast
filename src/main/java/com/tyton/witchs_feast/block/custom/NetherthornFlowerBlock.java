package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.effect.ModEffects;
import net.minecraft.block.Blocks;

public class NetherthornFlowerBlock extends HabitatFlowerBlock {
  public NetherthornFlowerBlock(Settings settings) {
    super(ModEffects.MIDAS_TOUCH, 10, settings, Blocks.NETHERRACK);
  }
}