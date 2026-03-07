package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.item.ModItems;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemConvertible;

public class OnionCropBlock extends CropBlock {

  public OnionCropBlock(Settings settings) {
    super(settings);
  }

  @Override
  protected ItemConvertible getSeedsItem() {
    return ModItems.ONION_SEEDS;
  }
}
