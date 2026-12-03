package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.block.entity.CookingPotBlockEntity;
import com.tyton.witchs_feast.block.entity.ModBlockEntities;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CookingPotBlock extends StationBlock {
  private static final VoxelShape SHAPE = Block.createCuboidShape(3, 0, 3, 13, 7, 13);
  public static final BooleanProperty LIT = Properties.LIT;
  public static final BooleanProperty HAS_OUTPUT = BooleanProperty.of("has_output");
  public static final BooleanProperty IS_STIRRING = BooleanProperty.of("is_stirring");

  public CookingPotBlock(Settings settings) {
    super(settings, SHAPE);
    setDefaultState(getDefaultState()
        .with(LIT, false)
        .with(HAS_OUTPUT, false)
        .with(IS_STIRRING, false));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    super.appendProperties(builder);
    builder.add(LIT, HAS_OUTPUT, IS_STIRRING);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new CookingPotBlockEntity(pos, state);
  }

  @Nullable
  @Override
  public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state,
                                                                BlockEntityType<T> type) {
    return checkType(type, ModBlockEntities.COOKING_POT_BLOCK_ENTITY, CookingPotBlockEntity::tick);   // both sides:
    // client spawns the particles
  }
}