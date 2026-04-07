package com.tyton.witchs_feast.datagen;

import com.tyton.witchs_feast.WitchsFeast;
import com.tyton.witchs_feast.block.ModBlocks;
import com.tyton.witchs_feast.block.custom.*;
import com.tyton.witchs_feast.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.data.client.*;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

public class ModModelProvider extends FabricModelProvider {
  public ModModelProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generateBlockStateModels(BlockStateModelGenerator g) {
    // Crops
    g.registerCrop(ModBlocks.CELERY_CROP,     CeleryCropBlock.AGE,     0,1,2,3,4,5,6,7);
    g.registerCrop(ModBlocks.HOT_PEPPER_CROP, HotPepperCropBlock.AGE,  0,1,2,3,4,5,6,7);
    g.registerCrop(ModBlocks.LETTUCE_CROP,    LettuceCropBlock.AGE,    0,1,1,2,2,3,4,5);
    g.registerCrop(ModBlocks.ONION_CROP,      OnionCropBlock.AGE,      0,1,2,3,4,5,6,7);
    g.registerCrop(ModBlocks.PARSNIP_CROP,    ParsnipCropBlock.AGE,    0,0,1,1,2,2,3,3);
    g.registerCrop(ModBlocks.STRAWBERRY_CROP, StrawberryCropBlock.AGE, 0,1,2,3,4,5,6,7);
    g.registerCrop(ModBlocks.TOMATO_CROP,     TomatoCropBlock.AGE,     0,1,2,3,4,5,6,7,8);

    // Cutting boards
    for (Block board : new Block[]{
        ModBlocks.ACACIA_CUTTING_BOARD, ModBlocks.BAMBOO_CUTTING_BOARD,
        ModBlocks.BIRCH_CUTTING_BOARD,  ModBlocks.CHERRY_CUTTING_BOARD,
        ModBlocks.CRIMSON_CUTTING_BOARD,ModBlocks.DARK_OAK_CUTTING_BOARD,
        ModBlocks.JUNGLE_CUTTING_BOARD, ModBlocks.MANGROVE_CUTTING_BOARD,
        ModBlocks.OAK_CUTTING_BOARD,    ModBlocks.SPRUCE_CUTTING_BOARD,
        ModBlocks.WARPED_CUTTING_BOARD
    }) {
      g.registerNorthDefaultHorizontalRotation(board);
      g.registerParentedItemModel(board, ModelIds.getBlockModelId(board));
    }

    // Mortars
    for (Block mortar : new Block[]{
        ModBlocks.ANDESITE_MORTAR,      ModBlocks.BASALT_MORTAR,
        ModBlocks.BLACKSTONE_MORTAR,    ModBlocks.DARK_PRISMARINE_MORTAR,
        ModBlocks.DEEPSLATE_MORTAR,     ModBlocks.DIORITE_MORTAR,
        ModBlocks.ENDSTONE_MORTAR,      ModBlocks.GRANITE_MORTAR,
        ModBlocks.OBSIDIAN_MORTAR,      ModBlocks.PRISMARINE_MORTAR,
        ModBlocks.QUARTZ_MORTAR,        ModBlocks.STONE_MORTAR,
        ModBlocks.TUFF_MORTAR
    }) {
      g.registerSimpleState(mortar);
      g.registerParentedItemModel(mortar, ModelIds.getBlockModelId(mortar));
    }

    // Cooking ranges
    for (Block range : new Block[]{
        ModBlocks.BLACK_BRICK_COOKING_RANGE, ModBlocks.RED_BRICK_COOKING_RANGE,
        ModBlocks.SAND_BRICK_COOKING_RANGE,  ModBlocks.STONE_BRICK_COOKING_RANGE,
        ModBlocks.WHITE_BRICK_COOKING_RANGE
    }) {
      registerCookingRange(g, range);
    }

    // Cooking pot
    Identifier emptyPot     = new Identifier("witchs_feast", "block/cooking_pot");
    Identifier fullPot      = new Identifier("witchs_feast", "block/cooking_pot_full");
    Identifier stirringPot  = new Identifier("witchs_feast", "block/cooking_pot_stirring");

    g.blockStateCollector.accept(
        VariantsBlockStateSupplier.create(ModBlocks.COOKING_POT)
            .coordinate(BlockStateVariantMap.create(
                    CookingPotBlock.FACING, CookingPotBlock.HAS_OUTPUT,
                    CookingPotBlock.LIT, CookingPotBlock.IS_STIRRING)
                .register((facing, hasOutput, lit, isStirring) -> {
                  Identifier model = isStirring ? stirringPot : hasOutput ? fullPot : emptyPot;
                  VariantSettings.Rotation rotation = switch (facing) {
                    case EAST  -> VariantSettings.Rotation.R90;
                    case SOUTH -> VariantSettings.Rotation.R180;
                    case WEST  -> VariantSettings.Rotation.R270;
                    default    -> VariantSettings.Rotation.R0;
                  };
                  return BlockStateVariant.create()
                      .put(VariantSettings.MODEL, model)
                      .put(VariantSettings.Y, rotation);
                })
            )
    );

    // Mixing bowls
    for (Block bowl : new Block[]{
        ModBlocks.BLACK_MIXING_BOWL,      ModBlocks.BLUE_MIXING_BOWL,
        ModBlocks.BROWN_MIXING_BOWL,      ModBlocks.CLAY_MIXING_BOWL,
        ModBlocks.CYAN_MIXING_BOWL,       ModBlocks.GRAY_MIXING_BOWL,
        ModBlocks.GREEN_MIXING_BOWL,      ModBlocks.LIGHT_BLUE_MIXING_BOWL,
        ModBlocks.LIGHT_GRAY_MIXING_BOWL, ModBlocks.LIME_MIXING_BOWL,
        ModBlocks.MAGENTA_MIXING_BOWL,    ModBlocks.ORANGE_MIXING_BOWL,
        ModBlocks.PINK_MIXING_BOWL,       ModBlocks.PURPLE_MIXING_BOWL,
        ModBlocks.RED_MIXING_BOWL,        ModBlocks.WHITE_MIXING_BOWL,
        ModBlocks.YELLOW_MIXING_BOWL
    }) {
      g.registerNorthDefaultHorizontalRotation(bowl);
      g.registerParentedItemModel(bowl, ModelIds.getBlockModelId(bowl));
    }

    // Potted plants
    record PottedPlant(Block plant, Block pot) {}
    for (var p : new PottedPlant[]{
        new PottedPlant(ModBlocks.FAR_REALM_FERN,  ModBlocks.POTTED_FAR_REALM_FERN),
        new PottedPlant(ModBlocks.FAIRYBLOSSOM,    ModBlocks.POTTED_FAIRYBLOSSOM),
        new PottedPlant(ModBlocks.NETHERTHORN,     ModBlocks.POTTED_NETHERTHORN),
        new PottedPlant(ModBlocks.SKULKBUD,        ModBlocks.POTTED_SKULKBUD),
        new PottedPlant(ModBlocks.CLOUDTOP_HEDGE,  ModBlocks.POTTED_CLOUDTOP_HEDGE),
        new PottedPlant(ModBlocks.RIMESTAR,        ModBlocks.POTTED_RIMESTAR),
        new PottedPlant(ModBlocks.CRYSTAL_CLUSTER, ModBlocks.POTTED_CRYSTAL_CLUSTER),
        new PottedPlant(ModBlocks.WITCHES_TONGUE,  ModBlocks.POTTED_WITCHES_TONGUE),
        new PottedPlant(ModBlocks.SIRENS_LURE,     ModBlocks.POTTED_SIRENS_LURE),
        new PottedPlant(ModBlocks.CORPSE_GRACE,    ModBlocks.POTTED_CORPSE_GRACE),
    }) {
      g.registerFlowerPotPlant(p.plant(), p.pot(), BlockStateModelGenerator.TintType.NOT_TINTED);
    }
  }

  private void registerCookingRange(BlockStateModelGenerator g, Block block) {
    Identifier modelId = ModelIds.getBlockModelId(block);
    g.blockStateCollector.accept(VariantsBlockStateSupplier.create(block)
        .coordinate(BlockStateVariantMap.create(CookingRangeBlock.FACING, CookingRangeBlock.LIT)
            .register(Direction.NORTH, false, BlockStateVariant.create().put(VariantSettings.MODEL, modelId)
                .put(VariantSettings.Y, VariantSettings.Rotation.R0))
            .register(Direction.NORTH, true,  BlockStateVariant.create().put(VariantSettings.MODEL, modelId)
                .put(VariantSettings.Y, VariantSettings.Rotation.R0))
            .register(Direction.SOUTH, false, BlockStateVariant.create().put(VariantSettings.MODEL, modelId)
                .put(VariantSettings.Y, VariantSettings.Rotation.R180))
            .register(Direction.SOUTH, true,  BlockStateVariant.create().put(VariantSettings.MODEL, modelId)
                .put(VariantSettings.Y, VariantSettings.Rotation.R180))
            .register(Direction.EAST,  false, BlockStateVariant.create().put(VariantSettings.MODEL, modelId)
                .put(VariantSettings.Y, VariantSettings.Rotation.R90))
            .register(Direction.EAST,  true,  BlockStateVariant.create().put(VariantSettings.MODEL, modelId)
                .put(VariantSettings.Y, VariantSettings.Rotation.R90))
            .register(Direction.WEST,  false, BlockStateVariant.create().put(VariantSettings.MODEL, modelId)
                .put(VariantSettings.Y, VariantSettings.Rotation.R270))
            .register(Direction.WEST,  true,  BlockStateVariant.create().put(VariantSettings.MODEL, modelId)
                .put(VariantSettings.Y, VariantSettings.Rotation.R270))
        )
    );
    g.registerParentedItemModel(block, modelId);
  }

  @Override
  public void generateItemModels(ItemModelGenerator g) {

    // Meals
    for (Item item : new Item[]{
        ModItems.APPLE_CIDER_PORK_ROAST, ModItems.FAIRY_SALAD, ModItems.HEARTY_LAMB_STEW, ModItems.HOT_DRAGON_PIE,
        ModItems.ROYAL_BOUNTY, ModItems.RABBIT_POT_PIE, ModItems.ROASTED_STUFFED_CHICKEN, ModItems.SAVORY_HAND_PIE,
        ModItems.SEAFOOD_SALAD, ModItems.SWEET_BERRY_CREAM_PIE
    }) {
      g.register(item, Models.GENERATED);
    }

    // Herb meal variants
    ModItems.HERB_MEAL_VARIANTS.values().forEach(item -> {
      Identifier variantModelId = ModelIds.getItemModelId(item);
      Identifier baseTextureId  = new Identifier(WitchsFeast.MOD_ID, "item/" +
          item.meal.toLowerCase().replace("'", "").replaceAll(" ", "_"));
      Models.GENERATED.upload(variantModelId, TextureMap.layer0(baseTextureId), g.writer);
    });

    // Ingredients & produce
    for (Item item : new Item[]{
        ModItems.APPLE_CIDER, ModItems.CELERY, ModItems.CHOPPED_APPLES, ModItems.CHOPPED_BEEF,
        ModItems.CHOPPED_BEETROOT, ModItems.CHOPPED_BREAD, ModItems.CHOPPED_CARROTS, ModItems.CHOPPED_CELERY,
        ModItems.CHOPPED_CHICKEN, ModItems.CHOPPED_COD, ModItems.CHOPPED_GARLIC, ModItems.CHOPPED_LETTUCE,
        ModItems.CHOPPED_MUTTON, ModItems.CHOPPED_ONIONS, ModItems.CHOPPED_PARSNIPS, ModItems.CHOPPED_PORKCHOP,
        ModItems.CHOPPED_POTATOES, ModItems.CHOPPED_RABBIT, ModItems.CHOPPED_SALMON, ModItems.CHOPPED_TOMATOES,
        ModItems.DOUGH, ModItems.FLOUR, ModItems.GARLIC, ModItems.LETTUCE, ModItems.MASHED_POTATOES,
        ModItems.ONION, ModItems.PARSNIP, ModItems.HOT_PEPPER, ModItems.HOT_PEPPER_SLICED,
        ModItems.PUMPKIN_SEEDS_ROASTED, ModItems.STRAWBERRIES, ModItems.STRAWBERRIES_SLICED,
        ModItems.SUNFLOWER_KERNELS, ModItems.SUNFLOWER_KERNELS_ROASTED, ModItems.SUNFLOWER_SEEDS,
        ModItems.SQUID_TENTACLE, ModItems.TOMATO, ModItems.TOMATO_PASTE, ModItems.WHIPPED_CREAM
    }) {
      g.register(item, Models.GENERATED);
    }

    // Tools
    for (Item item : new Item[]{
        ModItems.WOOD_KNIFE,    ModItems.STONE_KNIFE,
        ModItems.COPPER_KNIFE,  ModItems.IRON_KNIFE,
        ModItems.GOLDEN_KNIFE,  ModItems.DIAMOND_KNIFE,
        ModItems.NETHERITE_KNIFE
    }) {
      g.register(item, Models.GENERATED);
    }
  }
}