package com.tyton.witchs_feast.effect.custom;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;

public class FortuitousEffect extends StatusEffect {
  public FortuitousEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0x000000);
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    return false; // No tick-based logic needed
  }
}
