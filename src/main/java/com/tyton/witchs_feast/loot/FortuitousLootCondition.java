package com.tyton.witchs_feast.loot;

import com.tyton.witchs_feast.effect.ModEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.condition.LootConditionType;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;

public class FortuitousLootCondition implements LootCondition {
  @Override
  public LootConditionType getType() {
    return null; // For 1.20.1 simplified logic
  }

  @Override
  public boolean test(LootContext context) {
    Entity entity = context.get(LootContextParameters.THIS_ENTITY);
    return entity instanceof LivingEntity living && living.hasStatusEffect(ModEffects.FORTUITOUS);
  }
}