package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.item.ModItems;
import net.minecraft.block.*;
import net.minecraft.item.ItemConvertible;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class TomatoCropBlock extends CropBlock {
  public static final int MAX_AGE = 8;
  public static final IntProperty AGE = IntProperty.of("age",0,8);
  private static final VoxelShape[] AGE_TO_SHAPE = new VoxelShape[]{
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 5.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 11.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 15.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 24.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 32.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 32.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 32.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 32.0, 16.0),
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 32.0, 16.0)
  };

  @Override
  public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
    int age = this.getAge(state);
    if (age < getMaxAge() && world.getBaseLightLevel(pos, 0) >= 9) {
      float moisture = getAvailableMoisture(this, world, pos);
      if (random.nextInt((int)(25.0F / moisture) + 1) == 0) {
        if (age == 2 && world.getBlockState(pos.down()).isOf(Blocks.FARMLAND)) {
          if (world.isAir(pos.up())) {
            world.setBlockState(pos, this.withAge(3), 2);
            world.setBlockState(pos.up(), this.withAge(3), 2);
          }
        } else if (world.getBlockState(pos.down()).isOf(this)) {
          world.setBlockState(pos, this.withAge(age + 1), 2);
          world.setBlockState(pos.down(), this.withAge(age + 1), 2);
        } else {
          world.setBlockState(pos, this.withAge(age + 1), 2);
        }
      }
    }
  }

  @Override
  public void applyGrowth(World world, BlockPos pos, BlockState state) {
    int nextAge = Math.min(this.getAge(state) + this.getGrowthAmount(world), this.getMaxAge());
    if (world.getBlockState(pos.down()).isOf(Blocks.FARMLAND)) {
      world.setBlockState(pos, this.withAge(nextAge), 2);
      if (nextAge >= 3 && world.isAir(pos.up())) {
        world.setBlockState(pos.up(), this.withAge(nextAge), 2);
      } else if (world.getBlockState(pos.up()).isOf(this)) {
        world.setBlockState(pos.up(), this.withAge(nextAge), 2);
      }
    } else {
      world.setBlockState(pos, this.withAge(nextAge), 2);
      if (world.getBlockState(pos.down()).isOf(this)) {
        world.setBlockState(pos.down(), this.withAge(nextAge), 2);
      }
    }
  }

  @Override
  public boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
    if (world.getBlockState(pos.down()).isOf(Blocks.FARMLAND)) {
      return true;
    }
    BlockState below = world.getBlockState(pos.down());
    return below.isOf(this);
  }

  @Override
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    return AGE_TO_SHAPE[state.get(this.getAgeProperty())];
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(AGE);
  }

  public TomatoCropBlock(Settings settings) {
    super(settings);
  }

  @Override
  protected ItemConvertible getSeedsItem() {
    return ModItems.TOMATO_SEEDS;
  }

  @Override
  public int getMaxAge() {
    return MAX_AGE;
  }

  @Override
  protected IntProperty getAgeProperty() {
    return AGE;
  }
}
