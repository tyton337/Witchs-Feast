package com.fae_feather.witchs_feast.effect.custom;

import net.minecraft.block.BlockState;
import net.minecraft.block.Fertilizable;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BoneMealEffect extends StatusEffect {
  public BoneMealEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0xFFFFFF);
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    return duration > 0;
  }

  @Override
  public void applyUpdateEffect(LivingEntity entity, int amplifier) {
    World world = entity.getWorld();
    if (world.isClient) return;

    BlockPos center = entity.getBlockPos();

    for (BlockPos pos : BlockPos.iterate(center.add(-1, -1, -1), center.add(1, 0, 1))) {
      BlockState state = world.getBlockState(pos);
      if (state.getBlock() instanceof Fertilizable fertilizable) {
        if (fertilizable.isFertilizable(world, pos, state, false)) {
          if (world instanceof ServerWorld serverWorld) {
            fertilizable.grow(serverWorld, world.random, pos, state);
            world.syncWorldEvent(2005, pos, 0);
          }
        }
      }
    }
  }
}
