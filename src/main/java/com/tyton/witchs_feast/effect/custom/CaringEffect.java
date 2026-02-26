package com.tyton.witchs_feast.effect.custom;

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
    // Only run on server
    if (entity.getWorld().isClient) return;
    ServerWorld world = (ServerWorld) entity.getWorld();

    // Define radius
    double radius = 5.0;
    Box box = entity.getBoundingBox().expand(radius);

    // Find nearby living entities
    List<LivingEntity> nearbyEntities = world.getEntitiesByClass(
        LivingEntity.class,
        box,
        e -> e != entity // Don't heal yourself
    );

    for (LivingEntity nearbyEntity : nearbyEntities) {
      if (entity instanceof PlayerEntity || entity instanceof PassiveEntity) {
        nearbyEntity.heal(1.0f);
      }
    }
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    // Apply every 20 ticks (1 second)
    return duration % 20 == 0;
  }
}
