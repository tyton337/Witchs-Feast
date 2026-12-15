package com.fae_feather.witchs_feast.block.custom;

import com.fae_feather.witchs_feast.block.entity.CookingRangeBlockEntity;
import com.fae_feather.witchs_feast.block.entity.ModBlockEntities;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CookingRangeBlock extends StationBlock {
  public static final BooleanProperty LIT = BooleanProperty.of("lit");

  public enum RangeVariant implements StringIdentifiable {
    BLACK_BRICK("black_brick"),
    RED_BRICK("red_brick"),
    SAND_BRICK("sand_brick"),
    STONE_BRICK("stone_brick"),
    WHITE_BRICK("white_brick");

    private final String name;

    RangeVariant(String name) {
      this.name = name;
    }

    @Override
    public String asString() {
      return this.name;
    }
  }

  public CookingRangeBlock(RangeVariant variant, Settings settings) {
    super(settings.luminance(state -> state.get(LIT) ? 13 : 0).nonOpaque(), null);
    setDefaultState(getDefaultState().with(LIT, false));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    super.appendProperties(builder);
    builder.add(LIT);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new CookingRangeBlockEntity(pos, state);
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
  public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state,
                                                                BlockEntityType<T> type) {
    return serverTicker(world, type, ModBlockEntities.COOKING_RANGE_BLOCK_ENTITY,
        (w, pos, s, be) -> be.tick(w, pos, s));
  }
}