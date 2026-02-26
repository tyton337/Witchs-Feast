package com.tyton.witchs_feast.effect.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public class SwimInAirEffect extends StatusEffect {

  public SwimInAirEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0xADD8E6);

    // Slightly slower base speed (reduced from 0.8 to 0.4)
    this.addAttributeModifier(EntityAttributes.GENERIC_MOVEMENT_SPEED,
        "710714E5-056E-446E-9E6D-E446E66A2318",
        0.4,
        EntityAttributeModifier.Operation.MULTIPLY_TOTAL);
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    return true;
  }

  @Override
  public void applyUpdateEffect(LivingEntity entity, int amplifier) {
    if (entity instanceof PlayerEntity player) {
      player.setSwimming(true);

      if (!player.isOnGround()) {
        player.setNoGravity(true);

        // Directional Movement toward crosshair
        if (player.forwardSpeed > 0) {
          Vec3d look = player.getRotationVec(1.0F);
          // Reduced swim power (from 0.25 to 0.12) for a "slightly slower" feel
          double swimPower = 0.1 * (amplifier + 1);

          player.addVelocity(
              look.x * swimPower,
              look.y * swimPower,
              look.z * swimPower
          );
        }

        // Vertical Overrides
        Vec3d velocity = player.getVelocity();
        double finalY = velocity.y;

        if (velocity.y > 0.01) {
          finalY = 0.2 * (amplifier + 1);
        } else if (player.isSneaking()) {
          finalY = -0.2 * (amplifier + 1);
        }

        // Apply velocity with balanced friction
        player.setVelocity(velocity.x * 0.82, finalY * 0.82, velocity.z * 0.82);
        player.velocityDirty = true;

      } else {
        player.setNoGravity(false);
      }
    }
  }

  @Override
  public void onRemoved(LivingEntity entity, AttributeContainer attributes, int amplifier) {
    super.onRemoved(entity, attributes, amplifier);

    if (entity instanceof PlayerEntity player) {
      player.setNoGravity(false);
      player.setSwimming(false);

      if (!player.isOnGround()) {
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING, 400, 0));
      }

      player.velocityDirty = true;
    }
  }
}