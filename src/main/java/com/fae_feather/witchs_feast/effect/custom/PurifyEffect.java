package com.fae_feather.witchs_feast.effect.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;

import java.util.List;

public class PurifyEffect extends StatusEffect {
  public PurifyEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0xFFFFFF);
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    return duration > 0;
  }

  @Override
  public void applyUpdateEffect(LivingEntity entity, int amplifier) {
    List<StatusEffect> toRemove = entity.getStatusEffects().stream()
        .map(StatusEffectInstance::getEffectType)
        .filter(effect -> effect.getCategory() == StatusEffectCategory.HARMFUL)
        .toList();

    for (StatusEffect effect : toRemove) {
      entity.removeStatusEffect(effect);
    }
  }
}
