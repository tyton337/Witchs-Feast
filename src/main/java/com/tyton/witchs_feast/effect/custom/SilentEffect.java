package com.tyton.witchs_feast.effect.custom;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;

public class SilentEffect extends StatusEffect {
  public SilentEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0x1A1A1A); // Dark charcoal color
  }
}