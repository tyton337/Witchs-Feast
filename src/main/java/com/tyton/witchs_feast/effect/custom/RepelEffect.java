package com.tyton.witchs_feast.effect.custom;

import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class RepelEffect extends StatusEffect {
  public RepelEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0x000000);
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    return true;
  }

  @Override
  public void applyUpdateEffect(LivingEntity entity, int amplifier) {
    if (entity instanceof PlayerEntity player) {
      // REDUCED RADIUS: Now only affects undead within 5 blocks
      Box area = player.getBoundingBox().expand(5.0);

      player.getWorld().getEntitiesByClass(MobEntity.class, area, MobEntity::isUndead)
          .forEach(undead -> {
            // 1. Break AI Target Lock
            if (undead.getTarget() == player || undead.getAttacker() == player) {
              undead.setTarget(null);
              undead.setAttacker(null);
              if (undead.getNavigation() != null) {
                undead.getNavigation().stop();
              }
            }

            // 2. Calculate Flee Direction
            Vec3d pushDir = undead.getPos().subtract(player.getPos()).normalize();

            // 3. JUMP DETECTION
            if (undead.isOnGround() && undead.horizontalCollision) {
              BlockPos frontBlockUpper = BlockPos.ofFloored(undead.getPos().add(pushDir.multiply(0.7))).up();
              if (undead.getWorld().getBlockState(frontBlockUpper).isAir()) {
                Vec3d currentVel = undead.getVelocity();
                undead.setVelocity(currentVel.x, 0.42, currentVel.z);
              }
            }

            // 4. Controlled Movement (Speed Capped)
            Vec3d currentVel = undead.getVelocity();
            double horizontalSpeed = Math.sqrt(currentVel.x * currentVel.x + currentVel.z * currentVel.z);

            if (horizontalSpeed < 0.22) {
              double strength = 0.07;
              undead.addVelocity(pushDir.x * strength, 0.0, pushDir.z * strength);
              undead.velocityDirty = true;
            }

            // 5. Face Direction of Flight
            Vec3d lookTarget = undead.getPos().add(pushDir.multiply(2.0));
            undead.lookAt(EntityAnchorArgumentType.EntityAnchor.EYES, lookTarget);
            undead.setYaw(undead.headYaw);
          });
    }
  }
}