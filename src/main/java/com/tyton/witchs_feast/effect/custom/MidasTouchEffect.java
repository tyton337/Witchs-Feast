package com.tyton.witchs_feast.effect.custom;

import net.minecraft.block.Blocks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

public class MidasTouchEffect extends StatusEffect {
  public MidasTouchEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0x000000);
  }

  @Override
  public void applyUpdateEffect(LivingEntity entity, int amplifier) {
    if (entity instanceof PlayerEntity player && !player.getWorld().isClient) {
      // Check inventory every 40 ticks (2 seconds) if amplifier is 0
      if (player.age % 40 == 0) {
        boolean changed = false;
        for (int i = 0; i < player.getInventory().size(); i++) {
          ItemStack stack = player.getInventory().getStack(i);
          // Check if stack is iron ingot
          if (stack.getItem() == Blocks.IRON_ORE.asItem()) {
            int count = stack.getCount();
            // Replace with Gold Ingot
            player.getInventory().setStack(i, new ItemStack(Blocks.GOLD_ORE.asItem(), count));
            changed = true;
          }
        }
        // Play sound if transmutation happened
        if (changed) {
          player.getWorld().playSound(null, player.getX(), player.getY(), player.getZ(),
              SoundEvents.BLOCK_AMETHYST_BLOCK_RESONATE, SoundCategory.PLAYERS, 0.5f, 1.5f);
        }
      }
    }
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    // Defines how often to run the logic
    return true;
  }
}
