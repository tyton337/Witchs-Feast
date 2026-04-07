package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.block.entity.MixingBowlBlockEntity;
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
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class MixingBowlBlock extends BlockWithEntity implements BlockEntityProvider {
  private static final VoxelShape SHAPE = Block.createCuboidShape(3,0,3,13,6,13);
  public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;
  public enum BowlVariant implements StringIdentifiable {
    BLACK("black"),
    BLUE("blue"),
    BROWN("brown"),
    CLAY("clay"),
    CYAN("cyan"),
    GRAY("gray"),
    GREEN("green"),
    LIGHT_BLUE("light_blue"),
    LIGHT_GRAY("light_gray"),
    LIME("lime"),
    MAGENTA("magenta"),
    ORANGE("orange"),
    PINK("pink"),
    PURPLE("purple"),
    RED("red"),
    WHITE("white"),
    YELLOW("yellow");

    private final String name;

    BowlVariant(String name) {
      this.name = name;
    }

    @Override
    public String asString() {
      return this.name;
    }
  }

  public MixingBowlBlock(BowlVariant variant, Settings settings) {
    super(settings);
    this.setDefaultState(this.stateManager.getDefaultState()
        .with(FACING, Direction.NORTH));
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
    return new MixingBowlBlockEntity(pos, state);
  }

  @Override
  public BlockRenderType getRenderType(BlockState state) {
    return BlockRenderType.MODEL;
  }

  @Override
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    return SHAPE;
  }


  @Override
  public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
    if (state.getBlock() != newState.getBlock()) {
      BlockEntity blockEntity = world.getBlockEntity(pos);
      if (blockEntity instanceof MixingBowlBlockEntity) {
        ItemScatterer.spawn(world, pos, (MixingBowlBlockEntity)blockEntity);
        world.updateComparators(pos,this);
      }
      super.onStateReplaced(state, world, pos, newState, moved);
    }
  }

  @Override
  public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
    if (!world.isClient) {
      BlockEntity blockEntity = world.getBlockEntity(pos);
      if (blockEntity instanceof MixingBowlBlockEntity be) {
        player.openHandledScreen(be);
        return ActionResult.CONSUME; // Use CONSUME on server
      }
    }
    return ActionResult.SUCCESS; // Use SUCCESS on client
  }

  @Override
  public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
    return checkType(type, ModBlockEntities.MIXING_BOWL_BLOCK_ENTITY,
        (world1, pos, state1, be) -> MixingBowlBlockEntity.tick(world1, pos, state1, be));
  }
}
