package com.fae_feather.witchs_feast.item;

import com.fae_feather.witchs_feast.WitchsFeast;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

public enum ModArmorMaterials implements ArmorMaterial {
  WITCHS_RAIMENTS("witchs_raiments", 4,
      Map.of(ArmorItem.Type.HELMET, 1, ArmorItem.Type.CHESTPLATE, 2,
          ArmorItem.Type.LEGGINGS, 1, ArmorItem.Type.BOOTS, 1),
      15, SoundEvents.ITEM_ARMOR_EQUIP_LEATHER, 0.0f, 0.0f, () -> Ingredient.EMPTY);
  //TODO: Switch out Ingredient.EMPTY with actual ingredient once we have a crafting recipe for the armor

  private static final Map<ArmorItem.Type, Integer> BASE_DURABILITY = new EnumMap<>(Map.of(ArmorItem.Type.HELMET, 11,
      ArmorItem.Type.CHESTPLATE, 16, ArmorItem.Type.LEGGINGS, 15, ArmorItem.Type.BOOTS, 13));

  private final String name;
  private final int durabilityMultiplier;
  private final Map<ArmorItem.Type, Integer> protectionAmounts;
  private final int enchantability;
  private final SoundEvent equipSound;
  private final float toughness;
  private final float knockbackResistance;
  private final Supplier<Ingredient> repairIngredient;

  ModArmorMaterials(String name, int durabilityMultiplier, Map<ArmorItem.Type, Integer> protectionAmounts,
                    int enchantability, SoundEvent equipSound, float toughness, float knockbackResistance,
                    Supplier<Ingredient> repairIngredient) {
    this.name = name;
    this.durabilityMultiplier = durabilityMultiplier;
    this.protectionAmounts = protectionAmounts;
    this.enchantability = enchantability;
    this.equipSound = equipSound;
    this.toughness = toughness;
    this.knockbackResistance = knockbackResistance;
    this.repairIngredient = repairIngredient;
  }

  @Override
  public int getDurability(ArmorItem.Type type) {
    return BASE_DURABILITY.get(type) * this.durabilityMultiplier;
  }

  @Override
  public int getProtection(ArmorItem.Type type) {
    return this.protectionAmounts.get(type);
  }

  @Override
  public int getEnchantability() {
    return this.enchantability;
  }

  @Override
  public SoundEvent getEquipSound() {
    return this.equipSound;
  }

  @Override
  public Ingredient getRepairIngredient() {
    return this.repairIngredient.get();
  }

  @Override
  public String getName() {
    return WitchsFeast.MOD_ID + ":" + this.name;
  }

  @Override
  public float getToughness() {
    return this.toughness;
  }

  @Override
  public float getKnockbackResistance() {
    return this.knockbackResistance;
  }
}
