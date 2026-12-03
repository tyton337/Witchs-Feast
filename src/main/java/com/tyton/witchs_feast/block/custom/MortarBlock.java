package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.block.entity.ModBlockEntities;
import com.tyton.witchs_feast.block.entity.MortarBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class MortarBlock extends StationBlock {
  private static final VoxelShape SHAPE = Block.createCuboidShape(5, 0, 5, 11, 5, 11);

  public MortarBlock(Settings settings) {
    super(settings, SHAPE);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new MortarBlockEntity(pos, state);
  }

  @Nullable
  @Override
  public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state,
                                                                BlockEntityType<T> type) {
    return checkType(type, ModBlockEntities.MORTAR_BLOCK_ENTITY, (w, pos, s, be) -> be.tick(w, pos, s));   // both
    // sides: client spawns the particles
  }
}