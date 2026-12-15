package com.fae_feather.witchs_feast.loot;

import com.fae_feather.witchs_feast.effect.ModEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.condition.LootConditionType;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;

public class FortuitousLootCondition implements LootCondition {
  @Override
  public LootConditionType getType() {
    return null;
  }

  @Override
  public boolean test(LootContext context) {
    Entity entity = context.get(LootContextParameters.THIS_ENTITY);
    return entity instanceof LivingEntity living && living.hasStatusEffect(ModEffects.FORTUITOUS);
  }
}