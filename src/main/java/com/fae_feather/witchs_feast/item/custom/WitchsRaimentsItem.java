package com.fae_feather.witchs_feast.item.custom;

import com.fae_feather.witchs_feast.item.ModArmorMaterials;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class WitchsRaimentsItem extends ArmorItem {
  private static final EquipmentSlot[] ARMOR_SLOTS =
      {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

  public WitchsRaimentsItem(Type type, Settings settings) {
    super(ModArmorMaterials.WITCHS_RAIMENTS, type, settings);
  }

  public static int countEquipped(LivingEntity entity) {
    int count = 0;
    for (EquipmentSlot slot : ARMOR_SLOTS) {
      if (entity.getEquippedStack(slot).getItem() instanceof WitchsRaimentsItem) count++;
    }
    return count;
  }

  public static boolean shouldDoubleDuration(LivingEntity entity, StatusEffectInstance effect) {
    int pieces = countEquipped(entity);
    if (pieces == 4) return effect.getEffectType().getCategory() == StatusEffectCategory.BENEFICIAL;
    return pieces >= 2;
  }

  @Override
  public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
    tooltip.add(Text.translatable("tooltip.witchs_feast.witchs_raiments.set_bonus").formatted(Formatting.GRAY));
    tooltip.add(Text.translatable("tooltip.witchs_feast.witchs_raiments.two_piece").formatted(Formatting.DARK_PURPLE));
    tooltip.add(Text.translatable("tooltip.witchs_feast.witchs_raiments.four_piece").formatted(Formatting.DARK_PURPLE));
    super.appendTooltip(stack, world, tooltip, context);
  }
}
