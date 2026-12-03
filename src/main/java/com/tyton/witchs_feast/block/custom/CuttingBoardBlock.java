package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.block.entity.CuttingBoardBlockEntity;
import com.tyton.witchs_feast.block.entity.ModBlockEntities;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CuttingBoardBlock extends StationBlock {
  private static final VoxelShape SHAPE = Block.createCuboidShape(1, 0, 1, 15, 1, 15);

  public CuttingBoardBlock(Settings settings) {
    super(settings, SHAPE);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new CuttingBoardBlockEntity(pos, state);
  }

  // Runs on both sides: the server does the work, the client spawns the chopping particles
  @Nullable
  @Override
  public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state,
                                                                BlockEntityType<T> type) {
    return checkType(type, ModBlockEntities.CUTTING_BOARD_BLOCK_ENTITY, (w, pos, s, be) -> be.tick(w, pos, s));
  }
}