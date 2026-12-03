package com.tyton.witchs_feast.item.custom;

import net.minecraft.block.BlockState;
import net.minecraft.block.Fertilizable;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.*;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionUtil;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class HerbMealItem extends Item {
  private final String herb;
  public final String meal;

  public HerbMealItem(Settings settings, String herb, String meal) {
    super(settings);
    this.herb = herb;
    this.meal = meal;
  }

  @Override
  public boolean hasGlint(ItemStack stack) {
    return true;
  }

  @Override
  public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
    if (!world.isClient) {
      if ("growth".equals(herb)) {
        applyInstantGrowth(world, user);
      }
      if ("alchemist".equals(herb)) {
        throwRandomPotion(world, user);
      }
    }
    return super.finishUsing(stack, world, user);
  }

  private void throwRandomPotion(World world, LivingEntity user) {
    List<Potion> options = Registries.POTION.stream().toList();
    Potion randomPotion = options.get(world.random.nextInt(options.size()));
    ItemStack potionStack = PotionUtil.setPotion(new ItemStack(Items.SPLASH_POTION), randomPotion);
    PotionEntity potionEntity = new PotionEntity(world, user);
    potionEntity.setItem(potionStack);
    potionEntity.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, 1.5F, 1.0F);
    world.spawnEntity(potionEntity);
    world.playSound(null, user.getX(), user.getY(), user.getZ(),
        SoundEvents.ENTITY_SPLASH_POTION_THROW, SoundCategory.PLAYERS, 0.5F,
        0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));
  }

  private void applyInstantGrowth(World world, LivingEntity user) {
    BlockPos center = user.getBlockPos();
    for (BlockPos pos : BlockPos.iterate(center.add(-1, -1, -1), center.add(1, 0, 1))) {
      BlockState state = world.getBlockState(pos);
      if (state.getBlock() instanceof Fertilizable fertilizable) {
        if (fertilizable.isFertilizable(world, pos, state, false)) {
          if (world instanceof ServerWorld serverWorld) {
            fertilizable.grow(serverWorld, world.random, pos, state);
            world.syncWorldEvent(2005, pos, 0);
          }
        }
      }
    }
  }

  @Override
  public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
    tooltip.add(Text.translatable("tooltip.witchs_feast.prepared_with")
        .formatted(Formatting.GRAY).append(Text.literal(" " + herb).formatted(Formatting.GOLD)));
    super.appendTooltip(stack, world, tooltip, context);
  }

  public String getHerb() {
    return herb;
  }
}
