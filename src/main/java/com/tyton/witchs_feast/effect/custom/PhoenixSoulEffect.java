package com.tyton.witchs_feast.effect.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class PhoenixSoulEffect extends StatusEffect {
  public PhoenixSoulEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0x000000);
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    // Return true to check the player's status every single tick
    return true;
  }

  @Override
  public void applyUpdateEffect(LivingEntity entity, int amplifier) {
    // Check if the entity is in lava or currently on fire
    if (entity.isInLava() || entity.isOnFire()) {
      // Heals 1/2 heart (1.0f) every tick.
      // Adjust this value or use (amplifier + 1) for scaling.
      entity.heal(0.1f);
      entity.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 400, 0));
    }
  }

  @Override
  public void onRemoved(LivingEntity entity, AttributeContainer attributes, int amplifier) {
    super.onRemoved(entity, attributes, amplifier);

    entity.removeStatusEffect(StatusEffects.FIRE_RESISTANCE);
  }
}
