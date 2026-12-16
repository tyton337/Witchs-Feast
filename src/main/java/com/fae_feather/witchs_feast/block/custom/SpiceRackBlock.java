package com.fae_feather.witchs_feast.block.custom;

import com.fae_feather.witchs_feast.block.entity.SpiceRackBlockEntity;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class SpiceRackBlock extends BlockWithEntity {
  public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;

  private static final VoxelShape NORTH = Block.createCuboidShape(0, 0, 10.5, 16, 16, 16);
  private static final VoxelShape SOUTH = Block.createCuboidShape(0, 0, 0, 16, 16, 5.5);
  private static final VoxelShape EAST = Block.createCuboidShape(0, 0, 0, 5.5, 16, 16);
  private static final VoxelShape WEST = Block.createCuboidShape(10.5, 0, 0, 16, 16, 16);

  public SpiceRackBlock(Settings settings) {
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
      case SOUTH -> SOUTH;
      case EAST -> EAST;
      case WEST -> WEST;
      default -> NORTH;
    };
  }

  @Override
  public @Nullable BlockState getPlacementState(ItemPlacementContext context) {
    return getDefaultState().with(FACING, context.getHorizontalPlayerFacing().getOpposite());
  }

  @Override
  public BlockState rotate(BlockState state, BlockRotation rotation) {
    return state.with(FACING, rotation.rotate(state.get(FACING)));
  }

  @Override
  public BlockState mirror(BlockState state, BlockMirror mirror) {
    return state.rotate(mirror.getRotation(state.get(FACING)));
  }

  @Override
  public BlockRenderType getRenderType(BlockState state) {
    return BlockRenderType.MODEL;
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new SpiceRackBlockEntity(pos, state);
  }

  @Override
  public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand,
                            BlockHitResult hit) {
    if (!world.isClient) {
      NamedScreenHandlerFactory factory = state.createScreenHandlerFactory(world, pos);
      if (factory != null) {
        player.openHandledScreen(factory);
      }
    }
    return ActionResult.success(world.isClient);
  }

  @Override
  public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
    if (state.getBlock() != newState.getBlock()) {
      if (world.getBlockEntity(pos) instanceof Inventory inventory) {
        ItemScatterer.spawn(world, pos, inventory);
        world.updateComparators(pos, this);
      }
      super.onStateReplaced(state, world, pos, newState, moved);
    }
  }

  @Override
  public boolean hasComparatorOutput(BlockState state) {
    return true;
  }

  @Override
  public int getComparatorOutput(BlockState state, World world, BlockPos pos) {
    return ScreenHandler.calculateComparatorOutput(world.getBlockEntity(pos));
  }
}
