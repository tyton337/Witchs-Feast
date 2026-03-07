package com.tyton.witchs_feast.util;

import com.tyton.witchs_feast.item.ModItems;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.collection.DefaultedList;

import java.util.function.Predicate;

public class CookingRecipeUtil {
  public static ItemStack getCustomRecipeResult(DefaultedList<ItemStack> inv) {
    if (hasAppleCiderPorkRoast(inv)) return new ItemStack(ModItems.APPLE_CIDER_PORK_ROAST);
    if (hasFairySalad(inv)) return new ItemStack(ModItems.FAIRY_SALAD);
    if (hasHeartyLambStew(inv)) return new ItemStack(ModItems.HEARTY_LAMB_STEW);
    if (hasHotDragonPie(inv)) return new ItemStack(ModItems.HOT_DRAGON_PIE);
    if (hasRabbitPotPie(inv)) return new ItemStack(ModItems.RABBIT_POT_PIE);
    if (hasRoastedStuffedChicken(inv)) return new ItemStack(ModItems.ROASTED_STUFFED_CHICKEN);
    if (hasRoyalBounty(inv)) return new ItemStack(ModItems.ROYAL_BOUNTY);
    if (hasSavoryHandPie(inv)) return new ItemStack(ModItems.SAVORY_HAND_PIE);
    if (hasSeafoodSalad(inv)) return new ItemStack(ModItems.SEAFOOD_SALAD);
    if (hasSweetBerryCreamPie(inv)) return new ItemStack(ModItems.SWEET_BERRY_CREAM_PIE);

    return ItemStack.EMPTY;
  }

  private static boolean hasAppleCiderPorkRoast(DefaultedList<ItemStack> inv) {
    return count(inv, ModItems.APPLE_CIDER) == 1 && count(inv, ModItems.CHOPPED_APPLES) == 1 &&
        count(inv, ModItems.CHOPPED_BEETROOT) == 1 && count(inv, ModItems.CHOPPED_GARLIC) == 2 &&
        count(inv, ModItems.CHOPPED_ONIONS) == 1 && count(inv, Items.COOKED_PORKCHOP) == 1 &&
        count(inv, ModItems.MASHED_POTATOES) == 1;
  }

  private static boolean hasFairySalad(DefaultedList<ItemStack> inv) {
    return count(inv, Items.BOWL) == 1 && count(inv, Items.CORNFLOWER) == 1 &&
        count(inv, Items.DANDELION) == 1 && count(inv, Items.HONEY_BOTTLE) == 1 &&
        count(inv, ModItems.CHOPPED_LETTUCE) == 1 && count(inv, ModItems.PUMPKIN_SEEDS_ROASTED) == 1 &&
        count(inv, ModItems.SUNFLOWER_KERNELS_ROASTED) == 1;
  }

  private static boolean hasHeartyLambStew(DefaultedList<ItemStack> inv) {
    return count(inv, Items.BOWL) == 1 && count(inv, ModItems.CHOPPED_CARROTS) == 1 &&
        count(inv, ModItems.CHOPPED_GARLIC) == 1 && count(inv, ModItems.CHOPPED_MUTTON) == 1 &&
        count(inv, ModItems.CHOPPED_ONIONS) == 1 && count(inv, ModItems.CHOPPED_PARSNIPS) == 1 &&
        count(inv, ModItems.CHOPPED_POTATOES) == 1;
  }

  private static boolean hasHotDragonPie(DefaultedList<ItemStack> inv) {
    return count(inv, ModItems.CHOPPED_BEEF) == 1 && count(inv, ModItems.CHOPPED_GARLIC) == 1 &&
        count(inv, ModItems.CHOPPED_ONIONS) == 1 && count(inv, ModItems.DOUGH) == 3 &&
        count(inv, ModItems.HOT_PEPPER_SLICED) == 1 && // Fixed: Was chopped parsnips
        count(inv, ModItems.TOMATO_PASTE) == 1;      // Fixed: Was mashed potatoes
  }

  private static boolean hasRabbitPotPie(DefaultedList<ItemStack> inv) {
    return count(inv, Items.COOKED_RABBIT) == 1 && count(inv, ModItems.DOUGH) == 3 &&
        count(inv, ModItems.CHOPPED_CARROTS) == 1 && count(inv, ModItems.CHOPPED_CELERY) == 1 &&
        count(inv, ModItems.CHOPPED_GARLIC) == 1 && count(inv, ModItems.CHOPPED_ONIONS) == 1;
  }

  private static boolean hasRoastedStuffedChicken(DefaultedList<ItemStack> inv) {
    return count(inv, Items.COOKED_CHICKEN) == 1 && // Fixed: Was cooked rabbit
        count(inv, Items.SWEET_BERRIES) == 1 &&
        count(inv, ModItems.CHOPPED_BREAD) == 1 && count(inv, ModItems.CHOPPED_CARROTS) == 1 &&
        count(inv, ModItems.CHOPPED_CELERY) == 1 && count(inv, ModItems.CHOPPED_GARLIC) == 2 &&
        count(inv, ModItems.CHOPPED_ONIONS) == 1;
  }

  private static boolean hasRoyalBounty(DefaultedList<ItemStack> inv) {
    return count(inv, Items.BOWL) == 1 && count(inv, Items.COOKED_BEEF) == 1 &&
        count(inv, Items.GOLDEN_APPLE) == 1 && count(inv, Items.GOLDEN_CARROT) == 1 &&
        count(inv, Items.GLISTERING_MELON_SLICE) == 1;
  }

  private static boolean hasSavoryHandPie(DefaultedList<ItemStack> inv) {
    return count(inv, ModItems.DOUGH) == 3 && count(inv, CookingRecipeUtil::isChoppedMeat) == 1 &&
        count(inv, ModItems.CHOPPED_CARROTS) == 1 && count(inv, ModItems.CHOPPED_GARLIC) == 1 &&
        count(inv, ModItems.CHOPPED_ONIONS) == 1 && count(inv, ModItems.CHOPPED_POTATOES) == 1;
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

  private static boolean hasSweetBerryCreamPie(DefaultedList<ItemStack> inv) {
    return count(inv, ModItems.DOUGH) == 3 &&
        count(inv, ModItems.WHIPPED_CREAM) == 2 &&
        count(inv, Items.SUGAR) == 1 &&
        count(inv, Items.SWEET_BERRIES) == 1 &&
        count(inv, ModItems.STRAWBERRIES_SLICED) == 1;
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

  private static boolean isChoppedMeat(ItemStack stack) {
    return stack.isOf(ModItems.CHOPPED_BEEF) || stack.isOf(ModItems.CHOPPED_CHICKEN) ||
        stack.isOf(ModItems.CHOPPED_COD) || stack.isOf(ModItems.CHOPPED_MUTTON) ||
        stack.isOf(ModItems.CHOPPED_PORKCHOP) || stack.isOf(ModItems.CHOPPED_RABBIT) ||
        stack.isOf(ModItems.CHOPPED_SALMON);
  }

  public static int getRequiredCount(ItemStack result) {
    if (result.isOf(ModItems.APPLE_CIDER_PORK_ROAST)) return 8;
    if (result.isOf(ModItems.FAIRY_SALAD)) return 7;
    if (result.isOf(ModItems.HEARTY_LAMB_STEW)) return 7;
    if (result.isOf(ModItems.HOT_DRAGON_PIE)) return 8;
    if (result.isOf(ModItems.RABBIT_POT_PIE)) return 8;
    if (result.isOf(ModItems.ROASTED_STUFFED_CHICKEN)) return 8;
    if (result.isOf(ModItems.ROYAL_BOUNTY)) return 5;
    if (result.isOf(ModItems.SAVORY_HAND_PIE)) return 8;
    if (result.isOf(ModItems.SEAFOOD_SALAD)) return 8;
    if (result.isOf(ModItems.SWEET_BERRY_CREAM_PIE)) return 8;
    return 0;
  }
}