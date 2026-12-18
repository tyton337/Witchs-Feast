package com.fae_feather.witchs_feast.effect.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Box;

import java.util.List;

public class CaringEffect extends StatusEffect {
  public CaringEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0x000000);
  }

  @Override
  public void applyUpdateEffect(LivingEntity entity, int amplifier) {
    if (entity.getWorld().isClient) return;
    ServerWorld world = (ServerWorld) entity.getWorld();

    double radius = 5.0;
    Box box = entity.getBoundingBox().expand(radius);

    List<LivingEntity> nearbyEntities = world.getEntitiesByClass(
        LivingEntity.class,
        box,
        e -> e != entity
    );

    for (LivingEntity nearbyEntity : nearbyEntities) {
      if (nearbyEntity instanceof PlayerEntity || nearbyEntity instanceof PassiveEntity) {
        nearbyEntity.heal(1.0f);
      }
    }
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    return duration % 20 == 0;
  }
}
