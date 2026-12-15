package com.fae_feather.witchs_feast.item.custom;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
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
  public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
    tooltip.add(Text.translatable("tooltip.witchs_feast.prepared_with")
        .formatted(Formatting.GRAY).append(Text.literal(" " + herb).formatted(Formatting.GOLD)));
    super.appendTooltip(stack, world, tooltip, context);
  }

  public String getHerb() {
    return herb;
  }
}
