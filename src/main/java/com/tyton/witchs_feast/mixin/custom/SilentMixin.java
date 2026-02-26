package com.tyton.witchs_feast.mixin.custom;

import com.tyton.witchs_feast.effect.ModEffects;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class SilentMixin {

  @Inject(method = "occludeVibration", at = @At("HEAD"), cancellable = true)
  private void applyVibrationOcclusion(CallbackInfoReturnable<Boolean> cir) {
    if ((Object) this instanceof LivingEntity living && living.hasStatusEffect(ModEffects.SILENT)) {
      cir.setReturnValue(true);
    }
  }

  @Inject(method = "bypassesSteppingEffects", at = @At("HEAD"), cancellable = true)
  private void applySteppingSilence(CallbackInfoReturnable<Boolean> cir) {
    if ((Object) this instanceof LivingEntity living && living.hasStatusEffect(ModEffects.SILENT)) {
      cir.setReturnValue(true);
    }
  }

  @Inject(method = "isSilent", at = @At("HEAD"), cancellable = true)
  private void forceSilence(CallbackInfoReturnable<Boolean> cir) {
    if ((Object) this instanceof LivingEntity living && living.hasStatusEffect(ModEffects.SILENT)) {
      cir.setReturnValue(true);
    }
  }

  /**
   * NEW: Cancels the actual audible footstep sound packets.
   * In 1.20.1, playStepSound is defined in Entity and overridden in LivingEntity.
   */
  @Inject(method = "playStepSound", at = @At("HEAD"), cancellable = true)
  private void cancelStepSound(BlockPos pos, BlockState state, CallbackInfo ci) {
    if ((Object) this instanceof LivingEntity living && living.hasStatusEffect(ModEffects.SILENT)) {
      ci.cancel();
    }
  }
}