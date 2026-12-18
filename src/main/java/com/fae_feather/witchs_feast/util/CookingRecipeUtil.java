package com.fae_feather.witchs_feast.util;

import com.fae_feather.witchs_feast.block.custom.CookingPotBlock;
import com.fae_feather.witchs_feast.block.custom.CookingRangeBlock;
import com.fae_feather.witchs_feast.block.custom.MixingBowlBlock;
import com.fae_feather.witchs_feast.item.ModItems;
import com.fae_feather.witchs_feast.item.custom.HerbMealItem;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.collection.DefaultedList;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class CookingRecipeUtil {

  public static ItemStack getCustomRecipeResult(Block block, DefaultedList<ItemStack> inv) {
    String herb = null;
    for (int i = 0; i < 9; i++) {
      String name = HerbUtil.groundHerbName(inv.get(i).getItem());
      if (name == null) continue;
      if (herb != null) return ItemStack.EMPTY;
      herb = name;
    }

    ItemStack base = getBaseRecipeResult(block, inv);
    if (herb == null || base.isEmpty()) return base;
    HerbMealItem variant = ModItems.getHerbVariant(base.getItem(), herb);
    return variant == null ? ItemStack.EMPTY : new ItemStack(variant);
  }

  private static ItemStack getBaseRecipeResult(Block block, DefaultedList<ItemStack> inv) {
    if (block instanceof CookingRangeBlock) {
      if (hasAppleCiderPorkRoast(inv)) return new ItemStack(ModItems.APPLE_CIDER_PORK_ROAST);
      if (hasHotDragonPie(inv)) return new ItemStack(ModItems.HOT_DRAGON_PIE);
      if (hasRabbitPotPie(inv)) return new ItemStack(ModItems.RABBIT_POT_PIE);
      if (hasRoastedStuffedChicken(inv)) return new ItemStack(ModItems.ROASTED_STUFFED_CHICKEN);
      if (hasSavoryHandPie(inv)) return new ItemStack(ModItems.SAVORY_HAND_PIE);
      if (hasSweetBerryCreamPie(inv)) return new ItemStack(ModItems.SWEET_BERRY_CREAM_PIE);
    } else if (block instanceof MixingBowlBlock) {
      if (hasDough(inv)) return new ItemStack(ModItems.DOUGH);
      if (hasFairySalad(inv)) return new ItemStack(ModItems.FAIRY_SALAD);
      if (hasMashedPotatoes(inv)) return new ItemStack(ModItems.MASHED_POTATOES);
      if (hasWhippedCream(inv)) return new ItemStack(ModItems.WHIPPED_CREAM);
    } else if (block instanceof CookingPotBlock) {
      if (hasAppleCider(inv)) return new ItemStack(ModItems.APPLE_CIDER);
      if (hasHeartyLambStew(inv)) return new ItemStack(ModItems.HEARTY_LAMB_STEW);
      if (hasRoyalBounty(inv)) return new ItemStack(ModItems.ROYAL_BOUNTY);
      if (hasSeafoodSalad(inv)) return new ItemStack(ModItems.SEAFOOD_SALAD);
    }
    return ItemStack.EMPTY;
  }

  public static List<Item> getAppleCider() {
    return List.of(Items.APPLE, Items.APPLE, Items.APPLE, Items.APPLE);
  }

  private static boolean hasAppleCider(DefaultedList<ItemStack> inv) {
    return count(inv, Items.APPLE) == 4;
  }

  public static List<Item> getAppleCiderPorkRoast() {
    return List.of(ModItems.APPLE_CIDER, ModItems.CHOPPED_APPLES, ModItems.CHOPPED_BEETROOT, ModItems.CHOPPED_GARLIC,
        ModItems.CHOPPED_GARLIC, ModItems.CHOPPED_ONIONS, Items.COOKED_PORKCHOP, ModItems.MASHED_POTATOES);
  }

  private static boolean hasAppleCiderPorkRoast(DefaultedList<ItemStack> inv) {
    return count(inv, ModItems.APPLE_CIDER) == 1 && count(inv, ModItems.CHOPPED_APPLES) == 1 &&
        count(inv, ModItems.CHOPPED_BEETROOT) == 1 && count(inv, ModItems.CHOPPED_GARLIC) == 2 &&
        count(inv, ModItems.CHOPPED_ONIONS) == 1 && count(inv, Items.COOKED_PORKCHOP) == 1 &&
        count(inv, ModItems.MASHED_POTATOES) == 1;
  }

  public static List<Item> getDough() {
    return List.of(ModItems.FLOUR, ModItems.FLOUR, ModItems.FLOUR);
  }

  private static boolean hasDough(DefaultedList<ItemStack> inv) {
    return count(inv, ModItems.FLOUR) == 3;
  }

  public static List<Item> getFairySalad() {
    return List.of(Items.BOWL, Items.CORNFLOWER, Items.DANDELION, Items.HONEY_BOTTLE, ModItems.CHOPPED_LETTUCE,
        ModItems.PUMPKIN_SEEDS_ROASTED, ModItems.SUNFLOWER_KERNELS_ROASTED);
  }

  private static boolean hasFairySalad(DefaultedList<ItemStack> inv) {
    return count(inv, Items.BOWL) == 1 && count(inv, Items.CORNFLOWER) == 1 &&
        count(inv, Items.DANDELION) == 1 && count(inv, Items.HONEY_BOTTLE) == 1 &&
        count(inv, ModItems.CHOPPED_LETTUCE) == 1 && count(inv, ModItems.PUMPKIN_SEEDS_ROASTED) == 1 &&
        count(inv, ModItems.SUNFLOWER_KERNELS_ROASTED) == 1;
  }

  public static List<Item> getFlour() {
    return List.of(Items.WHEAT);
  }

  public static List<Item> getHeartyLambStew() {
    return List.of(Items.BOWL, ModItems.CHOPPED_CARROTS, ModItems.CHOPPED_GARLIC, ModItems.CHOPPED_MUTTON,
        ModItems.CHOPPED_ONIONS, ModItems.CHOPPED_PARSNIPS, ModItems.CHOPPED_POTATOES);
  }

  private static boolean hasHeartyLambStew(DefaultedList<ItemStack> inv) {
    return count(inv, Items.BOWL) == 1 && count(inv, ModItems.CHOPPED_CARROTS) == 1 &&
        count(inv, ModItems.CHOPPED_GARLIC) == 1 && count(inv, ModItems.CHOPPED_MUTTON) == 1 &&
        count(inv, ModItems.CHOPPED_ONIONS) == 1 && count(inv, ModItems.CHOPPED_PARSNIPS) == 1 &&
        count(inv, ModItems.CHOPPED_POTATOES) == 1;
  }

  public static List<Item> getHotDragonPie() {
    return List.of(ModItems.CHOPPED_BEEF, ModItems.CHOPPED_GARLIC, ModItems.CHOPPED_ONIONS, ModItems.DOUGH,
        ModItems.DOUGH, ModItems.DOUGH, ModItems.HOT_PEPPER_SLICED, ModItems.TOMATO_PASTE);
  }

  private static boolean hasHotDragonPie(DefaultedList<ItemStack> inv) {
    return count(inv, ModItems.CHOPPED_BEEF) == 1 && count(inv, ModItems.CHOPPED_GARLIC) == 1 &&
        count(inv, ModItems.CHOPPED_ONIONS) == 1 && count(inv, ModItems.DOUGH) == 3 &&
        count(inv, ModItems.HOT_PEPPER_SLICED) == 1 &&
        count(inv, ModItems.TOMATO_PASTE) == 1;
  }

  public static List<Item> getMashedPotatoes() {
    return List.of(ModItems.CHOPPED_POTATOES, ModItems.CHOPPED_POTATOES,
        ModItems.CHOPPED_POTATOES, ModItems.CHOPPED_POTATOES);
  }

  private static boolean hasMashedPotatoes(DefaultedList<ItemStack> inv) {
    return count(inv, ModItems.CHOPPED_POTATOES) == 4;
  }

  public static List<Item> getRabbitPotPie() {
    return List.of(Items.COOKED_RABBIT, ModItems.DOUGH, ModItems.DOUGH, ModItems.DOUGH, ModItems.CHOPPED_CARROTS,
        ModItems.CHOPPED_CELERY, ModItems.CHOPPED_GARLIC, ModItems.CHOPPED_ONIONS);
  }

  private static boolean hasRabbitPotPie(DefaultedList<ItemStack> inv) {
    return count(inv, Items.COOKED_RABBIT) == 1 && count(inv, ModItems.DOUGH) == 3 &&
        count(inv, ModItems.CHOPPED_CARROTS) == 1 && count(inv, ModItems.CHOPPED_CELERY) == 1 &&
        count(inv, ModItems.CHOPPED_GARLIC) == 1 && count(inv, ModItems.CHOPPED_ONIONS) == 1;
  }

  public static List<Item> getRoastedStuffedChicken() {
    return List.of(Items.COOKED_CHICKEN, Items.SWEET_BERRIES, ModItems.CHOPPED_BREAD, ModItems.CHOPPED_CARROTS,
        ModItems.CHOPPED_CELERY, ModItems.CHOPPED_GARLIC, ModItems.CHOPPED_GARLIC, ModItems.CHOPPED_ONIONS);
  }

  private static boolean hasRoastedStuffedChicken(DefaultedList<ItemStack> inv) {
    return count(inv, Items.COOKED_CHICKEN) == 1 &&
        count(inv, Items.SWEET_BERRIES) == 1 &&
        count(inv, ModItems.CHOPPED_BREAD) == 1 && count(inv, ModItems.CHOPPED_CARROTS) == 1 &&
        count(inv, ModItems.CHOPPED_CELERY) == 1 && count(inv, ModItems.CHOPPED_GARLIC) == 2 &&
        count(inv, ModItems.CHOPPED_ONIONS) == 1;
  }

  public static List<Item> getRoyalBounty() {
    return List.of(Items.BOWL, Items.COOKED_BEEF, Items.GOLDEN_APPLE, Items.GOLDEN_CARROT,
        Items.GLISTERING_MELON_SLICE);
  }

  private static boolean hasRoyalBounty(DefaultedList<ItemStack> inv) {
    return count(inv, Items.BOWL) == 1 && count(inv, Items.COOKED_BEEF) == 1 &&
        count(inv, Items.GOLDEN_APPLE) == 1 && count(inv, Items.GOLDEN_CARROT) == 1 &&
        count(inv, Items.GLISTERING_MELON_SLICE) == 1;
  }

  public static List<Item> getSavoryHandPie() {
    return List.of(ModItems.DOUGH, ModItems.DOUGH, ModItems.DOUGH, ModItems.CHOPPED_CARROTS,
        ModItems.CHOPPED_GARLIC, ModItems.CHOPPED_ONIONS, ModItems.CHOPPED_POTATOES);
  }

  private static boolean hasSavoryHandPie(DefaultedList<ItemStack> inv) {
    return count(inv, ModItems.DOUGH) == 3 && count(inv, CookingRecipeUtil::isChoppedMeat) == 1 &&
        count(inv, ModItems.CHOPPED_CARROTS) == 1 && count(inv, ModItems.CHOPPED_GARLIC) == 1 &&
        count(inv, ModItems.CHOPPED_ONIONS) == 1 && count(inv, ModItems.CHOPPED_POTATOES) == 1;
  }

  public static List<Item> getSeafoodSalad() {
    return List.of(Items.BOWL, Items.INK_SAC, ModItems.CHOPPED_SALMON, ModItems.CHOPPED_COD,
        ModItems.SQUID_TENTACLE, ModItems.CHOPPED_TOMATOES, ModItems.CHOPPED_GARLIC, ModItems.CHOPPED_ONIONS);
  }

  private static boolean hasSeafoodSalad(DefaultedList<ItemStack> inv) {
    return count(inv, Items.BOWL) == 1 &&
        count(inv, Items.INK_SAC) == 1 &&
        count(inv, ModItems.CHOPPED_SALMON) == 1 &&
        count(inv, ModItems.CHOPPED_COD) == 1 &&
        count(inv, ModItems.SQUID_TENTACLE) == 1 &&
        count(inv, ModItems.CHOPPED_TOMATOES) == 1 &&
        count(inv, ModItems.CHOPPED_GARLIC) == 1 &&
        count(inv, ModItems.CHOPPED_ONIONS) == 1;
  }

  public static List<Item> getSweetBerryCreamPie() {
    return List.of(ModItems.DOUGH, ModItems.DOUGH, ModItems.DOUGH, ModItems.WHIPPED_CREAM,
        ModItems.WHIPPED_CREAM, Items.SUGAR, Items.SWEET_BERRIES, ModItems.STRAWBERRIES_SLICED);
  }

  private static boolean hasSweetBerryCreamPie(DefaultedList<ItemStack> inv) {
    return count(inv, ModItems.DOUGH) == 3 &&
        count(inv, ModItems.WHIPPED_CREAM) == 2 &&
        count(inv, Items.SUGAR) == 1 &&
        count(inv, Items.SWEET_BERRIES) == 1 &&
        count(inv, ModItems.STRAWBERRIES_SLICED) == 1;
  }

  public static List<Item> getWhippedCream() {
    return List.of(Items.SUGAR, Items.MILK_BUCKET, Items.MILK_BUCKET, Items.MILK_BUCKET);
  }

  public static List<Item> getTomatoPaste() {
    return List.of(ModItems.TOMATO);
  }

  private static boolean hasWhippedCream(DefaultedList<ItemStack> inv) {
    return count(inv, Items.SUGAR) == 1 && count(inv, Items.MILK_BUCKET) == 3;
  }

  private static int count(DefaultedList<ItemStack> inv, Item item) {
    int c = 0;
    for (int i = 0; i < 9; i++) if (inv.get(i).isOf(item)) c++;
    return c;
  }

  private static int count(DefaultedList<ItemStack> inv, Predicate<ItemStack> condition) {
    int c = 0;
    for (int i = 0; i < 9; i++) if (condition.test(inv.get(i))) c++;
    return c;
  }

  public static List<Item> getChoppedMeats() {
    return List.of(ModItems.CHOPPED_BEEF, ModItems.CHOPPED_CHICKEN, ModItems.CHOPPED_COD, ModItems.CHOPPED_MUTTON,
        ModItems.CHOPPED_PORKCHOP, ModItems.CHOPPED_RABBIT, ModItems.CHOPPED_SALMON);
  }

  private static boolean isChoppedMeat(ItemStack stack) {
    return getChoppedMeats().contains(stack.getItem());
  }

  public static List<List<Item>> getRecipeSlots(String id) {
    List<List<Item>> slots = new ArrayList<>();
    for (Item item : getRecipeIngredients(id)) slots.add(List.of(item));
    if (id.equals("savory_hand_pie")) slots.add(getChoppedMeats());
    return slots;
  }

  public static int getRequiredCount(ItemStack result) {
    if (result.getItem() instanceof HerbMealItem herbMeal) {
      Item base = ModItems.getBaseMeal(herbMeal.meal);
      return base == null ? 0 : getRequiredCount(new ItemStack(base)) + 1;
    }
    if (result.isOf(ModItems.DOUGH)) return 3;
    if (result.isOf(ModItems.APPLE_CIDER) ||
        result.isOf(ModItems.MASHED_POTATOES) ||
        result.isOf(ModItems.WHIPPED_CREAM)) return 4;
    if (result.isOf(ModItems.ROYAL_BOUNTY)) return 5;
    if (result.isOf(ModItems.FAIRY_SALAD) || result.isOf(ModItems.HEARTY_LAMB_STEW)) return 7;
    if (result.isOf(ModItems.APPLE_CIDER_PORK_ROAST) || result.isOf(ModItems.HOT_DRAGON_PIE) ||
        result.isOf(ModItems.RABBIT_POT_PIE) || result.isOf(ModItems.ROASTED_STUFFED_CHICKEN) ||
        result.isOf(ModItems.SAVORY_HAND_PIE) || result.isOf(ModItems.SEAFOOD_SALAD) ||
        result.isOf(ModItems.SWEET_BERRY_CREAM_PIE)) return 8;
    return 0;
  }

  public static boolean isGridPure(DefaultedList<ItemStack> inv, ItemStack result) {
    int actualItemCount = 0;
    for (int i = 0; i < 9; i++) {
      if (!inv.get(i).isEmpty()) {
        actualItemCount++;
      }
    }
    return actualItemCount == getRequiredCount(result);
  }

  public static Item getRecipe(String id) {
    return switch (id) {
      case "apple_cider_pork_roast" -> ModItems.APPLE_CIDER_PORK_ROAST;
      case "chopped_apples" -> ModItems.CHOPPED_APPLES;
      case "chopped_beef" -> ModItems.CHOPPED_BEEF;
      case "chopped_beetroot" -> ModItems.CHOPPED_BEETROOT;
      case "chopped_bread" -> ModItems.CHOPPED_BREAD;
      case "chopped_carrots" -> ModItems.CHOPPED_CARROTS;
      case "chopped_celery" -> ModItems.CHOPPED_CELERY;
      case "chopped_chicken" -> ModItems.CHOPPED_CHICKEN;
      case "chopped_cod" -> ModItems.CHOPPED_COD;
      case "chopped_garlic" -> ModItems.CHOPPED_GARLIC;
      case "chopped_lettuce" -> ModItems.CHOPPED_LETTUCE;
      case "chopped_mutton" -> ModItems.CHOPPED_MUTTON;
      case "chopped_onions" -> ModItems.CHOPPED_ONIONS;
      case "chopped_parsnips" -> ModItems.CHOPPED_PARSNIPS;
      case "chopped_porkchop" -> ModItems.CHOPPED_PORKCHOP;
      case "chopped_potatoes" -> ModItems.CHOPPED_POTATOES;
      case "chopped_rabbit" -> ModItems.CHOPPED_RABBIT;
      case "chopped_salmon" -> ModItems.CHOPPED_SALMON;
      case "chopped_tomatoes" -> ModItems.CHOPPED_TOMATOES;
      case "dough" -> ModItems.DOUGH;
      case "fairy_salad" -> ModItems.FAIRY_SALAD;
      case "flour" -> ModItems.FLOUR;
      case "hearty_lamb_stew" -> ModItems.HEARTY_LAMB_STEW;
      case "hot_dragon_pie" -> ModItems.HOT_DRAGON_PIE;
      case "hot_pepper_sliced" -> ModItems.HOT_PEPPER_SLICED;
      case "mashed_potatoes" -> ModItems.MASHED_POTATOES;
      case "rabbit_pot_pie" -> ModItems.RABBIT_POT_PIE;
      case "roasted_stuffed_chicken" -> ModItems.ROASTED_STUFFED_CHICKEN;
      case "royal_bounty" -> ModItems.ROYAL_BOUNTY;
      case "savory_hand_pie" -> ModItems.SAVORY_HAND_PIE;
      case "seafood_salad" -> ModItems.SEAFOOD_SALAD;
      case "strawberries_sliced" -> ModItems.STRAWBERRIES_SLICED;
      case "sweet_berry_cream_pie" -> ModItems.SWEET_BERRY_CREAM_PIE;
      case "tomato_paste" -> ModItems.TOMATO_PASTE;
      case "whipped_cream" -> ModItems.WHIPPED_CREAM;
      default -> null;
    };
  }

  public static List<Item> getRecipeIngredients(String id) {
    return switch (id) {
      case "apple_cider_pork_roast" -> getAppleCiderPorkRoast();
      case "chopped_apples" -> List.of(Items.APPLE);
      case "chopped_beef" -> List.of(Items.BEEF);
      case "chopped_beetroot" -> List.of(Items.BEETROOT);
      case "chopped_bread" -> List.of(Items.BREAD);
      case "chopped_carrots" -> List.of(Items.CARROT);
      case "chopped_celery" -> List.of(ModItems.CELERY);
      case "chopped_chicken" -> List.of(Items.CHICKEN);
      case "chopped_cod" -> List.of(Items.COD);
      case "chopped_garlic" -> List.of(ModItems.GARLIC);
      case "chopped_lettuce" -> List.of(ModItems.LETTUCE);
      case "chopped_mutton" -> List.of(Items.MUTTON);
      case "chopped_onions" -> List.of(ModItems.ONION);
      case "chopped_parsnips" -> List.of(ModItems.PARSNIP);
      case "chopped_porkchop" -> List.of(Items.PORKCHOP);
      case "chopped_potatoes" -> List.of(Items.POTATO);
      case "chopped_rabbit" -> List.of(Items.RABBIT);
      case "chopped_salmon" -> List.of(Items.SALMON);
      case "chopped_tomatoes" -> List.of(ModItems.TOMATO);
      case "dough" -> getDough();
      case "fairy_salad" -> getFairySalad();
      case "flour" -> getFlour();
      case "hearty_lamb_stew" -> getHeartyLambStew();
      case "hot_dragon_pie" -> getHotDragonPie();
      case "hot_pepper_sliced" -> List.of(ModItems.HOT_PEPPER);
      case "mashed_potatoes" -> getMashedPotatoes();
      case "rabbit_pot_pie" -> getRabbitPotPie();
      case "roasted_stuffed_chicken" -> getRoastedStuffedChicken();
      case "royal_bounty" -> getRoyalBounty();
      case "savory_hand_pie" -> getSavoryHandPie();
      case "seafood_salad" -> getSeafoodSalad();
      case "strawberries_sliced" -> List.of(ModItems.STRAWBERRIES);
      case "sweet_berry_cream_pie" -> getSweetBerryCreamPie();
      case "tomato_paste" -> getTomatoPaste();
      case "whipped_cream" -> getWhippedCream();
      default -> List.of();
    };
  }
}
