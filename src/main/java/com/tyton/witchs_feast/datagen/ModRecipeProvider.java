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
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModRecipeProvider extends FabricRecipeProvider {
  static {
    ModItems.registerModItems();
    ModRecipes.registerRecipes();
  }

  private enum Station {
    RANGE(() -> ModRecipes.COOKING_RANGE_SERIALIZER),
    POT(() -> ModRecipes.BOILING_SERIALIZER),
    CHOPPING(() -> ModRecipes.CHOPPING_SERIALIZER),
    MIXING(() -> ModRecipes.MIXING_SERIALIZER),
    GRINDING(() -> ModRecipes.GRINDING_SERIALIZER);

    private final Supplier<RecipeSerializer<?>> serializer;

    Station(Supplier<RecipeSerializer<?>> serializer) {
      this.serializer = serializer;
    }

    RecipeSerializer<?> serializer() {
      return serializer.get();
    }
  }

  public ModRecipeProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generate(Consumer<RecipeJsonProvider> exporter) {
    addSeedRecipes(exporter, ModItems.CELERY_SEEDS, ModItems.CELERY);
    addSeedRecipes(exporter, ModItems.HOT_PEPPER_SEEDS, ModItems.HOT_PEPPER);
    addSeedRecipes(exporter, ModItems.LETTUCE_SEEDS, ModItems.LETTUCE);
    addSeedRecipes(exporter, ModItems.ONION_SEEDS, ModItems.ONION);
    addSeedRecipes(exporter, ModItems.STRAWBERRY_SEEDS, ModItems.STRAWBERRIES);
    addSeedRecipes(exporter, ModItems.TOMATO_SEEDS, ModItems.TOMATO);
    addSeedRecipes(exporter, ModItems.SUNFLOWER_SEEDS, Items.SUNFLOWER);
    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.GARLIC_CLOVE, 2)
        .input(ModItems.GARLIC)
        .criterion(hasItem(ModItems.GARLIC), conditionsFromItem(ModItems.GARLIC))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.GARLIC_CLOVE)));
    addSeedRecipes(exporter, ModItems.SUNFLOWER_KERNELS, ModItems.SUNFLOWER_SEEDS);

    addRoastingRecipes(exporter, Items.PUMPKIN_SEEDS, ModItems.PUMPKIN_SEEDS_ROASTED);
    addRoastingRecipes(exporter, ModItems.SUNFLOWER_KERNELS, ModItems.SUNFLOWER_KERNELS_ROASTED);
    addRoastingRecipes(exporter, ModItems.GARLIC_CLOVE, ModItems.GARLIC_CLOVE_ROASTED);
    addRoastingRecipes(exporter, ModItems.DOUGH, Items.BREAD);

    addCookingRangeRecipes(exporter);
    addCookingPotRecipes(exporter);
    addCuttingBoardRecipes(exporter);
    addMixingBowlRecipes(exporter);
    addMortarRecipes(exporter);

    addKnifeRecipes(exporter);
  }

  private void addCookingRangeRecipes(Consumer<RecipeJsonProvider> exporter) {
    List.of("apple_cider_pork_roast", "hot_dragon_pie", "savory_hand_pie",
            "rabbit_pot_pie", "roasted_stuffed_chicken", "sweet_berry_cream_pie")
        .forEach(id -> addMeal(exporter, Station.RANGE, id, CookingRecipeUtil.getRecipe(id)));
  }

  private void addCookingPotRecipes(Consumer<RecipeJsonProvider> exporter) {
    addStationRecipe(exporter, Station.POT, ModItems.APPLE_CIDER, null, CookingRecipeUtil.getAppleCider());
    List.of("hearty_lamb_stew", "royal_bounty", "seafood_salad")
        .forEach(id -> addMeal(exporter, Station.POT, id, CookingRecipeUtil.getRecipe(id)));
  }

  private void addCuttingBoardRecipes(Consumer<RecipeJsonProvider> exporter) {
    List.of("chopped_apples", "chopped_beef", "chopped_beetroot", "chopped_bread",
            "chopped_carrots", "chopped_celery", "chopped_chicken", "chopped_cod", "chopped_garlic",
            "chopped_lettuce", "chopped_mutton", "chopped_onions", "chopped_parsnips", "chopped_porkchop",
            "chopped_potatoes", "chopped_rabbit", "chopped_salmon", "chopped_tomatoes",
            "hot_pepper_sliced", "strawberries_sliced")
        .forEach(id -> addStationRecipe(exporter, Station.CHOPPING, CookingRecipeUtil.getRecipe(id), null,
            CookingRecipeUtil.getRecipeIngredients(id)));
  }

  private void addMixingBowlRecipes(Consumer<RecipeJsonProvider> exporter) {
    List.of("dough", "mashed_potatoes", "whipped_cream")
        .forEach(id -> addStationRecipe(exporter, Station.MIXING, CookingRecipeUtil.getRecipe(id), null,
            CookingRecipeUtil.getRecipeIngredients(id)));
    addMeal(exporter, Station.MIXING, "fairy_salad", ModItems.FAIRY_SALAD);
  }

  private void addMortarRecipes(Consumer<RecipeJsonProvider> exporter) {
    List.of("flour", "tomato_paste")
        .forEach(id -> addStationRecipe(exporter, Station.GRINDING, CookingRecipeUtil.getRecipe(id), null,
            CookingRecipeUtil.getRecipeIngredients(id)));
  }

  private void addMeal(Consumer<RecipeJsonProvider> exporter, Station station, String id, Item base) {
    List<Item> ingredients = CookingRecipeUtil.getRecipeIngredients(id);
    addStationRecipe(exporter, station, base, null, ingredients);
    for (String herb : HerbUtil.HERBS) {
      String key = DatagenNames.slug(herb);
      addStationRecipe(exporter, station, herbVariant(id + "_" + key), HerbUtil.getHerb(key), ingredients);
    }
  }

  private void addStationRecipe(Consumer<RecipeJsonProvider> exporter, Station station, Item result,
                                @Nullable Item herb, List<Item> ingredientItems) {
    JsonArray ingredients = new JsonArray();
    if (herb != null) {
      ingredients.add(Ingredient.ofItems(herb).toJson());
    }
    for (Item item : ingredientItems) {
      ingredients.add(Ingredient.ofItems(item).toJson());
    }

    JsonObject json = new JsonObject();
    json.add("ingredients", ingredients);
    json.addProperty("result", Registries.ITEM.getId(result).toString());
    json.addProperty("cookingtime", 200);

    Identifier recipeId = new Identifier(WitchsFeast.MOD_ID, Registries.ITEM.getId(result).getPath());
    exporter.accept(new CustomRecipeProvider(recipeId, station.serializer(), json));
  }

  private void addSeedRecipes(Consumer<RecipeJsonProvider> exporter, ItemConvertible result, ItemConvertible input) {
    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, result, 1)
        .input(input)
        .criterion(hasItem(input), conditionsFromItem(input))
        .offerTo(exporter, new Identifier(getRecipeName(result)));
  }

  private void addRoastingRecipes(Consumer<RecipeJsonProvider> exporter, ItemConvertible input,
                                  ItemConvertible output) {
    offerSmelting(exporter, List.of(input), RecipeCategory.FOOD, output, 0.1f, 200, "food");
    offerFoodCookingRecipe(exporter, "smoking", RecipeSerializer.SMOKING, 100, input, output, 0.1f);
  }

  private static Item herbVariant(String key) {
    Item item = ModItems.HERB_MEAL_VARIANTS.get(key);
    if (item == null) {
      throw new IllegalStateException("No herb meal variant is registered for '" + key + "'");
    }
    return item;
  }

  private void addKnifeRecipes(Consumer<RecipeJsonProvider> exporter) {
    addKnife(exporter, ModItems.WOOD_KNIFE, ItemTags.PLANKS, "has_planks");
    addKnife(exporter, ModItems.STONE_KNIFE, ItemTags.STONE_TOOL_MATERIALS, "has_stone");
    addKnife(exporter, ModItems.COPPER_KNIFE, Items.COPPER_INGOT);
    addKnife(exporter, ModItems.IRON_KNIFE, Items.IRON_INGOT);
    addKnife(exporter, ModItems.GOLDEN_KNIFE, Items.GOLD_INGOT);
    addKnife(exporter, ModItems.DIAMOND_KNIFE, Items.DIAMOND);
    addKnife(exporter, ModItems.NETHERITE_KNIFE, Items.NETHERITE_INGOT);
  }

  private void addKnife(Consumer<RecipeJsonProvider> exporter, Item knife, TagKey<Item> material, String criterion) {
    ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, knife)
        .pattern(" M")
        .pattern("S ")
        .input('M', material)
        .input('S', Items.STICK)
        .criterion(criterion, conditionsFromTag(material))
        .offerTo(exporter, knifeId(knife));
  }

  private void addKnife(Consumer<RecipeJsonProvider> exporter, Item knife, ItemConvertible material) {
    ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, knife)
        .pattern(" M")
        .pattern("S ")
        .input('M', material)
        .input('S', Items.STICK)
        .criterion(hasItem(material), conditionsFromItem(material))
        .offerTo(exporter, knifeId(knife));
  }

  private static Identifier knifeId(Item knife) {
    return new Identifier(WitchsFeast.MOD_ID, Registries.ITEM.getId(knife).getPath());
  }
}