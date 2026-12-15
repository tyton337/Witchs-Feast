package com.fae_feather.witchs_feast.block.custom;

import com.fae_feather.witchs_feast.item.ModItems;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemConvertible;

public class CeleryCropBlock extends CropBlock {

  public CeleryCropBlock(Settings settings) {
    super(settings);
  }

  @Override
  protected ItemConvertible getSeedsItem() {
    return ModItems.CELERY_SEEDS;
  }
}
