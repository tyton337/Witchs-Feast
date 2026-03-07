package com.tyton.witchs_feast.datagen;

import com.tyton.witchs_feast.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
  private static final List<ItemConvertible> CHOPPED_MEATS = List.of(ModItems.CHOPPED_BEEF,
      ModItems.CHOPPED_CHICKEN, ModItems.CHOPPED_COD, ModItems.CHOPPED_MUTTON,
      ModItems.CHOPPED_PORKCHOP, ModItems.CHOPPED_RABBIT, ModItems.CHOPPED_SALMON);
  public ModRecipeProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generate(Consumer<RecipeJsonProvider> exporter) {
    //Meals
    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.APPLE_CIDER_PORK_ROAST, 1)
        .pattern("AC ")
        .pattern("GPG")
        .pattern("MOB")
        .input('P', Items.COOKED_PORKCHOP)
        .input('C', ModItems.APPLE_CIDER)
        .input('A', ModItems.CHOPPED_APPLES)
        .input('B', ModItems.CHOPPED_BEETROOT)
        .input('G', ModItems.CHOPPED_GARLIC)
        .input('O', ModItems.CHOPPED_ONIONS)
        .input('M', ModItems.MASHED_POTATOES)
        .criterion(hasItem(Items.APPLE), conditionsFromItem(Items.APPLE))
        .criterion(hasItem(Items.BEETROOT), conditionsFromItem(Items.BEETROOT))
        .criterion(hasItem(Items.PORKCHOP), conditionsFromItem(Items.PORKCHOP))
        .criterion(hasItem(Items.POTATO), conditionsFromItem(Items.POTATO))
        .criterion(hasItem(ModItems.GARLIC), conditionsFromItem(ModItems.GARLIC))
        .criterion(hasItem(ModItems.ONION), conditionsFromItem(ModItems.ONION))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.APPLE_CIDER_PORK_ROAST)));

    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.FAIRY_SALAD, 1)
        .pattern("PHS")
        .pattern("CDL")
        .pattern(" B ")
        .input('C', Items.CORNFLOWER)
        .input('D', Items.DANDELION)
        .input('H', Items.HONEY_BOTTLE)
        .input('L', ModItems.CHOPPED_LETTUCE)
        .input('P', ModItems.PUMPKIN_SEEDS_ROASTED)
        .input('S', ModItems.SUNFLOWER_KERNELS_ROASTED)
        .input('B', Items.BOWL)
        .criterion(hasItem(Items.CORNFLOWER), conditionsFromItem(Items.CORNFLOWER))
        .criterion(hasItem(Items.DANDELION), conditionsFromItem(Items.DANDELION))
        .criterion(hasItem(Items.HONEY_BOTTLE), conditionsFromItem(Items.HONEY_BOTTLE))
        .criterion(hasItem(ModItems.LETTUCE), conditionsFromItem(ModItems.LETTUCE))
        .criterion(hasItem(Items.SUNFLOWER), conditionsFromItem(Items.SUNFLOWER))
        .criterion(hasItem(Items.PUMPKIN), conditionsFromItem(Items.PUMPKIN))
        .criterion(hasItem(Items.PUMPKIN_SEEDS), conditionsFromItem(Items.PUMPKIN_SEEDS))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.FAIRY_SALAD)));

    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.HEARTY_LAMB_STEW, 1)
        .pattern("COG")
        .pattern("PMS")
        .pattern(" B ")
        .input('C', ModItems.CHOPPED_CARROTS)
        .input('G', ModItems.CHOPPED_GARLIC)
        .input('M', ModItems.CHOPPED_MUTTON)
        .input('O', ModItems.CHOPPED_ONIONS)
        .input('P', ModItems.CHOPPED_PARSNIPS)
        .input('S', ModItems.CHOPPED_POTATOES)
        .input('B', Items.BOWL)
        .criterion(hasItem(Items.CARROT), conditionsFromItem(Items.CARROT))
        .criterion(hasItem(Items.MUTTON), conditionsFromItem(Items.MUTTON))
        .criterion(hasItem(Items.POTATO), conditionsFromItem(Items.POTATO))
        .criterion(hasItem(ModItems.GARLIC), conditionsFromItem(ModItems.GARLIC))
        .criterion(hasItem(ModItems.ONION), conditionsFromItem(ModItems.ONION))
        .criterion(hasItem(ModItems.PARSNIP), conditionsFromItem(ModItems.PARSNIP))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.HEARTY_LAMB_STEW)));

    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.HOT_DRAGON_PIE, 1)
        .pattern("DDD")
        .pattern("GB ")
        .pattern("POT")
        .input('D', ModItems.DOUGH)
        .input('B', ModItems.CHOPPED_BEEF)
        .input('G', ModItems.CHOPPED_GARLIC)
        .input('O', ModItems.CHOPPED_ONIONS)
        .input('P', ModItems.HOT_PEPPER_SLICED)
        .input('T', ModItems.TOMATO_PASTE)
        .criterion(hasItem(Items.COOKED_BEEF), conditionsFromItem(Items.COOKED_BEEF))
        .criterion(hasItem(ModItems.DOUGH), conditionsFromItem(ModItems.DOUGH))
        .criterion(hasItem(ModItems.GARLIC), conditionsFromItem(ModItems.GARLIC))
        .criterion(hasItem(ModItems.ONION), conditionsFromItem(ModItems.ONION))
        .criterion(hasItem(ModItems.HOT_PEPPER), conditionsFromItem(ModItems.HOT_PEPPER))
        .criterion(hasItem(ModItems.TOMATO), conditionsFromItem(ModItems.TOMATO))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.HOT_DRAGON_PIE)));

    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.RABBIT_POT_PIE, 1)
        .pattern("DDD")
        .pattern("GR ")
        .pattern("CVO")
        .input('R', Items.COOKED_RABBIT)
        .input('V', ModItems.CHOPPED_CARROTS)
        .input('C', ModItems.CHOPPED_CELERY)
        .input('D', ModItems.DOUGH)
        .input('G', ModItems.CHOPPED_GARLIC)
        .input('O', ModItems.CHOPPED_ONIONS)
        .criterion(hasItem(Items.CARROT), conditionsFromItem(Items.CARROT))
        .criterion(hasItem(Items.RABBIT), conditionsFromItem(Items.RABBIT))
        .criterion(hasItem(ModItems.CELERY), conditionsFromItem(ModItems.CELERY))
        .criterion(hasItem(ModItems.DOUGH), conditionsFromItem(ModItems.DOUGH))
        .criterion(hasItem(ModItems.GARLIC), conditionsFromItem(ModItems.GARLIC))
        .criterion(hasItem(ModItems.ONION), conditionsFromItem(ModItems.ONION))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.RABBIT_POT_PIE)));

    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.ROASTED_STUFFED_CHICKEN, 1)
        .pattern("GSG")
        .pattern("CV ")
        .pattern("BOA")
        .input('C', Items.COOKED_CHICKEN)
        .input('S', Items.SWEET_BERRIES)
        .input('B', ModItems.CHOPPED_BREAD )
        .input('V', ModItems.CHOPPED_CARROTS)
        .input('A', ModItems.CHOPPED_CELERY)
        .input('G', ModItems.CHOPPED_GARLIC)
        .input('O', ModItems.CHOPPED_ONIONS)
        .criterion(hasItem(Items.BREAD), conditionsFromItem(Items.BREAD))
        .criterion(hasItem(Items.CARROT), conditionsFromItem(Items.CARROT))
        .criterion(hasItem(Items.CHICKEN), conditionsFromItem(Items.CHICKEN))
        .criterion(hasItem(Items.SWEET_BERRIES), conditionsFromItem(Items.SWEET_BERRIES))
        .criterion(hasItem(ModItems.CELERY), conditionsFromItem(ModItems.CELERY))
        .criterion(hasItem(ModItems.GARLIC), conditionsFromItem(ModItems.GARLIC))
        .criterion(hasItem(ModItems.ONION), conditionsFromItem(ModItems.ONION))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.ROASTED_STUFFED_CHICKEN)));

    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.ROYAL_BOUNTY, 1)
        .pattern("S A")
        .pattern("M C")
        .pattern(" B ")
        .input('S', Items.COOKED_BEEF)
        .input('A', Items.GOLDEN_APPLE)
        .input('C', Items.GOLDEN_CARROT)
        .input('M', Items.GLISTERING_MELON_SLICE)
        .input('B', Items.BOWL)
        .criterion(hasItem(Items.COOKED_BEEF), conditionsFromItem(Items.COOKED_BEEF))
        .criterion(hasItem(Items.GOLDEN_APPLE), conditionsFromItem(Items.GOLDEN_APPLE))
        .criterion(hasItem(Items.GOLDEN_CARROT), conditionsFromItem(Items.GOLDEN_CARROT))
        .criterion(hasItem(Items.GLISTERING_MELON_SLICE), conditionsFromItem(Items.GLISTERING_MELON_SLICE))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.ROYAL_BOUNTY)));

    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.SAVORY_HAND_PIE, 1)
        .pattern("DDD")
        .pattern("GM ")
        .pattern("COP")
        .input('M', Ingredient.ofItems(CHOPPED_MEATS.toArray(new ItemConvertible[0])))
        .input('C', ModItems.CHOPPED_CARROTS)
        .input('D', ModItems.DOUGH)
        .input('G', ModItems.CHOPPED_GARLIC)
        .input('O', ModItems.CHOPPED_ONIONS)
        .input('P', ModItems.CHOPPED_POTATOES)
        .criterion(hasItem(Items.POTATO), conditionsFromItem(Items.POTATO))
        .criterion(hasItem(Items.CARROT), conditionsFromItem(Items.CARROT))
        .criterion(hasItem(ModItems.DOUGH), conditionsFromItem(ModItems.DOUGH))
        .criterion(hasItem(ModItems.GARLIC), conditionsFromItem(ModItems.GARLIC))
        .criterion(hasItem(ModItems.ONION), conditionsFromItem(ModItems.ONION))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.SAVORY_HAND_PIE)));

    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.SEAFOOD_SALAD, 1)
        .pattern("CSQ")
        .pattern("GOT")
        .pattern("KB ")
        .input('B', Items.BOWL)
        .input('K', Items.INK_SAC)
        .input('S', ModItems.CHOPPED_SALMON)
        .input('C', ModItems.CHOPPED_COD)
        .input('Q', ModItems.SQUID_TENTACLE)
        .input('T', ModItems.CHOPPED_TOMATOES)
        .input('O', ModItems.CHOPPED_ONIONS)
        .input('G', ModItems.CHOPPED_GARLIC)
        .criterion(hasItem(Items.COD), conditionsFromItem(Items.COD))
        .criterion(hasItem(Items.INK_SAC), conditionsFromItem(Items.INK_SAC))
        .criterion(hasItem(Items.SALMON), conditionsFromItem(Items.SALMON))
        .criterion(hasItem(ModItems.GARLIC), conditionsFromItem(ModItems.GARLIC))
        .criterion(hasItem(ModItems.ONION), conditionsFromItem(ModItems.ONION))
        .criterion(hasItem(ModItems.SQUID_TENTACLE), conditionsFromItem(ModItems.SQUID_TENTACLE))
        .criterion(hasItem(ModItems.TOMATO), conditionsFromItem(ModItems.TOMATO))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.SEAFOOD_SALAD)));

    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.SWEET_BERRY_CREAM_PIE, 1)
        .pattern("W W")
        .pattern("BAS")
        .pattern("DDD")
        .input('A', Items.SUGAR)
        .input('B', Items.SWEET_BERRIES)
        .input('D', ModItems.DOUGH)
        .input('S', ModItems.STRAWBERRIES)
        .input('W', ModItems.WHIPPED_CREAM)
        .criterion(hasItem(Items.SUGAR), conditionsFromItem(Items.SUGAR))
        .criterion(hasItem(Items.SWEET_BERRIES), conditionsFromItem(Items.SWEET_BERRIES))
        .criterion(hasItem(Items.WHEAT), conditionsFromItem(Items.WHEAT))
        .criterion(hasItem(ModItems.STRAWBERRIES), conditionsFromItem(ModItems.STRAWBERRIES))
        .criterion(hasItem(ModItems.WHIPPED_CREAM), conditionsFromItem(ModItems.WHIPPED_CREAM))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.SWEET_BERRY_CREAM_PIE)));

    //Ingredients
    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.APPLE_CIDER, 1)
        .input(Items.APPLE)
        .input(Items.APPLE)
        .input(Items.APPLE)
        .input(Items.APPLE)
        .criterion(hasItem(Items.APPLE), conditionsFromItem(Items.APPLE))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.APPLE_CIDER)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CELERY_SEEDS, 1)
        .input(ModItems.CELERY)
        .criterion(hasItem(ModItems.CELERY), conditionsFromItem(ModItems.CELERY))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CELERY_SEEDS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_APPLES, 1)
        .input(Items.APPLE)
        .criterion(hasItem(Items.APPLE), conditionsFromItem(ModItems.CHOPPED_APPLES))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_APPLES)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_BEEF, 1)
        .input(Items.BEEF)
        .criterion(hasItem(Items.BEEF), conditionsFromItem(Items.BEEF))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_BEEF)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_BEETROOT, 1)
        .input(Items.BEETROOT)
        .criterion(hasItem(Items.BEETROOT), conditionsFromItem(Items.BEETROOT))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_BEETROOT)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_BREAD, 1)
        .input(Items.BREAD)
        .criterion(hasItem(Items.BREAD), conditionsFromItem(Items.BREAD))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_BREAD)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_CARROTS, 1)
        .input(Items.CARROT)
        .criterion(hasItem(Items.CARROT), conditionsFromItem(Items.CARROT))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_CARROTS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_CELERY, 1)
        .input(ModItems.CELERY)
        .criterion(hasItem(ModItems.CELERY), conditionsFromItem(ModItems.CELERY))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_CELERY)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_CHICKEN, 1)
        .input(Items.CHICKEN)
        .criterion(hasItem(Items.CHICKEN), conditionsFromItem(Items.CHICKEN))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_CHICKEN)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_COD, 1)
        .input(Items.COD)
        .criterion(hasItem(Items.COD), conditionsFromItem(Items.COD))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_COD)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_GARLIC, 1)
        .input(ModItems.GARLIC)
        .criterion(hasItem(ModItems.GARLIC), conditionsFromItem(ModItems.GARLIC))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_GARLIC)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_LETTUCE, 1)
        .input(ModItems.LETTUCE)
        .criterion(hasItem(ModItems.LETTUCE), conditionsFromItem(ModItems.LETTUCE))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_LETTUCE)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_MUTTON, 1)
        .input(Items.MUTTON)
        .criterion(hasItem(Items.MUTTON), conditionsFromItem(Items.MUTTON))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_MUTTON)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_ONIONS, 1)
        .input(ModItems.ONION)
        .criterion(hasItem(ModItems.ONION), conditionsFromItem(ModItems.ONION))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_ONIONS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_PARSNIPS, 1)
        .input(ModItems.PARSNIP)
        .criterion(hasItem(ModItems.PARSNIP), conditionsFromItem(ModItems.PARSNIP))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_PARSNIPS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_PORKCHOP, 1)
        .input(Items.PORKCHOP)
        .criterion(hasItem(Items.PORKCHOP), conditionsFromItem(Items.PORKCHOP))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_PORKCHOP)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_POTATOES, 1)
        .input(Items.POTATO)
        .criterion(hasItem(Items.POTATO), conditionsFromItem(Items.POTATO))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_POTATOES)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_SALMON, 1)
        .input(Items.SALMON)
        .criterion(hasItem(Items.SALMON), conditionsFromItem(Items.SALMON))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_SALMON)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CHOPPED_TOMATOES, 1)
        .input(ModItems.TOMATO)
        .criterion(hasItem(ModItems.TOMATO), conditionsFromItem(ModItems.TOMATO))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.CHOPPED_TOMATOES)));

    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.DOUGH, 1)
        .pattern("FFF")
        .input('F', ModItems.FLOUR)
        .criterion(hasItem(ModItems.FLOUR), conditionsFromItem(ModItems.FLOUR))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.DOUGH)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.FLOUR, 1)
        .input(Items.WHEAT)
        .criterion(hasItem(Items.WHEAT), conditionsFromItem(Items.WHEAT))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.FLOUR)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.HOT_PEPPER_SEEDS, 1)
        .input(ModItems.HOT_PEPPER)
        .criterion(hasItem(ModItems.HOT_PEPPER), conditionsFromItem(ModItems.HOT_PEPPER))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.HOT_PEPPER_SEEDS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.LETTUCE_SEEDS, 1)
        .input(ModItems.LETTUCE)
        .criterion(hasItem(ModItems.LETTUCE), conditionsFromItem(ModItems.LETTUCE))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.LETTUCE_SEEDS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.MASHED_POTATOES, 1)
        .input(ModItems.CHOPPED_POTATOES)
        .input(ModItems.CHOPPED_POTATOES)
        .input(ModItems.CHOPPED_POTATOES)
        .input(ModItems.CHOPPED_POTATOES)
        .criterion(hasItem(ModItems.CHOPPED_POTATOES), conditionsFromItem(ModItems.CHOPPED_POTATOES))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.MASHED_POTATOES)));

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

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.HOT_PEPPER_SLICED, 1)
        .input(ModItems.HOT_PEPPER)
        .criterion(hasItem(ModItems.HOT_PEPPER), conditionsFromItem(ModItems.HOT_PEPPER))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.HOT_PEPPER_SLICED)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.STRAWBERRIES_SLICED, 1)
        .input(ModItems.STRAWBERRIES)
        .criterion(hasItem(ModItems.STRAWBERRIES), conditionsFromItem(ModItems.STRAWBERRIES))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.STRAWBERRIES_SLICED)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.STRAWBERRY_SEEDS, 1)
        .input(ModItems.STRAWBERRIES)
        .criterion(hasItem(ModItems.STRAWBERRIES), conditionsFromItem(ModItems.STRAWBERRIES))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.STRAWBERRY_SEEDS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.SUNFLOWER_KERNELS, 1)
        .input(ModItems.SUNFLOWER_SEEDS)
        .criterion(hasItem(ModItems.SUNFLOWER_SEEDS), conditionsFromItem(ModItems.SUNFLOWER_SEEDS))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.SUNFLOWER_KERNELS)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.TOMATO_PASTE, 1)
        .input(ModItems.TOMATO)
        .input(ModItems.TOMATO)
        .input(ModItems.TOMATO)
        .criterion(hasItem(ModItems.TOMATO), conditionsFromItem(ModItems.TOMATO))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.TOMATO_PASTE)));

    ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.TOMATO_SEEDS, 1)
        .input(ModItems.TOMATO)
        .criterion(hasItem(ModItems.TOMATO), conditionsFromItem(ModItems.TOMATO))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.TOMATO_SEEDS)));

    ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.WHIPPED_CREAM, 1)
        .pattern(" S ")
        .pattern("MMM")
        .input('S', Items.SUGAR)
        .input('M', Items.MILK_BUCKET)
        .criterion(hasItem(Items.MILK_BUCKET), conditionsFromItem(Items.MILK_BUCKET))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.WHIPPED_CREAM)));
  }
}
