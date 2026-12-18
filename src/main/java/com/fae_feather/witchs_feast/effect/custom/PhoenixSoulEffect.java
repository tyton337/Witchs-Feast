package com.fae_feather.witchs_feast.effect.custom;

import com.fae_feather.witchs_feast.effect.EffectRemoval;
import net.minecraft.block.CampfireBlock;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class PhoenixSoulEffect extends StatusEffect {
  private static final int FIRE_RESISTANCE_TICKS = 400;
  private static final int REFRESH_BELOW_TICKS = 100;

  public PhoenixSoulEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0x000000);
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    return true;
  }

  @Override
  public void applyUpdateEffect(LivingEntity entity, int amplifier) {
    if (entity.getWorld().isClient) {
      return;
    }
    if (entity.isInLava() || entity.isOnFire() || isTouchingLitCampfire(entity)) {
      entity.heal(0.1f);
      StatusEffectInstance current = entity.getStatusEffect(StatusEffects.FIRE_RESISTANCE);
      if (current == null || (!current.isInfinite() && current.getDuration() < REFRESH_BELOW_TICKS)) {
        entity.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, FIRE_RESISTANCE_TICKS, 0,
            true, false, true));
      }
    }
  }

  private static boolean isTouchingLitCampfire(LivingEntity entity) {
    return entity.getWorld().getStatesInBoxIfLoaded(entity.getBoundingBox())
        .anyMatch(CampfireBlock::isLitCampfire);
  }

  @Override
  public void onRemoved(LivingEntity entity, AttributeContainer attributes, int amplifier) {
    super.onRemoved(entity, attributes, amplifier);
    if (EffectRemoval.isReapplying()) {
      return;
    }

    EffectRemoval.afterRemoval(entity, () -> {
      StatusEffectInstance fireResistance = entity.getStatusEffect(StatusEffects.FIRE_RESISTANCE);
      if (fireResistance != null && fireResistance.isAmbient()) {
        entity.removeStatusEffect(StatusEffects.FIRE_RESISTANCE);
      }
    });
  }
}
