package com.tyton.witchs_feast.block.custom;

import com.tyton.witchs_feast.block.entity.MixingBowlBlockEntity;
import com.tyton.witchs_feast.block.entity.ModBlockEntities;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class MixingBowlBlock extends StationBlock {
  private static final VoxelShape SHAPE = Block.createCuboidShape(3, 0, 3, 13, 6, 13);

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
    super(settings, SHAPE);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new MixingBowlBlockEntity(pos, state);
  }

  @Nullable
  @Override
  public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state,
                                                                BlockEntityType<T> type) {
    return checkType(type, ModBlockEntities.MIXING_BOWL_BLOCK_ENTITY, MixingBowlBlockEntity::tick);   // both sides:
    // client spawns the particles
  }
}