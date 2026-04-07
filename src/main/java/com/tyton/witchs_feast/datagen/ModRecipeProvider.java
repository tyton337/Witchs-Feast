package com.tyton.witchs_feast.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.tyton.witchs_feast.WitchsFeast;
import com.tyton.witchs_feast.item.ModItems;
import com.tyton.witchs_feast.recipe.ModRecipes;
import com.tyton.witchs_feast.util.CookingRecipeUtil;
import com.tyton.witchs_feast.util.HerbUtil;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
  static {
    ModItems.registerModItems();
    ModRecipes.registerRecipes();
  }
  public ModRecipeProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generate(Consumer<RecipeJsonProvider> exporter) {
    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CELERY_SEEDS, 1)
        .input(ModItems.CELERY)
        .criterion(hasItem(ModItems.CELERY), conditionsFromItem(ModItems.CELERY))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CELERY_SEEDS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.HOT_PEPPER_SEEDS, 1)
        .input(ModItems.HOT_PEPPER)
        .criterion(hasItem(ModItems.HOT_PEPPER), conditionsFromItem(ModItems.HOT_PEPPER))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.HOT_PEPPER_SEEDS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.LETTUCE_SEEDS, 1)
        .input(ModItems.LETTUCE)
        .criterion(hasItem(ModItems.LETTUCE), conditionsFromItem(ModItems.LETTUCE))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.LETTUCE_SEEDS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.ONION_SEEDS, 1)
        .input(ModItems.ONION)
        .criterion(hasItem(ModItems.ONION), conditionsFromItem(ModItems.ONION))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.ONION_SEEDS)));

    offerSmelting(exporter, List.of(Items.PUMPKIN_SEEDS), RecipeCategory.FOOD,
        ModItems.PUMPKIN_SEEDS_ROASTED, 0.1f, 200, "food");
    offerFoodCookingRecipe(exporter, "smoking", RecipeSerializer.SMOKING, 100,
        Items.PUMPKIN_SEEDS, ModItems.PUMPKIN_SEEDS_ROASTED, .1f);

    offerSmelting(exporter, List.of(ModItems.SUNFLOWER_KERNELS), RecipeCategory.FOOD,
        ModItems.SUNFLOWER_KERNELS_ROASTED, 0.1f, 200, "food");
    offerFoodCookingRecipe(exporter, "smoking", RecipeSerializer.SMOKING, 100,
        ModItems.SUNFLOWER_KERNELS, ModItems.SUNFLOWER_KERNELS_ROASTED, .1f);

    offerSmelting(exporter, List.of(ModItems.DOUGH), RecipeCategory.FOOD,
        Items.BREAD, 0.1f, 200, "food");
    offerFoodCookingRecipe(exporter, "smoking", RecipeSerializer.SMOKING, 100,
        ModItems.DOUGH, Items.BREAD, .1f);

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.STRAWBERRY_SEEDS, 1)
        .input(ModItems.STRAWBERRIES)
        .criterion(hasItem(ModItems.STRAWBERRIES), conditionsFromItem(ModItems.STRAWBERRIES))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.STRAWBERRY_SEEDS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.SUNFLOWER_KERNELS, 1)
        .input(ModItems.SUNFLOWER_SEEDS)
        .criterion(hasItem(ModItems.SUNFLOWER_SEEDS), conditionsFromItem(ModItems.SUNFLOWER_SEEDS))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.SUNFLOWER_KERNELS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.TOMATO_SEEDS, 1)
        .input(ModItems.TOMATO)
        .criterion(hasItem(ModItems.TOMATO), conditionsFromItem(ModItems.TOMATO))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.TOMATO_SEEDS)));

    addCookingRangeRecipes(exporter);
    addCookingPotRecipes(exporter);
    addCuttingBoardRecipes(exporter);
    addMixingBowlRecipes(exporter);
    addMortarRecipes(exporter);
  }

  //    Mixing Bowl: Dough, Mashed Potatoes, Whipped Cream, Fairy Salad
//    Pot: Apple Cider, Hearty Lamb Stew, Royal Bounty, Seafood Salad
  private void addCookingRangeRecipes(Consumer<RecipeJsonProvider> exporter) {
    List<String> recipes = List.of("apple_cider_pork_roast", "hot_dragon_pie", "savory_hand_pie",
        "rabbit_pot_pie", "roasted_stuffed_chicken", "sweet_berry_cream_pie");
    recipes.forEach((id) -> {
      offerCustomCookingRecipe(
          exporter,
          CookingRecipeUtil.getRecipe(id),           // The Base Result Item
          CookingRecipeUtil.getRecipeIngredients(id), // The Base Ingredients
          "witchs_feast:cooking_food_in_range"
      );
      offerDummyVanillaRecipe(exporter, CookingRecipeUtil.getRecipe(id), null,          // The Base Result Item
          CookingRecipeUtil.getRecipeIngredients(id));
      for (String h: HerbUtil.HERBS) {
        String herb = h.toLowerCase().replace("'", "").replace("’", "").replace(" ", "_");
        offerCustomCookingRecipe(
            exporter,
            ModItems.HERB_MEAL_VARIANTS.get(id + "_" + herb), // The Result
            HerbUtil.getHerb(herb),                       // The Herb
            CookingRecipeUtil.getRecipeIngredients(id),       // The Base Meal
            "witchs_feast:cooking_food_in_range"                         // The Block Type
        );
        offerDummyVanillaRecipe(exporter, ModItems.HERB_MEAL_VARIANTS.get(id + "_" + herb), HerbUtil.getHerb(herb),          // The Base Result Item
            CookingRecipeUtil.getRecipeIngredients(id));
      }
    });
  }

  private void addCookingPotRecipes(Consumer<RecipeJsonProvider> exporter) {
    offerCustomCookingRecipe(exporter, ModItems.APPLE_CIDER, CookingRecipeUtil.getAppleCider(),
        "witchs_feast:boiling_food");
    List<String> recipes = List.of("hearty_lamb_stew", "royal_bounty",
        "seafood_salad");
    recipes.forEach((id) -> {
      offerCustomCookingRecipe(
          exporter,
          CookingRecipeUtil.getRecipe(id),           // The Base Result Item
          CookingRecipeUtil.getRecipeIngredients(id), // The Base Ingredients
          "witchs_feast:boiling_food"
      );
      for (String h: HerbUtil.HERBS) {
        String herb = h.toLowerCase().replace("'", "").replace("’", "").replace(" ", "_");
        offerCustomCookingRecipe(
            exporter,
            ModItems.HERB_MEAL_VARIANTS.get(id + "_" + herb), // The Result
            HerbUtil.getHerb(herb),                       // The Herb
            CookingRecipeUtil.getRecipeIngredients(id),       // The Base Meal
            "witchs_feast:boiling_food"                         // The Block Type
        );
      }
    });
  }

  private void addCuttingBoardRecipes(Consumer<RecipeJsonProvider> exporter) {
    List<String> recipes = List.of("chopped_apples", "chopped_beef", "chopped_beetroot", "chopped_bread",
        "chopped_carrots", "chopped_celery", "chopped_chicken", "chopped_cod", "chopped_garlic", "chopped_lettuce",
        "chopped_mutton", "chopped_onions", "chopped_parsnips", "chopped_porkchop", "chopped_potatoes",
        "chopped_rabbit", "chopped_salmon", "chopped_tomatoes", "hot_pepper_sliced", "strawberries_sliced");
    recipes.forEach((id) -> {
      offerCustomCookingRecipe(exporter, CookingRecipeUtil.getRecipe(id), CookingRecipeUtil.getRecipeIngredients(id),
          "witchs_feast:chopping_food");
    });
  }

  private void addMixingBowlRecipes(Consumer<RecipeJsonProvider> exporter) {
    List<String> recipes = List.of("dough", "mashed_potatoes", "whipped_cream");
    recipes.forEach((id) -> {
      offerCustomCookingRecipe(exporter, CookingRecipeUtil.getRecipe(id), CookingRecipeUtil.getRecipeIngredients(id),
          "witchs_feast:mixing_food");
    });
    offerCustomCookingRecipe(
        exporter,
        ModItems.HERB_MEAL_VARIANTS.get("fairy_salad"),
        CookingRecipeUtil.getRecipeIngredients("fairy_salad"),
        "witchs_feast:mixing_food"
    );
      for (String h: HerbUtil.HERBS) {
        String herb = h.toLowerCase().replace("'", "").replace("’", "").replace(" ", "_");
        offerCustomCookingRecipe(
            exporter,
            ModItems.HERB_MEAL_VARIANTS.get("fairy_salad" + "_" + herb), // The Result
            HerbUtil.getHerb(herb),                       // The Herb
            CookingRecipeUtil.getRecipeIngredients("fairy_salad"),       // The Base Meal
            "witchs_feast:mixing_food"                         // The Block Type
        );
      }
  }

  private void addMortarRecipes(Consumer<RecipeJsonProvider> exporter) {
    List<String> recipes = List.of("flour", "tomato_paste");
    recipes.forEach((id) -> {
      offerCustomCookingRecipe(exporter, CookingRecipeUtil.getRecipe(id), CookingRecipeUtil.getRecipeIngredients(id),
          "witchs_feast:grinding_food");
    });
  }

  private void offerCustomCookingRecipe(Consumer<RecipeJsonProvider> exporter, Item result, Item herb, List<Item> ingredientsList, String cookingType) {
    JsonObject json = new JsonObject();
    json.addProperty("type", cookingType);
    JsonArray ingredients = new JsonArray();
    if (herb != null) {
      ingredients.add(Ingredient.ofItems(herb).toJson());
    }
    for (Item i : ingredientsList) {
      ingredients.add(Ingredient.ofItems(i).toJson());
    }
    json.add("ingredients", ingredients);
    json.addProperty("result", Registries.ITEM.getId(result).toString());
    json.addProperty("cookingtime", 200);
    Identifier recipeId = new Identifier(WitchsFeast.MOD_ID, Registries.ITEM.getId(result).getPath());
    exporter.accept(new CustomRecipeProvider(recipeId, json));
  }

  private void offerCustomCookingRecipe(Consumer<RecipeJsonProvider> exporter, Item result, List<Item> ingredientsList, String cookingType) {
    JsonObject json = new JsonObject();
    json.addProperty("type", cookingType);

    JsonArray ingredients = new JsonArray();
    for (Item i : ingredientsList) {
      ingredients.add(Ingredient.ofItems(i).toJson());
    }

    json.add("ingredients", ingredients);

    json.addProperty("result", Registries.ITEM.getId(result).toString());
    json.addProperty("cookingtime", 200);

    Identifier recipeId = new Identifier(WitchsFeast.MOD_ID, Registries.ITEM.getId(result).getPath());
    exporter.accept(new CustomRecipeProvider(recipeId, json));
  }

  private void offerDummyVanillaRecipe(Consumer<RecipeJsonProvider> exporter, Item result, Item herb, List<Item> ingredientsList) {
    ShapelessRecipeJsonBuilder builder = ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, result);

    if (herb != null) builder.input(herb);

    for (Item i : ingredientsList) {
      builder.input(i);
    }

    // Fix: Use the inherited helper methods from FabricRecipeProvider/RecipeProvider
    builder.criterion(hasItem(result), conditionsFromItem(result));

    // Unique ID for the ghost recipe
    String herbPath = (herb != null) ? Registries.ITEM.getId(herb).getPath() + "_" : "";
    Identifier dummyId = new Identifier(WitchsFeast.MOD_ID, "book/" + herbPath + Registries.ITEM.getId(result).getPath());

    // Export using your ConditionalDummyProvider
    builder.offerTo(original -> exporter.accept(new ConditionalDummyProvider(dummyId, original)));
  }
}
