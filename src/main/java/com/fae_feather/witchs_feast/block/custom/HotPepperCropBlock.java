package com.fae_feather.witchs_feast.block.custom;

import com.fae_feather.witchs_feast.item.ModItems;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemConvertible;

public class HotPepperCropBlock extends CropBlock {

  public HotPepperCropBlock(Settings settings) {
    super(settings);
  }

  @Override
  protected ItemConvertible getSeedsItem() {
    return ModItems.HOT_PEPPER_SEEDS;
  }
}
