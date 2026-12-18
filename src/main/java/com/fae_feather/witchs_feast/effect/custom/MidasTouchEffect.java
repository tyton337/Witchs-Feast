package com.fae_feather.witchs_feast.effect.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

import java.util.Map;

public class MidasTouchEffect extends StatusEffect {
  private static final int INTERVAL_TICKS = 18;
  private static final int ITEMS_PER_PULSE = 2;

  private static final Map<Item, Item> GOLD_VERSIONS = Map.of(
      Items.IRON_ORE, Items.GOLD_ORE,
      Items.DEEPSLATE_IRON_ORE, Items.DEEPSLATE_GOLD_ORE,
      Items.RAW_IRON, Items.RAW_GOLD,
      Items.RAW_IRON_BLOCK, Items.RAW_GOLD_BLOCK);

  public MidasTouchEffect() {
    super(StatusEffectCategory.BENEFICIAL, 0x000000);
  }

  @Override
  public boolean canApplyUpdateEffect(int duration, int amplifier) {
    return duration % INTERVAL_TICKS == 0;
  }

  @Override
  public void applyUpdateEffect(LivingEntity entity, int amplifier) {
    if (!(entity instanceof PlayerEntity player) || player.getWorld().isClient) return;

    PlayerInventory inventory = player.getInventory();
    int remaining = ITEMS_PER_PULSE * (amplifier + 1);
    boolean changed = false;

    for (int i = 0; i < inventory.size() && remaining > 0; i++) {
      ItemStack stack = inventory.getStack(i);
      Item gold = GOLD_VERSIONS.get(stack.getItem());
      if (gold == null) continue;

      int taken = Math.min(remaining, stack.getCount());
      ItemStack converted = new ItemStack(gold, taken);
      if (stack.hasNbt()) converted.setNbt(stack.getNbt().copy());

      stack.decrement(taken);
      if (stack.isEmpty()) inventory.setStack(i, ItemStack.EMPTY);
      inventory.offerOrDrop(converted);

      remaining -= taken;
      changed = true;
    }

    if (changed) {
      inventory.markDirty();
      player.getWorld().playSound(null, player.getX(), player.getY(), player.getZ(),
          SoundEvents.BLOCK_AMETHYST_BLOCK_RESONATE, SoundCategory.PLAYERS, 0.5f, 1.5f);
    }
  }
}
