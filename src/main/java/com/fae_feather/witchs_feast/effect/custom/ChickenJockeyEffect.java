package com.fae_feather.witchs_feast.effect.custom;

import com.fae_feather.witchs_feast.effect.EffectRemoval;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public class ChickenJockeyEffect extends StatusEffect {
  public ChickenJockeyEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0xFFD700);
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    return true;
  }

  @Override
  public void applyUpdateEffect(LivingEntity entity, int amplifier) {
    if (entity instanceof PlayerEntity player && player.getVehicle() instanceof ChickenEntity chicken) {
      chicken.setYaw(player.getYaw());
      chicken.prevYaw = player.prevYaw;
      chicken.setHeadYaw(player.getHeadYaw());

      if (player.forwardSpeed > 0) {
        float speedMultiplier = 0.18f + (amplifier * 0.05f);
        Vec3d moveDir = Vec3d.fromPolar(0, player.getYaw()).multiply(speedMultiplier);
        chicken.setVelocity(moveDir.x, chicken.getVelocity().y, moveDir.z);
        chicken.velocityDirty = true;
      }
    }
  }

  @Override
  public void onRemoved(LivingEntity entity, AttributeContainer attributes, int amplifier) {
    super.onRemoved(entity, attributes, amplifier);
    if (EffectRemoval.isReapplying()) return;
    if (entity instanceof PlayerEntity player && player.getVehicle() instanceof ChickenEntity) {
      player.stopRiding();
    }
  }
}