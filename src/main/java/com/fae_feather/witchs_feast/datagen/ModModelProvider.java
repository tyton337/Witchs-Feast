package com.fae_feather.witchs_feast.datagen;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.block.ModBlockGroups;
import com.fae_feather.witchs_feast.block.ModBlocks;
import com.fae_feather.witchs_feast.block.custom.*;
import com.fae_feather.witchs_feast.item.ModItems;
import com.fae_feather.witchs_feast.util.HerbUtil;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.data.client.*;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.IntFunction;

public class ModModelProvider extends FabricModelProvider {
  static final List<Item> MEALS = List.of(
      ModItems.APPLE_CIDER_PORK_ROAST, ModItems.FAIRY_SALAD, ModItems.HEARTY_LAMB_STEW, ModItems.HOT_DRAGON_PIE,
      ModItems.ROYAL_BOUNTY, ModItems.RABBIT_POT_PIE, ModItems.ROASTED_STUFFED_CHICKEN, ModItems.SAVORY_HAND_PIE,
      ModItems.SEAFOOD_SALAD, ModItems.SWEET_BERRY_CREAM_PIE);

  private static final List<Item> INGREDIENTS = List.of(
      ModItems.APPLE_CIDER, ModItems.CELERY, ModItems.CHOPPED_APPLES, ModItems.CHOPPED_BEEF,
      ModItems.CHOPPED_BEETROOT, ModItems.CHOPPED_BREAD, ModItems.CHOPPED_CARROTS, ModItems.CHOPPED_CELERY,
      ModItems.CHOPPED_CHICKEN, ModItems.CHOPPED_COD, ModItems.CHOPPED_GARLIC, ModItems.CHOPPED_LETTUCE,
      ModItems.CHOPPED_MUTTON, ModItems.CHOPPED_ONIONS, ModItems.CHOPPED_PARSNIPS, ModItems.CHOPPED_PORKCHOP,
      ModItems.CHOPPED_POTATOES, ModItems.CHOPPED_RABBIT, ModItems.CHOPPED_SALMON, ModItems.CHOPPED_TOMATOES,
      ModItems.DOUGH, ModItems.FLOUR, ModItems.GARLIC, ModItems.GARLIC_CLOVE_ROASTED, ModItems.LETTUCE,
      ModItems.MASHED_POTATOES,
      ModItems.ONION, ModItems.HOT_PEPPER, ModItems.HOT_PEPPER_SLICED,
      ModItems.PUMPKIN_SEEDS_ROASTED, ModItems.STRAWBERRIES, ModItems.STRAWBERRIES_SLICED,
      ModItems.SUNFLOWER_KERNELS, ModItems.SUNFLOWER_KERNELS_ROASTED, ModItems.SUNFLOWER_SEEDS,
      ModItems.SQUID_TENTACLE, ModItems.TOMATO, ModItems.TOMATO_PASTE, ModItems.WHIPPED_CREAM);

  private static final List<Item> KNIVES = List.of(
      ModItems.WOOD_KNIFE, ModItems.STONE_KNIFE, ModItems.COPPER_KNIFE, ModItems.IRON_KNIFE,
      ModItems.GOLDEN_KNIFE, ModItems.DIAMOND_KNIFE, ModItems.NETHERITE_KNIFE);

  private static final TextureKey CUTTING_BOARD_WOOD = TextureKey.of("0");
  private static final Model CUTTING_BOARD = template("cutting_board_template",
      CUTTING_BOARD_WOOD, TextureKey.PARTICLE);

  private static final TextureKey DRYING_RACK_FINISH = TextureKey.of("2");
  private static final Model DRYING_RACK = template("drying_rack_template", DRYING_RACK_FINISH);

  private static final TextureKey SPICE_RACK_WOOD = TextureKey.of("7");
  private static final TextureKey SPICE_RACK_FINISH = TextureKey.of("5");
  private static final Model SPICE_RACK = template("spice_rack_template",
      SPICE_RACK_WOOD, SPICE_RACK_FINISH, TextureKey.PARTICLE);

  private static final TextureKey MORTAR_STONE = TextureKey.of("0");
  private static final Model MORTAR = template("mortar_template", MORTAR_STONE, TextureKey.PARTICLE);
  private static final Map<String, Identifier> MORTAR_TEXTURES = Map.ofEntries(
      Map.entry("andesite", vanillaBlock("polished_andesite")),
      Map.entry("basalt", vanillaBlock("basalt_side")),
      Map.entry("blackstone", vanillaBlock("polished_blackstone")),
      Map.entry("dark_prismarine", vanillaBlock("dark_prismarine")),
      Map.entry("deepslate", vanillaBlock("polished_deepslate")),
      Map.entry("diorite", vanillaBlock("polished_diorite")),
      Map.entry("endstone", vanillaBlock("end_stone")),
      Map.entry("granite", vanillaBlock("polished_granite")),
      Map.entry("obsidian", vanillaBlock("obsidian")),
      Map.entry("prismarine", vanillaBlock("prismarine")),
      Map.entry("quartz", vanillaBlock("quartz_block_top")),
      Map.entry("stone", vanillaBlock("stone")),
      Map.entry("tuff", vanillaBlock("tuff")));

  private static final TextureKey BOWL_OUTSIDE = TextureKey.of("0");
  private static final TextureKey BOWL_INSIDE = TextureKey.of("1");
  private static final Model MIXING_BOWL = template("mixing_bowl_template",
      BOWL_OUTSIDE, BOWL_INSIDE, TextureKey.PARTICLE);

  private static final TextureKey RANGE_BRICK_1 = TextureKey.of("0");
  private static final TextureKey RANGE_BRICK_2 = TextureKey.of("3");
  private static final TextureKey RANGE_BRICK_3 = TextureKey.of("4");
  private static final Model COOKING_RANGE = template("cooking_range_template",
      RANGE_BRICK_1, RANGE_BRICK_2, RANGE_BRICK_3, TextureKey.PARTICLE);

  private static final Model TALL_CROP = template("tall_crop", TextureKey.CROP);
  private static final Model SPRAWLING_CROP = template("sprawling_crop_template", TextureKey.CROP);
  private static final Model TALL_CROSS = template("tall_cross_template", TextureKey.CROP);
  private static final Model MEDIUM_CROSS = template("medium_cross_template", TextureKey.CROP);
  private static final Model WIDE_CROSS = template("wide_cross_template", TextureKey.CROP);

  private static final Map<Block, Model> HERB_SHAPES = Map.of(
      ModBlocks.FAIRYBLOSSOM, TALL_CROSS,
      ModBlocks.RIMESTAR, TALL_CROSS,
      ModBlocks.CRYSTAL_CLUSTER, TALL_CROSS,
      ModBlocks.WITCHES_TONGUE, TALL_CROSS,
      ModBlocks.CORPSE_GRACE, TALL_CROSS,
      ModBlocks.SIRENS_LURE, MEDIUM_CROSS,
      ModBlocks.NETHERTHORN, WIDE_CROSS,
      ModBlocks.CLOUDTOP_HEDGE, WIDE_CROSS);

  private static final Map<Block, Identifier> UNDERWATER_ANIMATED_TEXTURES = Map.of(
      ModBlocks.SIRENS_LURE, modBlock("sirens_lure_animation"));

  public ModModelProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
    blockStateModelGenerator.registerCrop(ModBlocks.CELERY_CROP, CeleryCropBlock.AGE, 0, 1, 2, 3, 4, 5, 6, 7);
    blockStateModelGenerator.registerCrop(ModBlocks.GARLIC_CROP, GarlicCropBlock.AGE, 0, 1, 2, 3, 4, 5, 6, 7);
    blockStateModelGenerator.registerCrop(ModBlocks.HOT_PEPPER_CROP, HotPepperCropBlock.AGE, 0, 1, 2, 3, 4, 5, 6, 7);
    blockStateModelGenerator.registerCrop(ModBlocks.PARSNIP_CROP, ParsnipCropBlock.AGE, 0, 0, 1, 1, 2, 2, 3, 3);
    blockStateModelGenerator.registerCrop(ModBlocks.STRAWBERRY_CROP, StrawberryCropBlock.AGE, 0, 1, 2, 3, 4, 5, 6, 7);
    registerStagedCrop(blockStateModelGenerator, ModBlocks.LETTUCE_CROP, LettuceCropBlock.AGE,
        stage -> stage == 5 ? SPRAWLING_CROP : Models.CROP, 0, 1, 1, 2, 2, 3, 4, 5);
    registerStagedCrop(blockStateModelGenerator, ModBlocks.ONION_CROP, OnionCropBlock.AGE,
        stage -> stage >= 4 && stage <= 6 ? TALL_CROP : Models.CROP, 0, 1, 2, 3, 4, 5, 6, 7);
    registerStagedCrop(blockStateModelGenerator, ModBlocks.TOMATO_CROP, TomatoCropBlock.AGE,
        stage -> stage >= 3 ? TALL_CROP : Models.CROP, 0, 1, 2, 3, 4, 5, 6, 7, 8);


    for (Block board : ModBlockGroups.CUTTING_BOARDS) registerCuttingBoard(blockStateModelGenerator, board);
    for (Block bowl : ModBlockGroups.MIXING_BOWLS) registerMixingBowl(blockStateModelGenerator, bowl);

    for (Block mortar : ModBlockGroups.MORTARS) registerMortar(blockStateModelGenerator, mortar);

    for (Block range : ModBlockGroups.COOKING_RANGES) registerCookingRange(blockStateModelGenerator, range);

    registerCookingPot(blockStateModelGenerator);

    for (int wood = 0; wood < ModBlocks.SPICE_RACK_WOODS.length; wood++) {
      for (int finish = 0; finish < ModBlocks.SPICE_RACK_FINISHES.length; finish++) {
        registerSpiceRack(blockStateModelGenerator, ModBlocks.SPICE_RACKS_BY_WOOD[wood][finish],
            ModBlocks.SPICE_RACK_WOODS[wood], ModBlocks.SPICE_RACK_FINISHES[finish]);
      }
    }

    for (int i = 0; i < ModBlockGroups.DRYING_RACKS.size(); i++) {
      registerDryingRack(blockStateModelGenerator, ModBlockGroups.DRYING_RACKS.get(i),
          ModBlockGroups.DRYING_RACK_FINISHES.get(i));
    }

    for (ModBlockGroups.PlantPair pair : ModBlockGroups.POTTED_PLANTS) {
      registerHerb(blockStateModelGenerator, pair.plant());
      Identifier model = Models.FLOWER_POT_CROSS.upload(pair.potted(), TextureMap.plant(pair.plant()),
          blockStateModelGenerator.modelCollector);
      blockStateModelGenerator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(pair.potted(), model));
    }
  }

  private static void registerHerb(BlockStateModelGenerator g, Block herb) {
    Model shape = HERB_SHAPES.get(herb);
    Identifier model = uploadHerbModel(g, herb, shape, "", TextureMap.getId(herb));
    Identifier underwaterTexture = UNDERWATER_ANIMATED_TEXTURES.get(herb);
    if (underwaterTexture == null) {
      g.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(herb, model));
    } else {
      Identifier underwater = uploadHerbModel(g, herb, shape, "_underwater", underwaterTexture);
      g.blockStateCollector.accept(VariantsBlockStateSupplier.create(herb).coordinate(
          BlockStateModelGenerator.createBooleanModelMap(Properties.WATERLOGGED, underwater, model)));
    }
    g.registerItemModel(herb);
  }

  private static void registerStagedCrop(BlockStateModelGenerator g, Block crop, IntProperty age,
                                         IntFunction<Model> shapeForStage, int... stages) {
    if (stages.length != age.getValues().size()) {
      throw new IllegalArgumentException(crop + ": " + stages.length + " stages for " + age.getValues().size() + " " +
          "ages");
    }
    Map<Integer, Identifier> models = new HashMap<>();
    g.blockStateCollector.accept(VariantsBlockStateSupplier.create(crop).coordinate(
        BlockStateVariantMap.create(age).register(a -> {
          int stage = stages[a];
          Identifier model = models.computeIfAbsent(stage, s ->
              g.createSubModel(crop, "_stage" + s, shapeForStage.apply(s), TextureMap::crop));
          return BlockStateVariant.create().put(VariantSettings.MODEL, model);
        })));
  }

  private static Identifier uploadHerbModel(BlockStateModelGenerator g, Block herb, Model shape, String suffix,
                                            Identifier texture) {
    Identifier id = ModelIds.getBlockSubModelId(herb, suffix);
    return shape == null
        ? Models.CROSS.upload(id, TextureMap.cross(texture), g.modelCollector)
        : shape.upload(id, TextureMap.crop(texture), g.modelCollector);
  }

  private static void registerCuttingBoard(BlockStateModelGenerator g, Block block) {
    String wood = variantName(block, "_cutting_board");
    Identifier texture = vanillaBlock(switch (wood) {
      case "bamboo" -> "stripped_bamboo_block";
      case "crimson", "warped" -> "stripped_" + wood + "_stem";
      default -> "stripped_" + wood + "_log";
    });
    Identifier model = CUTTING_BOARD.upload(block, new TextureMap()
        .put(CUTTING_BOARD_WOOD, texture)
        .put(TextureKey.PARTICLE, texture), g.modelCollector);
    registerHorizontal(g, block, model, StationBlock.FACING);
  }

  private static Model template(String name, TextureKey... keys) {
    return new Model(Optional.of(new Identifier(WitchsFeast.MOD_ID, "block/" + name)), Optional.empty(), keys);
  }

  private static Identifier modBlock(String texture) {
    return new Identifier(WitchsFeast.MOD_ID, "block/" + texture);
  }

  private static Identifier vanillaBlock(String texture) {
    return new Identifier("minecraft", "block/" + texture);
  }

  private static String variantName(Block block, String suffix) {
    String path = Registries.BLOCK.getId(block).getPath();
    if (!path.endsWith(suffix)) throw new IllegalStateException(path + " does not end with " + suffix);
    return path.substring(0, path.length() - suffix.length());
  }

  private static void registerMortar(BlockStateModelGenerator g, Block block) {
    String stone = variantName(block, "_mortar");
    Identifier texture = MORTAR_TEXTURES.get(stone);
    if (texture == null) throw new IllegalStateException("No mortar texture for " + stone);
    Identifier model = MORTAR.upload(block, new TextureMap()
        .put(MORTAR_STONE, texture)
        .put(TextureKey.PARTICLE, texture), g.modelCollector);
    g.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(block, model));
    g.registerParentedItemModel(block, model);
  }

  private static void registerMixingBowl(BlockStateModelGenerator g, Block block) {
    String color = variantName(block, "_mixing_bowl");
    Identifier outside = modBlock(color.equals("clay") ? "fired_clay_texture" : color + "_glaze");
    Identifier inside = color.equals("clay") ? outside : modBlock("white_glaze");
    Identifier model = MIXING_BOWL.upload(block, new TextureMap()
        .put(BOWL_OUTSIDE, outside)
        .put(BOWL_INSIDE, inside)
        .put(TextureKey.PARTICLE, outside), g.modelCollector);
    registerHorizontal(g, block, model, StationBlock.FACING);
  }

  private static void registerCookingRange(BlockStateModelGenerator g, Block block) {
    String brick = variantName(block, "_cooking_range");
    Identifier brick1 = modBlock(brick + "_cooking_range_1");
    Identifier modelId = COOKING_RANGE.upload(block, new TextureMap()
        .put(RANGE_BRICK_1, brick1)
        .put(RANGE_BRICK_2, modBlock(brick + "_cooking_range_2"))
        .put(RANGE_BRICK_3, modBlock(brick + "_cooking_range_3"))
        .put(TextureKey.PARTICLE, brick1), g.modelCollector);
    g.blockStateCollector.accept(VariantsBlockStateSupplier.create(block)
        .coordinate(BlockStateVariantMap.create(CookingRangeBlock.FACING, CookingRangeBlock.LIT)
            .register((facing, lit) -> BlockStateVariant.create()
                .put(VariantSettings.MODEL, modelId)
                .put(VariantSettings.Y, rotationFor(facing)))));
    g.registerParentedItemModel(block, modelId);
  }

  private static void registerDryingRack(BlockStateModelGenerator g, Block block, String finish) {
    TextureMap textures = new TextureMap()
        .put(DRYING_RACK_FINISH, modBlock("drying_rack_texture_" + finish));
    Identifier model = DRYING_RACK.upload(block, textures, g.modelCollector);
    registerHorizontal(g, block, model, DryingHerbsBlock.FACING);
  }

  private static void registerHorizontal(BlockStateModelGenerator g, Block block, Identifier model,
                                         DirectionProperty facingProperty) {
    g.blockStateCollector.accept(VariantsBlockStateSupplier.create(block)
        .coordinate(BlockStateVariantMap.create(facingProperty)
            .register(facing -> BlockStateVariant.create()
                .put(VariantSettings.MODEL, model)
                .put(VariantSettings.Y, rotationFor(facing)))));
    g.registerParentedItemModel(block, model);
  }

  private static void registerSpiceRack(BlockStateModelGenerator g, Block block, String wood, String finish) {
    Identifier boards = modBlock("boards_" + wood);
    TextureMap textures = new TextureMap()
        .put(SPICE_RACK_WOOD, boards)
        .put(SPICE_RACK_FINISH, modBlock("drying_rack_" + finish))
        .put(TextureKey.PARTICLE, boards);
    Identifier model = SPICE_RACK.upload(block, textures, g.modelCollector);
    registerHorizontal(g, block, model, SpiceRackBlock.FACING);
  }

  private static void registerCookingPot(BlockStateModelGenerator g) {
    Identifier emptyPot = new Identifier(WitchsFeast.MOD_ID, "block/cooking_pot");
    Identifier fullPot = new Identifier(WitchsFeast.MOD_ID, "block/cooking_pot_full");
    Identifier stirringPot = new Identifier(WitchsFeast.MOD_ID, "block/cooking_pot_stirring");

    g.blockStateCollector.accept(
        VariantsBlockStateSupplier.create(ModBlocks.COOKING_POT)
            .coordinate(BlockStateVariantMap.create(
                    CookingPotBlock.FACING, CookingPotBlock.HAS_OUTPUT,
                    CookingPotBlock.LIT, CookingPotBlock.IS_STIRRING)
                .register((facing, hasOutput, lit, isStirring) -> BlockStateVariant.create()
                    .put(VariantSettings.MODEL, isStirring ? stirringPot : hasOutput ? fullPot : emptyPot)
                    .put(VariantSettings.Y, rotationFor(facing)))));
  }

  private static VariantSettings.Rotation rotationFor(Direction facing) {
    return switch (facing) {
      case EAST -> VariantSettings.Rotation.R90;
      case SOUTH -> VariantSettings.Rotation.R180;
      case WEST -> VariantSettings.Rotation.R270;
      default -> VariantSettings.Rotation.R0;
    };
  }

  @Override
  public void generateItemModels(ItemModelGenerator itemModelGenerator) {
    MEALS.forEach(item -> itemModelGenerator.register(item, Models.GENERATED));
    INGREDIENTS.forEach(item -> itemModelGenerator.register(item, Models.GENERATED));
    KNIVES.forEach(item -> itemModelGenerator.register(item, Models.GENERATED));
    for (Item armor : List.of(ModItems.WITCH_HAT, ModItems.WITCH_ROBE, ModItems.WITCH_TROUSERS, ModItems.WITCH_BOOTS)) {
      itemModelGenerator.registerArmor((ArmorItem) armor);
    }

    HerbUtil.DRIED_HERBS.values().forEach(item -> itemModelGenerator.register(item, Models.GENERATED));
    HerbUtil.GROUND_HERBS.values().forEach(item -> itemModelGenerator.register(item, Models.GENERATED));
    HerbUtil.HERBS.forEach(herb -> {
      Identifier dryingId = HerbUtil.dryingModelId(herb);
      Models.GENERATED.upload(dryingId, TextureMap.layer0(dryingId), itemModelGenerator.writer);
    });

    ModItems.HERB_MEAL_VARIANTS.values().forEach(item -> {
      Identifier variantModelId = ModelIds.getItemModelId(item);
      Identifier baseTextureId = new Identifier(WitchsFeast.MOD_ID, "item/" + DatagenNames.slug(item.meal));
      Models.GENERATED.upload(variantModelId, TextureMap.layer0(baseTextureId), itemModelGenerator.writer);
    });

    itemModelGenerator.register(ModItems.LETTUCE_SEEDS, Models.GENERATED);
    itemModelGenerator.register(ModItems.TOMATO_SEEDS, Models.GENERATED);
    itemModelGenerator.register(ModItems.ONION_SEEDS, Models.GENERATED);
  }
}
