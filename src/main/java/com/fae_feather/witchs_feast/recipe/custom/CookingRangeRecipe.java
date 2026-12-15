package com.fae_feather.witchs_feast.recipe.custom;

import com.fae_feather.witchs_feast.recipe.ModRecipes;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

public class CookingRangeRecipe extends WitchCraftingRecipe {
  public CookingRangeRecipe(Identifier id, ItemStack output, DefaultedList<Ingredient> recipeItems, int cookingTime) {
    super(id, output, recipeItems, cookingTime);
  }

  @Override
  public RecipeSerializer<?> getSerializer() {
    return ModRecipes.COOKING_RANGE_SERIALIZER;
  }

  @Override
  public RecipeType<?> getType() {
    return ModRecipes.COOKING_RANGE_TYPE;
  }

  @Override
  public boolean matches(SimpleInventory inventory, World world) {
    if (world.isClient()) return false;
    List<ItemStack> inputs = new ArrayList<>();
    for (int i = 0; i < 9; i++) {
      ItemStack stack = inventory.getStack(i);
      if (!stack.isEmpty()) {
        inputs.add(stack.copy());
      }
    }
    for (Ingredient ingredient : recipeItems) {
      boolean found = false;
      for (int i = 0; i < inputs.size(); i++) {
        if (ingredient.test(inputs.get(i))) {
          found = true;
          inputs.remove(i);
          break;
        }
      }
      if (!found) return false;
    }
    return inputs.isEmpty();
  }
}
