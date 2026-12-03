package com.tyton.witchs_feast.util;

import com.tyton.witchs_feast.WitchsFeast;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public final class RangeIngredients {
  private RangeIngredients() {
  }

  private static final List<String> RANGE_MEALS = List.of("apple_cider_pork_roast", "hot_dragon_pie",
      "savory_hand_pie", "rabbit_pot_pie", "roasted_stuffed_chicken", "sweet_berry_cream_pie");

  private static volatile Set<Item> extraInputs;
  private static volatile boolean acceptEverything;

  public static boolean accepts(ItemStack stack) {
    if (stack.isEmpty()) return false;
    Item item = stack.getItem();
    if (item.isFood()) return true;
    Set<Item> set = extraInputs();
    return acceptEverything || set.contains(item);
  }

  public static int fuelTime(ItemStack stack) {
    if (stack.isEmpty()) return 0;
    Integer time = FuelRegistry.INSTANCE.get(stack.getItem());
    return time == null ? 0 : time;
  }

  private static Set<Item> extraInputs() {
    Set<Item> set = extraInputs;
    if (set == null) {
      set = build();
      extraInputs = set;
    }
    return set;
  }

  private static Set<Item> build() {
    Set<Item> set = new HashSet<>();
    try {
      set.add(Items.BOWL);
      set.add(Items.GLISTERING_MELON_SLICE);
      for (String id : RANGE_MEALS) {
        set.addAll(CookingRecipeUtil.getRecipeIngredients(id));
      }
      for (String herb : HerbUtil.HERBS) {
        Item item = HerbUtil.getHerb(slug(herb));
        if (item != null) set.add(item);
      }
      WitchsFeast.LOGGER.info("Cooking Range accepts {} non-food items besides any food", set.size());
    } catch (RuntimeException e) {
      acceptEverything = true;
      WitchsFeast.LOGGER.error("Could not read the range's ingredient lists; accepting all items instead", e);
    }
    return Collections.unmodifiableSet(set);
  }

  private static String slug(String name) {
    return name.toLowerCase().replace("'", "").replace("’", "").replace(" ", "_");
  }
}