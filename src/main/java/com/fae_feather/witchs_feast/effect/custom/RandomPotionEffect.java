package com.fae_feather.witchs_feast.effect.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionUtil;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

import java.util.List;

public class RandomPotionEffect extends StatusEffect {
  public RandomPotionEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0x31103A);
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    return duration == 1;
  }

  @Override
  public void applyUpdateEffect(LivingEntity entity, int amplifier) {
    World world = entity.getWorld();
    if (!world.isClient) {
      List<Potion> options = Registries.POTION.stream()
          .filter(p -> !p.getEffects().isEmpty())
          .toList();

      Potion randomPotion = options.get(world.random.nextInt(options.size()));
      ItemStack potionStack = PotionUtil.setPotion(new ItemStack(Items.SPLASH_POTION), randomPotion);

      PotionEntity potionEntity = new PotionEntity(world, entity);
      potionEntity.setItem(potionStack);
      potionEntity.setVelocity(entity, entity.getPitch(), entity.getYaw(), 0.0F, 1.5F, 1.0F);
      world.spawnEntity(potionEntity);
      world.playSound(null, entity.getX(), entity.getY(), entity.getZ(),
          SoundEvents.ENTITY_SPLASH_POTION_THROW, SoundCategory.PLAYERS, 0.5F, 1.0F);
    }
  }
}
