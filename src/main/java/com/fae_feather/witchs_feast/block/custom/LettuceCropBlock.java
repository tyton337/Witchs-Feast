package com.fae_feather.witchs_feast.block.custom;

import com.fae_feather.witchs_feast.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.item.ItemConvertible;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;

public class LettuceCropBlock extends CropBlock {
  private static final VoxelShape[] AGE_TO_SHAPE = new VoxelShape[]{
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 2.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 4.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 6.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 10.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 12.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 14.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 16.0, 16.0)
  };

  @Override
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    return AGE_TO_SHAPE[getAge(state)];
  }

  public LettuceCropBlock(Settings settings) {
    super(settings);
  }

  @Override
  protected ItemConvertible getSeedsItem() {
    return ModItems.LETTUCE_SEEDS;
  }
}
