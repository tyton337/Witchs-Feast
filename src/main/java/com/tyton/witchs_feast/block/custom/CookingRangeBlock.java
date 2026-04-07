package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.WitchsFeast;
import com.tyton.witchs_feast.block.entity.CookingRangeBlockEntity;
import com.tyton.witchs_feast.block.entity.ModBlockEntities;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CookingRangeBlock extends BlockWithEntity implements BlockEntityProvider {
  public static final BooleanProperty LIT = BooleanProperty.of("lit");
  public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;
  public enum RangeVariant implements StringIdentifiable {
    BLACK_BRICK("black_brick"),
    RED_BRICK("red_brick"),
    SAND_BRICK("sand_brick"),
    STONE_BRICK("stone_brick"),
    WHITE_BRICK("white_brick");

    private final String name;
    RangeVariant(String name) { this.name = name; }
    @Override
    public String asString() { return this.name; }
  }

  public CookingRangeBlock(RangeVariant variant, Settings settings) {
    super(settings.luminance(state -> state.get(LIT) ? 13 : 0).nonOpaque());
    this.setDefaultState(this.stateManager.getDefaultState()
        .with(LIT, false)
        .with(FACING, Direction.NORTH));
  }

  @Override
  public BlockState getPlacementState(ItemPlacementContext ctx) {
    return this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(FACING, LIT);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new CookingRangeBlockEntity(pos, state);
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

  @Override
  public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
    if (world.isClient) return;
    BlockEntity be = world.getBlockEntity(pos);
    if (be instanceof CookingRangeBlockEntity) {
      // Force an initial sync
      world.updateListeners(pos, state, state, 3);
    }
  }

  @Override
  public boolean isTransparent(BlockState state, BlockView world, BlockPos pos) {
    return true;
  }

  @Override
  public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
    return 1.0f;
  }

  @Nullable
  @Override
  public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
    return checkType(type, ModBlockEntities.COOKING_RANGE_BLOCK_ENTITY,
        (world1, pos, state1, blockEntity) -> blockEntity.tick(world1, pos, state1));
  }
}
