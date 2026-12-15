package com.fae_feather.witchs_feast.recipe;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.recipe.custom.*;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModRecipes {

  public static final RecipeType<CookingRangeRecipe> COOKING_RANGE_TYPE =
      Registry.register(Registries.RECIPE_TYPE, new Identifier(WitchsFeast.MOD_ID, "cooking_food_in_range"),
          new RecipeType<CookingRangeRecipe>() {
            @Override
            public String toString() {
              return "cooking_food_in_range";
            }
          });

  public static final RecipeSerializer<CookingRangeRecipe> COOKING_RANGE_SERIALIZER =
      Registry.register(Registries.RECIPE_SERIALIZER, new Identifier(WitchsFeast.MOD_ID, "cooking_food_in_range"),
          new WitchCraftingRecipe.Serializer<>(CookingRangeRecipe::new));

  public static final RecipeType<ChoppingRecipe> CHOPPING_TYPE =
      Registry.register(Registries.RECIPE_TYPE, new Identifier(WitchsFeast.MOD_ID, "chopping_food"),
          new RecipeType<ChoppingRecipe>() {
            @Override
            public String toString() {
              return "chopping_food";
            }
          });

  public static final RecipeSerializer<ChoppingRecipe> CHOPPING_SERIALIZER =
      Registry.register(Registries.RECIPE_SERIALIZER, new Identifier(WitchsFeast.MOD_ID, "chopping_food"),
          new WitchCraftingRecipe.Serializer<>(ChoppingRecipe::new));

  public static final RecipeType<GrindingRecipe> GRINDING_TYPE =
      Registry.register(Registries.RECIPE_TYPE, new Identifier(WitchsFeast.MOD_ID, "grinding_food"),
          new RecipeType<GrindingRecipe>() {
            @Override
            public String toString() {
              return "grinding_food";
            }
          });

  public static final RecipeSerializer<GrindingRecipe> GRINDING_SERIALIZER =
      Registry.register(Registries.RECIPE_SERIALIZER, new Identifier(WitchsFeast.MOD_ID, "grinding_food"),
          new WitchCraftingRecipe.Serializer<>(GrindingRecipe::new));

  public static final RecipeType<BoilingRecipe> BOILING_TYPE =
      Registry.register(Registries.RECIPE_TYPE, new Identifier(WitchsFeast.MOD_ID, "boiling_food"),
          new RecipeType<BoilingRecipe>() {
            @Override
            public String toString() {
              return "boiling_food";
            }
          });

  public static final RecipeSerializer<BoilingRecipe> BOILING_SERIALIZER =
      Registry.register(Registries.RECIPE_SERIALIZER, new Identifier(WitchsFeast.MOD_ID, "boiling_food"),
          new WitchCraftingRecipe.Serializer<>(BoilingRecipe::new));

  public static final RecipeType<MixingRecipe> MIXING_TYPE =
      Registry.register(Registries.RECIPE_TYPE, new Identifier(WitchsFeast.MOD_ID, "mixing_food"),
          new RecipeType<MixingRecipe>() {
            @Override
            public String toString() {
              return "mixing_food";
            }
          });

  public static final RecipeSerializer<MixingRecipe> MIXING_SERIALIZER =
      Registry.register(Registries.RECIPE_SERIALIZER, new Identifier(WitchsFeast.MOD_ID, "mixing_food"),
          new WitchCraftingRecipe.Serializer<>(MixingRecipe::new));


  public static void registerRecipes() {
    WitchsFeast.LOGGER.info("Registering ModRecipes for {}", WitchsFeast.MOD_ID);
  }
}
