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
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

import java.util.List;
import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {
  private static final List<Item> MEALS = List.of(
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

  private static final TextureKey DRYING_RACK_FINISH = TextureKey.of("1");
  private static final Model DRYING_RACK = new Model(
      Optional.of(new Identifier(WitchsFeast.MOD_ID, "block/drying_herbs_template")), Optional.empty(),
      DRYING_RACK_FINISH);
  private static final TextureKey SPICE_RACK_WOOD = TextureKey.of("7");
  private static final TextureKey SPICE_RACK_FINISH = TextureKey.of("5");
  private static final Model SPICE_RACK = new Model(
      Optional.of(new Identifier(WitchsFeast.MOD_ID, "block/spice_rack_template")), Optional.empty(),
      SPICE_RACK_WOOD, SPICE_RACK_FINISH, TextureKey.PARTICLE);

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


    for (Block block : ModBlockGroups.CUTTING_BOARDS) registerRotatedWithItem(blockStateModelGenerator, block);
    for (Block block : ModBlockGroups.MIXING_BOWLS) registerRotatedWithItem(blockStateModelGenerator, block);

    for (Block mortar : ModBlockGroups.MORTARS) {
      blockStateModelGenerator.registerSimpleState(mortar);
      blockStateModelGenerator.registerParentedItemModel(mortar, ModelIds.getBlockModelId(mortar));
    }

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
      Identifier model = Models.FLOWER_POT_CROSS.upload(pair.potted(), TextureMap.plant(pair.plant()),
          blockStateModelGenerator.modelCollector);
      blockStateModelGenerator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(pair.potted(), model));
    }
  }

  private static void registerRotatedWithItem(BlockStateModelGenerator g, Block block) {
    g.registerNorthDefaultHorizontalRotation(block);
    g.registerParentedItemModel(block, ModelIds.getBlockModelId(block));
  }

  private static void registerCookingRange(BlockStateModelGenerator g, Block block) {
    Identifier modelId = ModelIds.getBlockModelId(block);
    g.blockStateCollector.accept(VariantsBlockStateSupplier.create(block)
        .coordinate(BlockStateVariantMap.create(CookingRangeBlock.FACING, CookingRangeBlock.LIT)
            .register((facing, lit) -> BlockStateVariant.create()
                .put(VariantSettings.MODEL, modelId)
                .put(VariantSettings.Y, rotationFor(facing)))));
    g.registerParentedItemModel(block, modelId);
  }

  private static void registerDryingRack(BlockStateModelGenerator g, Block block, String finish) {
    TextureMap textures = new TextureMap()
        .put(DRYING_RACK_FINISH, new Identifier(WitchsFeast.MOD_ID, "block/drying_rack_" + finish));
    Identifier model = DRYING_RACK.upload(block, textures, g.modelCollector);
    g.blockStateCollector.accept(VariantsBlockStateSupplier.create(block)
        .coordinate(BlockStateVariantMap.create(DryingHerbsBlock.FACING)
            .register(facing -> BlockStateVariant.create()
                .put(VariantSettings.MODEL, model)
                .put(VariantSettings.Y, rotationFor(facing)))));
    g.registerParentedItemModel(block, model);
  }

  private static void registerSpiceRack(BlockStateModelGenerator g, Block block, String wood, String finish) {
    Identifier boards = new Identifier(WitchsFeast.MOD_ID, "block/boards_" + wood);
    TextureMap textures = new TextureMap()
        .put(SPICE_RACK_WOOD, boards)
        .put(SPICE_RACK_FINISH, new Identifier(WitchsFeast.MOD_ID, "block/spice_rack_" + finish))
        .put(TextureKey.PARTICLE, boards);
    Identifier model = SPICE_RACK.upload(block, textures, g.modelCollector);
    g.blockStateCollector.accept(VariantsBlockStateSupplier.create(block)
        .coordinate(BlockStateVariantMap.create(SpiceRackBlock.FACING)
            .register(facing -> BlockStateVariant.create()
                .put(VariantSettings.MODEL, model)
                .put(VariantSettings.Y, rotationFor(facing)))));
    g.registerParentedItemModel(block, model);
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