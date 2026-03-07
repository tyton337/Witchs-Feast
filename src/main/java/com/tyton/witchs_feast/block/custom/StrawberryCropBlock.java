package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.item.ModItems;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemConvertible;

public class StrawberryCropBlock extends CropBlock {

  public StrawberryCropBlock(Settings settings) {
    super(settings);
  }

  @Override
  protected ItemConvertible getSeedsItem() {
    return ModItems.STRAWBERRY_SEEDS;
  }
}
