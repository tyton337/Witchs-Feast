package com.fae_feather.witchs_feast.recipe.custom;

import com.fae_feather.witchs_feast.recipe.ModRecipes;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;

public class GrindingRecipe extends WitchCraftingRecipe {
  public GrindingRecipe(Identifier id, ItemStack output, DefaultedList<Ingredient> recipeItems, int cookingTime) {
    super(id, output, recipeItems, cookingTime);
  }

  @Override
  public RecipeSerializer<?> getSerializer() {
    return ModRecipes.GRINDING_SERIALIZER;
  }

  @Override
  public RecipeType<?> getType() {
    return ModRecipes.GRINDING_TYPE;
  }
}