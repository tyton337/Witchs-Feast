package com.fae_feather.witchs_feast.mixin.custom;

import com.fae_feather.witchs_feast.effect.ModEffects;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ExperienceOrbEntity.class)
public class ExperienceOrbEntityMixin {

  @ModifyVariable(
      method = "onPlayerCollision",
      at = @At(value = "STORE"),
      ordinal = 0
  )
  private int multiplyExperience(int originalAmount, PlayerEntity player) {
    if (player.hasStatusEffect(ModEffects.XP_BOOST)) {
      return originalAmount * 2;
    }
    return originalAmount;
  }
}
