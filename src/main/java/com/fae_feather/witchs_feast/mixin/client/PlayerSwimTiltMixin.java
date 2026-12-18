package com.fae_feather.witchs_feast.mixin.client;

import com.fae_feather.witchs_feast.effect.ModEffects;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerSwimTiltMixin {
  @ModifyExpressionValue(method = "setupTransforms(Lnet/minecraft/client/network/AbstractClientPlayerEntity;" +
      "Lnet/minecraft/client/util/math/MatrixStack;FFF)V",
      at = @At(value = "INVOKE",
          target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;isTouchingWater()Z"))
  private boolean witchsFeast$tiltWhenSwimmingInAir(boolean touchingWater, AbstractClientPlayerEntity player) {
    if (touchingWater) return true;
    return player.hasStatusEffect(ModEffects.SWIMMING_IN_AIR)
        || (player.isInSwimmingPose() && !player.isOnGround());
  }
}
