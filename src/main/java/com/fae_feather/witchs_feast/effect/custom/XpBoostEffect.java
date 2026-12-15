package com.fae_feather.witchs_feast.effect.custom;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;

public class XpBoostEffect extends StatusEffect {
  public XpBoostEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0x55FF55);
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    return false;
  }
}
