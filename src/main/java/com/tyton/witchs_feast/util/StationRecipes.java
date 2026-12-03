package com.tyton.witchs_feast.util;

import com.tyton.witchs_feast.WitchsFeast;
import net.minecraft.item.Item;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * One-ingredient station recipes (cutting board and mortar), read from CookingRecipeUtil so the
 * blocks, datagen, the book and recipe viewers all use the same data instead of separate copies.
 */
public final class StationRecipes {
  private StationRecipes() {
  }

  public static final List<String> CHOPPING_IDS = List.of("chopped_apples", "chopped_beef", "chopped_beetroot",
      "chopped_bread", "chopped_carrots", "chopped_celery", "chopped_chicken", "chopped_cod", "chopped_garlic",
      "chopped_lettuce", "chopped_mutton", "chopped_onions", "chopped_parsnips", "chopped_porkchop",
      "chopped_potatoes", "chopped_rabbit", "chopped_salmon", "chopped_tomatoes", "hot_pepper_sliced",
      "strawberries_sliced");

  public static final List<String> GRINDING_IDS = List.of("flour", "tomato_paste");

  private static volatile Map<Item, Item> chopping;
  private static volatile Map<Item, Item> grinding;

  /**
   * The chopped version of this item, or null if the cutting board can't chop it.
   */
  public static Item choppingResult(Item input) {
    return chopping().get(input);
  }

  /**
   * The ground version of this item, or null if the mortar can't grind it.
   */
  public static Item grindingResult(Item input) {
    return grinding().get(input);
  }

  public static boolean isChoppable(Item input) {
    return chopping().containsKey(input);
  }

  public static boolean isGrindable(Item input) {
    return grinding().containsKey(input);
  }

  private static Map<Item, Item> chopping() {
    Map<Item, Item> map = chopping;
    if (map == null) {        // built lazily, once registries are ready
      map = build(CHOPPING_IDS);
      chopping = map;
    }
    return map;
  }

  private static Map<Item, Item> grinding() {
    Map<Item, Item> map = grinding;
    if (map == null) {
      map = build(GRINDING_IDS);
      grinding = map;
    }
    return map;
  }

  private static Map<Item, Item> build(List<String> ids) {
    Map<Item, Item> map = new HashMap<>();
    for (String id : ids) {
      List<Item> ingredients = CookingRecipeUtil.getRecipeIngredients(id);
      Item result = CookingRecipeUtil.getRecipe(id);
      if (result != null && ingredients != null && ingredients.size() == 1) {
        map.put(ingredients.get(0), result);
      } else {
        WitchsFeast.LOGGER.warn("Station recipe '{}' needs exactly one ingredient and a result; skipped", id);
      }
    }
    return Map.copyOf(map);
  }
}