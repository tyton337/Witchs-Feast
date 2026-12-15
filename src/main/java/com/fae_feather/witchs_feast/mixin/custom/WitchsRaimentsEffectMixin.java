package com.fae_feather.witchs_feast.mixin.custom;

import com.fae_feather.witchs_feast.item.custom.WitchsRaimentsItem;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;


@Mixin(LivingEntity.class)
public abstract class WitchsRaimentsEffectMixin {

  @ModifyVariable(
      method = "addStatusEffect(Lnet/minecraft/entity/effect/StatusEffectInstance;Lnet/minecraft/entity/Entity;)Z",
      at = @At("HEAD"), argsOnly = true)
  private StatusEffectInstance witchsFeast$doubleDuration(StatusEffectInstance effect) {
    LivingEntity self = (LivingEntity) (Object) this;
    if (self.getWorld().isClient || effect.isInfinite() || effect.getDuration() <= 1) return effect;
    if (!WitchsRaimentsItem.shouldDoubleDuration(self, effect)) return effect;

    int doubled = effect.getDuration() > Integer.MAX_VALUE / 2 ? Integer.MAX_VALUE : effect.getDuration() * 2;
    return new StatusEffectInstance(effect.getEffectType(), doubled, effect.getAmplifier(),
        effect.isAmbient(), effect.shouldShowParticles(), effect.shouldShowIcon());
  }
}
