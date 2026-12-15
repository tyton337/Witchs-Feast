package com.fae_feather.witchs_feast.block.custom;

import com.fae_feather.witchs_feast.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.item.ItemConvertible;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;

public class OnionCropBlock extends CropBlock {
  public static final int MAX_AGE = 7;
  public static final IntProperty AGE = IntProperty.of("age", 0, MAX_AGE);

  private static final VoxelShape[] AGE_TO_SHAPE = new VoxelShape[]{
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 3.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 7.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 10.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 16.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 25.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 29.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 29.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 14.0, 16.0)
  };

  public OnionCropBlock(Settings settings) {
    super(settings);
  }

  @Override
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    return AGE_TO_SHAPE[this.getAge(state)];
  }

  @Override
  public int getMaxAge() {
    return MAX_AGE;
  }

  @Override
  protected ItemConvertible getSeedsItem() {
    return ModItems.ONION_SEEDS;
  }

  @Override
  public IntProperty getAgeProperty() {
    return AGE;
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(AGE);
  }
}
