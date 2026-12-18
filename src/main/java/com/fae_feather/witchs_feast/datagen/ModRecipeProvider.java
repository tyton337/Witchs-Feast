package com.fae_feather.witchs_feast.datagen;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.block.ModBlockGroups;
import com.fae_feather.witchs_feast.block.ModBlocks;
import com.fae_feather.witchs_feast.item.ModItems;
import com.fae_feather.witchs_feast.recipe.ModRecipes;
import com.fae_feather.witchs_feast.util.CookingRecipeUtil;
import com.fae_feather.witchs_feast.util.HerbUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Block;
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
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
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
    addWitchsRaimentsRecipes(exporter);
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
    addMortarBlockRecipes(exporter);
    addCuttingBoardBlockRecipes(exporter);
    addCookingRangeBlockRecipes(exporter);
    addCookingPotBlockRecipe(exporter);
    addMixingBowlBlockRecipes(exporter);
    addDryingRackRecipe(exporter);
    addSpiceRackRecipes(exporter);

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
    for (String herb : HerbUtil.HERBS) {
      addStationRecipe(exporter, Station.GRINDING, HerbUtil.GROUND_HERBS.get(herb), null,
          List.of(HerbUtil.DRIED_HERBS.get(herb)));
    }
  }

  private void addMixingBowlBlockRecipes(Consumer<RecipeJsonProvider> exporter) {
    for (Block bowl : ModBlockGroups.MIXING_BOWLS) {
      String color = Registries.BLOCK.getId(bowl).getPath().replace("_mixing_bowl", "");
      ShapedRecipeJsonBuilder builder = ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, bowl)
          .input('B', Items.BRICK)
          .group("mixing_bowl")
          .criterion(hasItem(Items.BRICK), conditionsFromItem(Items.BRICK));
      if (color.equals("clay")) {
        builder.pattern("B B").pattern("B B").pattern(" B ");
      } else {
        Item dye = Registries.ITEM.get(new Identifier(color + "_dye"));
        if (dye == Items.AIR) throw new IllegalStateException("No dye for " + bowl);
        builder.pattern("B B").pattern("BDB").pattern(" B ").input('D', dye);
      }
      builder.offerTo(exporter, new Identifier(WitchsFeast.MOD_ID, Registries.BLOCK.getId(bowl).getPath()));
    }
  }

  private static final Map<Block, Item> COOKING_RANGE_MATERIALS = Map.of(
      ModBlocks.BLACK_BRICK_COOKING_RANGE, Items.CHISELED_POLISHED_BLACKSTONE,
      ModBlocks.RED_BRICK_COOKING_RANGE, Items.CHISELED_RED_SANDSTONE,
      ModBlocks.SAND_BRICK_COOKING_RANGE, Items.CHISELED_SANDSTONE,
      ModBlocks.STONE_BRICK_COOKING_RANGE, Items.CHISELED_STONE_BRICKS,
      ModBlocks.WHITE_BRICK_COOKING_RANGE, Items.CHISELED_QUARTZ_BLOCK);

  private void addCookingRangeBlockRecipes(Consumer<RecipeJsonProvider> exporter) {
    for (Block range : ModBlockGroups.COOKING_RANGES) {
      Item material = COOKING_RANGE_MATERIALS.get(range);
      ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, range)
          .pattern("III")
          .pattern("BFB")
          .pattern("BBB")
          .input('I', Items.IRON_INGOT)
          .input('F', Items.FURNACE)
          .input('B', material)
          .group("cooking_range")
          .criterion(hasItem(Items.FURNACE), conditionsFromItem(Items.FURNACE))
          .offerTo(exporter, new Identifier(WitchsFeast.MOD_ID, Registries.BLOCK.getId(range).getPath()));
    }
  }

  private void addWitchsRaimentsRecipes(Consumer<RecipeJsonProvider> exporter) {
    for (DyeColor color : DyeColor.values()) {
      Item wool = Registries.ITEM.get(new Identifier(color.getName() + "_wool"));
      if (wool == Items.AIR) throw new IllegalStateException("No wool for " + color);
      addWoolArmorRecipe(exporter, ModItems.WITCH_HATS.get(color), wool, "witch_hat", "WWW", "W W");
      addWoolArmorRecipe(exporter, ModItems.WITCH_ROBES.get(color), wool, "witch_robe", "W W", "WWW", "WWW");
      addWoolArmorRecipe(exporter, ModItems.WITCH_TROUSERS.get(color), wool, "witch_trousers", "WWW", "W W", "W W");
      addWoolArmorRecipe(exporter, ModItems.WITCH_BOOTS.get(color), wool, "witch_boots", "W W", "W W");
    }
  }

  private void addWoolArmorRecipe(Consumer<RecipeJsonProvider> exporter, Item armor, Item wool, String group,
                                  String... pattern) {
    ShapedRecipeJsonBuilder builder = ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, armor);
    for (String row : pattern) builder.pattern(row);
    builder.input('W', wool)
        .group(group)
        .criterion(hasItem(wool), conditionsFromItem(wool))
        .offerTo(exporter, new Identifier(WitchsFeast.MOD_ID, Registries.ITEM.getId(armor).getPath()));
  }

  private void addCookingPotBlockRecipe(Consumer<RecipeJsonProvider> exporter) {
    ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModBlocks.COOKING_POT)
        .pattern("I I")
        .pattern("I I")
        .pattern(" I ")
        .input('I', Items.IRON_INGOT)
        .criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
        .offerTo(exporter, new Identifier(WitchsFeast.MOD_ID, "cooking_pot"));
  }

  private void addCuttingBoardBlockRecipes(Consumer<RecipeJsonProvider> exporter) {
    for (Block board : ModBlockGroups.CUTTING_BOARDS) {
      String wood = Registries.BLOCK.getId(board).getPath().replace("_cutting_board", "");
      Item plate = Registries.ITEM.get(new Identifier(wood + "_pressure_plate"));
      if (plate == Items.AIR) throw new IllegalStateException("No pressure plate for " + board);
      ShapelessRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, board)
          .input(plate)
          .group("cutting_board")
          .criterion(hasItem(plate), conditionsFromItem(plate))
          .offerTo(exporter, new Identifier(WitchsFeast.MOD_ID, Registries.BLOCK.getId(board).getPath()));
    }
  }

  private static final Map<Block, Item> MORTAR_MATERIALS = Map.ofEntries(
      Map.entry(ModBlocks.ANDESITE_MORTAR, Items.ANDESITE),
      Map.entry(ModBlocks.BASALT_MORTAR, Items.BASALT),
      Map.entry(ModBlocks.BLACKSTONE_MORTAR, Items.BLACKSTONE),
      Map.entry(ModBlocks.DARK_PRISMARINE_MORTAR, Items.DARK_PRISMARINE),
      Map.entry(ModBlocks.DEEPSLATE_MORTAR, Items.COBBLED_DEEPSLATE),
      Map.entry(ModBlocks.DIORITE_MORTAR, Items.DIORITE),
      Map.entry(ModBlocks.ENDSTONE_MORTAR, Items.END_STONE),
      Map.entry(ModBlocks.GRANITE_MORTAR, Items.GRANITE),
      Map.entry(ModBlocks.OBSIDIAN_MORTAR, Items.OBSIDIAN),
      Map.entry(ModBlocks.PRISMARINE_MORTAR, Items.PRISMARINE),
      Map.entry(ModBlocks.QUARTZ_MORTAR, Items.QUARTZ_BLOCK),
      Map.entry(ModBlocks.STONE_MORTAR, Items.STONE),
      Map.entry(ModBlocks.TUFF_MORTAR, Items.TUFF));

  private void addMortarBlockRecipes(Consumer<RecipeJsonProvider> exporter) {
    for (Block mortar : ModBlockGroups.MORTARS) {
      Item material = MORTAR_MATERIALS.get(mortar);
      ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, mortar)
          .pattern("M M")
          .pattern(" M ")
          .input('M', material)
          .group("mortar")
          .criterion(hasItem(material), conditionsFromItem(material))
          .offerTo(exporter, new Identifier(WitchsFeast.MOD_ID, Registries.BLOCK.getId(mortar).getPath()));
    }
  }

  private static final List<Item> RACK_FINISH_MATERIALS = List.of(Items.GOLD_INGOT, Items.IRON_INGOT, Items.CHARCOAL);

  private void addDryingRackRecipe(Consumer<RecipeJsonProvider> exporter) {
    for (int i = 0; i < ModBlockGroups.DRYING_RACKS.size(); i++) {
      Block rack = ModBlockGroups.DRYING_RACKS.get(i);
      Item material = RACK_FINISH_MATERIALS.get(i);
      ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, rack)
          .pattern(" M ")
          .pattern("M M")
          .input('M', material)
          .group("drying_rack")
          .criterion(hasItem(material), conditionsFromItem(material))
          .offerTo(exporter, new Identifier(WitchsFeast.MOD_ID, Registries.BLOCK.getId(rack).getPath()));
    }
  }

  private void addSpiceRackRecipes(Consumer<RecipeJsonProvider> exporter) {
    for (int wood = 0; wood < ModBlocks.SPICE_RACK_WOODS.length; wood++) {
      Block[] racks = ModBlocks.SPICE_RACKS_BY_WOOD[wood];
      Item planks = Registries.ITEM.get(new Identifier(ModBlocks.SPICE_RACK_WOODS[wood] + "_planks"));
      for (int finish = 0; finish < racks.length; finish++) {
        Item material = RACK_FINISH_MATERIALS.get(finish);
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, racks[finish])
            .pattern("PPP")
            .pattern("GGG")
            .pattern("IPI")
            .input('P', planks)
            .input('G', Items.GLASS)
            .input('I', material)
            .group(ModBlocks.SPICE_RACK_WOODS[wood] + "_spice_rack")
            .criterion(hasItem(planks), conditionsFromItem(planks))
            .offerTo(exporter, new Identifier(WitchsFeast.MOD_ID, Registries.BLOCK.getId(racks[finish]).getPath()));
      }
      addRefinishRecipes(exporter, List.of(racks), ModBlocks.SPICE_RACK_WOODS[wood] + "_spice_rack_refinish");
    }
  }

  private void addRefinishRecipes(Consumer<RecipeJsonProvider> exporter, List<Block> racks, String group) {
    for (int i = 0; i < racks.size(); i++) {
      Block target = racks.get(i);
      Item material = RACK_FINISH_MATERIALS.get(i);
      Block[] others = racks.stream().filter(rack -> rack != target).toArray(Block[]::new);
      ShapelessRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, target)
          .input(Ingredient.ofItems(others))
          .input(material)
          .group(group)
          .criterion(hasItem(material), conditionsFromItem(material))
          .offerTo(json -> exporter.accept(withoutUnlock(json)), new Identifier(WitchsFeast.MOD_ID,
              Registries.BLOCK.getId(target).getPath() + "_from_finish"));
    }
  }

  private static RecipeJsonProvider withoutUnlock(RecipeJsonProvider recipe) {
    return new RecipeJsonProvider() {
      @Override
      public void serialize(JsonObject json) {
        recipe.serialize(json);
      }

      @Override
      public Identifier getRecipeId() {
        return recipe.getRecipeId();
      }

      @Override
      public RecipeSerializer<?> getSerializer() {
        return recipe.getSerializer();
      }

      @Override
      public @Nullable JsonObject toAdvancementJson() {
        return null;
      }

      @Override
      public @Nullable Identifier getAdvancementId() {
        return null;
      }
    };
  }

  private void addMeal(Consumer<RecipeJsonProvider> exporter, Station station, String id, Item base) {
    List<List<Item>> slots = CookingRecipeUtil.getRecipeSlots(id);
    writeStationRecipe(exporter, station, base, null, slots);
    for (String herb : HerbUtil.HERBS) {
      String key = DatagenNames.slug(herb);
      writeStationRecipe(exporter, station, herbVariant(id + "_" + key), HerbUtil.GROUND_HERBS.get(herb), slots);
    }
  }

  private void addStationRecipe(Consumer<RecipeJsonProvider> exporter, Station station, Item result,
                                @Nullable Item herb, List<Item> ingredientItems) {
    writeStationRecipe(exporter, station, result, herb, ingredientItems.stream().map(List::of).toList());
  }

  private void writeStationRecipe(Consumer<RecipeJsonProvider> exporter, Station station, Item result,
                                  @Nullable Item herb, List<List<Item>> slots) {
    JsonArray ingredients = new JsonArray();
    if (herb != null) {
      ingredients.add(Ingredient.ofItems(herb).toJson());
    }
    for (List<Item> options : slots) {
      ingredients.add(Ingredient.ofItems(options.toArray(Item[]::new)).toJson());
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