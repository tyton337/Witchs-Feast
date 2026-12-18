package com.fae_feather.witchs_feast.mixin.custom;

import com.fae_feather.witchs_feast.effect.EffectRemoval;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(LivingEntity.class)
public abstract class EffectReapplyMixin {
  @WrapMethod(method = "onStatusEffectUpgraded")
  private void witchsFeast$markReapply(StatusEffectInstance effect, boolean reapplyEffect, @Nullable Entity source,
                                       Operation<Void> original) {
    EffectRemoval.whileReapplying(() -> original.call(effect, reapplyEffect, source));
  }
}
