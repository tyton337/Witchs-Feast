package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.block.entity.CookingPotBlockEntity;
import com.tyton.witchs_feast.block.entity.ModBlockEntities;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.Properties;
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

public class CookingPotBlock extends BlockWithEntity implements BlockEntityProvider {
  private static final VoxelShape SHAPE = Block.createCuboidShape(3,0,3,13,7,13);
  public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;
  public static final BooleanProperty LIT = Properties.LIT;
  public static final BooleanProperty HAS_OUTPUT = BooleanProperty.of("has_output");
  public static final BooleanProperty IS_STIRRING = BooleanProperty.of("is_stirring");

  public CookingPotBlock(Settings settings) {
    super(settings);
    this.setDefaultState(this.stateManager.getDefaultState()
        .with(FACING, Direction.NORTH)
        .with(LIT, false)
        .with(HAS_OUTPUT, false)
        .with(IS_STIRRING, false));
  }

  @Override
  public BlockState getPlacementState(ItemPlacementContext ctx) {
    return this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(LIT, HAS_OUTPUT, IS_STIRRING, FACING);
  }

  @Override
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    return SHAPE;
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new CookingPotBlockEntity(pos, state);
  }


  @Override
  public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
    if (state.getBlock() != newState.getBlock()) {
      BlockEntity blockEntity = world.getBlockEntity(pos);
      if (blockEntity instanceof CookingPotBlockEntity) {
        ItemScatterer.spawn(world, pos, (CookingPotBlockEntity)blockEntity);
        world.updateComparators(pos,this);
      }
      super.onStateReplaced(state, world, pos, newState, moved);
    }
  }

  @Override
  public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
    if (!world.isClient) {
      BlockEntity blockEntity = world.getBlockEntity(pos);

      if (blockEntity instanceof CookingPotBlockEntity be) {
        player.openHandledScreen(be);
      }
    }
    return ActionResult.SUCCESS;
  }

  @Override
  public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
    return checkType(type, ModBlockEntities.COOKING_POT_BLOCK_ENTITY,
        (world1, pos, state1, be) -> CookingPotBlockEntity.tick(world1, pos, state1, be));
  }

  @Override
  public BlockRenderType getRenderType(BlockState state) {
    // This is mandatory for BlockWithEntity to show its model!
    return BlockRenderType.MODEL;
  }
}
