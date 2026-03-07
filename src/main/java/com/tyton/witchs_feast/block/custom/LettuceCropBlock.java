package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.item.ModItems;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemConvertible;

public class LettuceCropBlock extends CropBlock {

  public LettuceCropBlock(Settings settings) {
    super(settings);
  }

  @Override
  protected ItemConvertible getSeedsItem() {
    return ModItems.LETTUCE_SEEDS;
  }
}
