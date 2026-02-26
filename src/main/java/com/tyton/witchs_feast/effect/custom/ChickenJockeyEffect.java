package com.tyton.witchs_feast.effect.custom;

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
    // We only care if a Player with this effect is riding a Chicken
    if (entity instanceof PlayerEntity player && player.getVehicle() instanceof ChickenEntity chicken) {

      // 1. STEERING (Sync chicken's head/body to player's camera)
      chicken.setYaw(player.getYaw());
      chicken.prevYaw = player.prevYaw;
      chicken.setHeadYaw(player.getHeadYaw());

      // 2. MOVEMENT (Forward logic)
      if (player.forwardSpeed > 0) {
        float speedMultiplier = 0.18f + (amplifier * 0.05f);
        Vec3d moveDir = Vec3d.fromPolar(0, player.getYaw()).multiply(speedMultiplier);

        // Set horizontal velocity while preserving vertical (falling/jumping)
        chicken.setVelocity(moveDir.x, chicken.getVelocity().y, moveDir.z);
        chicken.velocityDirty = true;
      }

      // NOTE: JUMPING is now handled by the ChickenEntityMixin!
      // It will check for this effect and trigger the jump automatically.
    }
  }

  @Override
  public void onRemoved(LivingEntity entity, AttributeContainer attributes, int amplifier) {
    super.onRemoved(entity, attributes, amplifier);

    // Eject the player if the effect expires
    if (entity instanceof PlayerEntity player && player.getVehicle() instanceof ChickenEntity) {
      player.stopRiding();
    }
  }
}