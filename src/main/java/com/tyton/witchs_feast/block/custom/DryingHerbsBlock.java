package com.tyton.witchs_feast.block.custom;

import net.minecraft.block.*;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import org.jetbrains.annotations.Nullable;


public class DryingHerbsBlock extends HorizontalFacingBlock {
  private static final double HERBS_MIN_Y = 12.0;
  private static final double HERBS_MAX_Y = 15.0;
  private static final VoxelShape NORTH_SHAPE =
      Block.createCuboidShape(1.0, HERBS_MIN_Y, 15.0, 15.0, HERBS_MAX_Y, 16.0);
  private static final VoxelShape SOUTH_SHAPE =
      Block.createCuboidShape(1.0, HERBS_MIN_Y, 0.0, 15.0, HERBS_MAX_Y, 1.0);
  private static final VoxelShape WEST_SHAPE =
      Block.createCuboidShape(15.0, HERBS_MIN_Y, 1.0, 16.0, HERBS_MAX_Y, 15.0);
  private static final VoxelShape EAST_SHAPE =
      Block.createCuboidShape(0.0, HERBS_MIN_Y, 1.0, 1.0, HERBS_MAX_Y, 15.0);


  public DryingHerbsBlock(Settings settings) {
    super(settings);
    setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.NORTH));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(FACING);
  }

  @Override
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    return switch (state.get(FACING)) {
      case SOUTH -> SOUTH_SHAPE;
      case WEST -> WEST_SHAPE;
      case EAST -> EAST_SHAPE;
      default -> NORTH_SHAPE;
    };
  }

  @Override
  public @Nullable BlockState getPlacementState(ItemPlacementContext context) {
    Direction side = context.getSide();
    if (side.getAxis().isVertical()) {
      return null;
    }
    World world = context.getWorld();
    BlockPos targetPos = context.getBlockPos().offset(side.getOpposite());
    if (!canSupportMount(world, targetPos, side)) {
      return null;
    }

    return this.getDefaultState().with(FACING, side);
  }

  @Override
  public boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
    Direction facing = state.get(FACING);
    BlockPos targetPos = pos.offset(facing.getOpposite());
    return canSupportMount(world, targetPos, facing);
  }

  @Override
  public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState,
                                              WorldAccess world, BlockPos pos, BlockPos neighborPos) {

    if (direction == state.get(FACING).getOpposite() && !state.canPlaceAt(world, pos)) {
      return Blocks.AIR.getDefaultState();
    }
    return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
  }

  private VoxelShape getMountShape(Direction facing) {
    return switch (facing) {
      case NORTH -> SOUTH_SHAPE;
      case SOUTH -> NORTH_SHAPE;
      case WEST -> EAST_SHAPE;
      default -> WEST_SHAPE;
    };
  }

  private boolean canSupportMount(WorldView world, BlockPos targetPos, Direction clickedFace) {
    BlockState targetState = world.getBlockState(targetPos);
    VoxelShape targetCollision = targetState.getCollisionShape(world, targetPos);
    if (targetCollision.isEmpty()) {
      return false;
    }

    VoxelShape probe = getMountShape(clickedFace);
    return VoxelShapes.matchesAnywhere(probe, targetCollision, BooleanBiFunction.AND);
  }

}