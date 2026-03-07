package com.tyton.witchs_feast.datagen;

import com.tyton.witchs_feast.block.ModBlocks;
import com.tyton.witchs_feast.block.custom.TomatoCropBlock;
import com.tyton.witchs_feast.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.ModelIds;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
  public ModModelProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
    blockStateModelGenerator.registerCrop(ModBlocks.CELERY_CROP, TomatoCropBlock.AGE, 0,1,2,3,4,5,6,7);
    blockStateModelGenerator.registerCrop(ModBlocks.HOT_PEPPER_CROP, TomatoCropBlock.AGE, 0,1,2,3,4,5,6,7);
    blockStateModelGenerator.registerCrop(ModBlocks.LETTUCE_CROP, TomatoCropBlock.AGE, 0,1,2,3,4,5,6,7);
    blockStateModelGenerator.registerCrop(ModBlocks.ONION_CROP, TomatoCropBlock.AGE, 0,1,2,3,4,5,6,7);
    blockStateModelGenerator.registerCrop(ModBlocks.STRAWBERRY_CROP, TomatoCropBlock.AGE, 0,1,2,3,4,5,6,7);
    blockStateModelGenerator.registerCrop(ModBlocks.TOMATO_CROP, TomatoCropBlock.AGE, 0,1,2,3,4,5,6,7);

    //Cutting Boards
    blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.ACACIA_CUTTING_BOARD);
    blockStateModelGenerator.registerParentedItemModel(ModBlocks.ACACIA_CUTTING_BOARD,
        ModelIds.getBlockModelId(ModBlocks.ACACIA_CUTTING_BOARD));
    blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.BAMBOO_CUTTING_BOARD);
    blockStateModelGenerator.registerParentedItemModel(ModBlocks.BAMBOO_CUTTING_BOARD,
        ModelIds.getBlockModelId(ModBlocks.BAMBOO_CUTTING_BOARD));
    blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.BIRCH_CUTTING_BOARD);
    blockStateModelGenerator.registerParentedItemModel(ModBlocks.BIRCH_CUTTING_BOARD,
        ModelIds.getBlockModelId(ModBlocks.BIRCH_CUTTING_BOARD));
    blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.CHERRY_CUTTING_BOARD);
    blockStateModelGenerator.registerParentedItemModel(ModBlocks.CHERRY_CUTTING_BOARD,
        ModelIds.getBlockModelId(ModBlocks.CHERRY_CUTTING_BOARD));
    blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.CRIMSON_CUTTING_BOARD);
    blockStateModelGenerator.registerParentedItemModel(ModBlocks.CRIMSON_CUTTING_BOARD,
        ModelIds.getBlockModelId(ModBlocks.CRIMSON_CUTTING_BOARD));
    blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.DARK_OAK_CUTTING_BOARD);
    blockStateModelGenerator.registerParentedItemModel(ModBlocks.DARK_OAK_CUTTING_BOARD,
        ModelIds.getBlockModelId(ModBlocks.DARK_OAK_CUTTING_BOARD));
    blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.JUNGLE_CUTTING_BOARD);
    blockStateModelGenerator.registerParentedItemModel(ModBlocks.JUNGLE_CUTTING_BOARD,
        ModelIds.getBlockModelId(ModBlocks.JUNGLE_CUTTING_BOARD));
    blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.MANGROVE_CUTTING_BOARD);
    blockStateModelGenerator.registerParentedItemModel(ModBlocks.MANGROVE_CUTTING_BOARD,
        ModelIds.getBlockModelId(ModBlocks.MANGROVE_CUTTING_BOARD));
    blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.OAK_CUTTING_BOARD);
    blockStateModelGenerator.registerParentedItemModel(ModBlocks.OAK_CUTTING_BOARD,
        ModelIds.getBlockModelId(ModBlocks.OAK_CUTTING_BOARD));
    blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.SPRUCE_CUTTING_BOARD);
    blockStateModelGenerator.registerParentedItemModel(ModBlocks.SPRUCE_CUTTING_BOARD,
        ModelIds.getBlockModelId(ModBlocks.SPRUCE_CUTTING_BOARD));
    blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.WARPED_CUTTING_BOARD);
    blockStateModelGenerator.registerParentedItemModel(ModBlocks.WARPED_CUTTING_BOARD,
        ModelIds.getBlockModelId(ModBlocks.WARPED_CUTTING_BOARD));
    //Mortars
    blockStateModelGenerator.registerSimpleState(ModBlocks.ANDESITE_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.BASALT_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.BLACKSTONE_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.DARK_PRISMARINE_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.DEEPSLATE_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.DIORITE_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.ENDSTONE_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.GRANITE_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.OBSIDIAN_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.PRISMARINE_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.QUARTZ_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.STONE_MORTAR);
    blockStateModelGenerator.registerSimpleState(ModBlocks.TUFF_MORTAR);

    blockStateModelGenerator.registerSimpleState(ModBlocks.COOKING_RANGE_BLOCK);
  }

  @Override
  public void generateItemModels(ItemModelGenerator itemModelGenerator) {
    itemModelGenerator.register(ModItems.APPLE_CIDER_PORK_ROAST, Models.GENERATED);
    itemModelGenerator.register(ModItems.FAIRY_SALAD, Models.GENERATED);
    itemModelGenerator.register(ModItems.HEARTY_LAMB_STEW, Models.GENERATED);
    itemModelGenerator.register(ModItems.HOT_DRAGON_PIE, Models.GENERATED);
    itemModelGenerator.register(ModItems.ROYAL_BOUNTY, Models.GENERATED);
    itemModelGenerator.register(ModItems.RABBIT_POT_PIE, Models.GENERATED);
    itemModelGenerator.register(ModItems.ROASTED_STUFFED_CHICKEN, Models.GENERATED);
    itemModelGenerator.register(ModItems.SAVORY_HAND_PIE, Models.GENERATED);
    itemModelGenerator.register(ModItems.SEAFOOD_SALAD, Models.GENERATED);
    itemModelGenerator.register(ModItems.SWEET_BERRY_CREAM_PIE, Models.GENERATED);

    itemModelGenerator.register(ModItems.APPLE_CIDER, Models.GENERATED);
    itemModelGenerator.register(ModItems.CELERY, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_APPLES, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_BEEF, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_BEETROOT, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_BREAD, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_CARROTS, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_CELERY, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_CHICKEN, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_COD, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_GARLIC, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_LETTUCE, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_MUTTON, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_ONIONS, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_PARSNIPS, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_PORKCHOP, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_POTATOES, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_RABBIT, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_SALMON, Models.GENERATED);
    itemModelGenerator.register(ModItems.CHOPPED_TOMATOES, Models.GENERATED);
    itemModelGenerator.register(ModItems.DOUGH, Models.GENERATED);
    itemModelGenerator.register(ModItems.FLOUR, Models.GENERATED);
    itemModelGenerator.register(ModItems.GARLIC, Models.GENERATED);
    itemModelGenerator.register(ModItems.LETTUCE, Models.GENERATED);
    itemModelGenerator.register(ModItems.MASHED_POTATOES, Models.GENERATED);
    itemModelGenerator.register(ModItems.ONION, Models.GENERATED);
    itemModelGenerator.register(ModItems.PARSNIP, Models.GENERATED);
    itemModelGenerator.register(ModItems.HOT_PEPPER, Models.GENERATED);
    itemModelGenerator.register(ModItems.HOT_PEPPER_SLICED, Models.GENERATED);
    itemModelGenerator.register(ModItems.PUMPKIN_SEEDS_ROASTED, Models.GENERATED);
    itemModelGenerator.register(ModItems.STRAWBERRIES, Models.GENERATED);
    itemModelGenerator.register(ModItems.STRAWBERRIES_SLICED, Models.GENERATED);
    itemModelGenerator.register(ModItems.SUNFLOWER_KERNELS, Models.GENERATED);
    itemModelGenerator.register(ModItems.SUNFLOWER_KERNELS_ROASTED, Models.GENERATED);
    itemModelGenerator.register(ModItems.SUNFLOWER_SEEDS, Models.GENERATED);
    itemModelGenerator.register(ModItems.SQUID_TENTACLE, Models.GENERATED);
    itemModelGenerator.register(ModItems.TOMATO, Models.GENERATED);
    itemModelGenerator.register(ModItems.TOMATO_PASTE, Models.GENERATED);
    itemModelGenerator.register(ModItems.WHIPPED_CREAM, Models.GENERATED);

    itemModelGenerator.register(ModItems.WOOD_KNIFE, Models.GENERATED);
    itemModelGenerator.register(ModItems.STONE_KNIFE, Models.GENERATED);
    itemModelGenerator.register(ModItems.COPPER_KNIFE, Models.GENERATED);
    itemModelGenerator.register(ModItems.IRON_KNIFE, Models.GENERATED);
    itemModelGenerator.register(ModItems.GOLDEN_KNIFE, Models.GENERATED);
    itemModelGenerator.register(ModItems.DIAMOND_KNIFE, Models.GENERATED);
    itemModelGenerator.register(ModItems.NETHERITE_KNIFE, Models.GENERATED);
  }
}
