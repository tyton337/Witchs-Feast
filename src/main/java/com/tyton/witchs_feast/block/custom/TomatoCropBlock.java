package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.item.ModItems;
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

public class TomatoCropBlock extends CropBlock {
  public static final int MAX_AGE = 8;
  public static final IntProperty AGE = IntProperty.of("age", 0, MAX_AGE);

  private static final VoxelShape[] AGE_TO_SHAPE = new VoxelShape[]{
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 5.0, 16.0),  // age 0
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 11.0, 16.0), // age 1
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 14.0, 16.0), // age 2
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 24.0, 16.0), // age 3
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 32.0, 16.0), // age 4
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 32.0, 16.0), // age 5
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 32.0, 16.0), // age 6
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 32.0, 16.0), // age 7
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 32.0, 16.0)  // age 8
  };

  public TomatoCropBlock(Settings settings) {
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
    return ModItems.TOMATO_SEEDS;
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
