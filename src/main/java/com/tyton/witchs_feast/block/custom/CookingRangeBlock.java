package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.WitchsFeast;
import com.tyton.witchs_feast.block.entity.CookingRangeBlockEntity;
import com.tyton.witchs_feast.block.entity.ModBlockEntities;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CookingRangeBlock extends BlockWithEntity implements BlockEntityProvider {
  private static final VoxelShape SHAPE = Block.createCuboidShape(5,0,5,11,5,11);
  public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;

  public CookingRangeBlock(Settings settings) {
    super(settings);
    this.setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.NORTH));
  }

  @Override
  public BlockState getPlacementState(ItemPlacementContext ctx) {
    return this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(FACING);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new CookingRangeBlockEntity(pos, state);
  }

  @Override
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    return SHAPE;
  }

  @Override
  public BlockRenderType getRenderType(BlockState state) {
    return BlockRenderType.MODEL;
  }

  @Override
  public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
    if (state.getBlock() != newState.getBlock()) {
      BlockEntity blockEntity = world.getBlockEntity(pos);
      if (blockEntity instanceof CookingRangeBlockEntity cookingRange) {
        ItemScatterer.spawn(world, pos, cookingRange);
        world.updateComparators(pos, this);
      }
      super.onStateReplaced(state, world, pos, newState, moved);
    }
  }

  @Override
  public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
    if (!world.isClient) {
      BlockEntity blockEntity = world.getBlockEntity(pos);

      if (blockEntity instanceof CookingRangeBlockEntity cookingRange) {
        player.openHandledScreen(cookingRange);
      } else {
        WitchsFeast.LOGGER.error("Invalid BlockEntity at " + pos + ": " + blockEntity);
      }
    }
    return ActionResult.SUCCESS;
  }

  @Nullable
  @Override
  public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
    return checkType(type, ModBlockEntities.COOKING_RANGE_BLOCK_ENTITY, (world1, pos, state1, be) -> be.tick(world1, pos, state1));
  }
}
