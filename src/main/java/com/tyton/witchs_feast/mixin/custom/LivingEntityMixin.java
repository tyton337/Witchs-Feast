package com.tyton.witchs_feast.mixin.custom;

import com.tyton.witchs_feast.effect.ModEffects;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

  @Shadow public abstract void jump();

  @Inject(method = "tick", at = @At("TAIL"))
  private void jockeyJumpCheck(CallbackInfo ci) {
    LivingEntity vehicle = (LivingEntity) (Object) this;

    // Check if the passenger is a player with the Jockey effect
    if (vehicle.getFirstPassenger() instanceof PlayerEntity player) {
      if (player.hasStatusEffect(ModEffects.CHICKEN_JOCKEY)) {

        // Use the Accessor to check the player's 'jumping' field
        if (((LivingEntityAccessor) player).isJumping() && vehicle.isOnGround()) {
          this.jump();
        }
      }
    }
  }
}