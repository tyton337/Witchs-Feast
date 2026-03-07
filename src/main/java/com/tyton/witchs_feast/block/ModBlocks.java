package com.tyton.witchs_feast.block;

import com.tyton.witchs_feast.WitchsFeast;
import com.tyton.witchs_feast.block.custom.*;
import com.tyton.witchs_feast.block.entity.ModBlockEntities;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.lang.reflect.Field;

public class ModBlocks {
  //Crops
  public static final Block CELERY_CROP = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "celery_crop"),
      new CeleryCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));
  public static final Block HOT_PEPPER_CROP = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "hot_pepper_crop"),
      new HotPepperCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));
  public static final Block LETTUCE_CROP = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "lettuce_crop"),
      new LettuceCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));
  public static final Block ONION_CROP = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "onion_crop"),
      new OnionCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));
  public static final Block PARSNIP_CROP = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "parsnip_crop"),
      new ParsnipCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));
  public static final Block STRAWBERRY_CROP = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "strawberry_crop"),
      new StrawberryCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));
  public static final Block TOMATO_CROP = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "tomato_crop"),
      new TomatoCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));

  public static final Block ACACIA_CUTTING_BOARD = registerBlock("acacia_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS),
          () -> ModBlockEntities.ACACIA_CUTTING_BOARD_BLOCK_ENTITY));
  public static final Block BAMBOO_CUTTING_BOARD = registerBlock("bamboo_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.BAMBOO_PLANKS),
          () -> ModBlockEntities.BAMBOO_CUTTING_BOARD_BLOCK_ENTITY));
  public static final Block BIRCH_CUTTING_BOARD = registerBlock("birch_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_PLANKS),
          () -> ModBlockEntities.BIRCH_CUTTING_BOARD_BLOCK_ENTITY));
  public static final Block CHERRY_CUTTING_BOARD = registerBlock("cherry_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_PLANKS),
          () -> ModBlockEntities.CHERRY_CUTTING_BOARD_BLOCK_ENTITY));
  public static final Block CRIMSON_CUTTING_BOARD = registerBlock("crimson_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.CRIMSON_PLANKS),
          () -> ModBlockEntities.CRIMSON_CUTTING_BOARD_BLOCK_ENTITY));
  public static final Block DARK_OAK_CUTTING_BOARD = registerBlock("dark_oak_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_PLANKS),
          () -> ModBlockEntities.DARK_OAK_CUTTING_BOARD_BLOCK_ENTITY));
  public static final Block JUNGLE_CUTTING_BOARD = registerBlock("jungle_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.JUNGLE_PLANKS),
          () -> ModBlockEntities.JUNGLE_CUTTING_BOARD_BLOCK_ENTITY));
  public static final Block MANGROVE_CUTTING_BOARD = registerBlock("mangrove_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.MANGROVE_PLANKS),
          () -> ModBlockEntities.MANGROVE_CUTTING_BOARD_BLOCK_ENTITY));
  public static final Block OAK_CUTTING_BOARD = registerBlock("oak_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS),
          () -> ModBlockEntities.OAK_CUTTING_BOARD_BLOCK_ENTITY));
  public static final Block SPRUCE_CUTTING_BOARD = registerBlock("spruce_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.SPRUCE_PLANKS),
          () -> ModBlockEntities.SPRUCE_CUTTING_BOARD_BLOCK_ENTITY));
  public static final Block WARPED_CUTTING_BOARD = registerBlock("warped_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.WARPED_PLANKS),
          () -> ModBlockEntities.WARPED_CUTTING_BOARD_BLOCK_ENTITY));

  public static final Block ANDESITE_MORTAR = registerBlock("andesite_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block BASALT_MORTAR = registerBlock("basalt_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block BLACKSTONE_MORTAR = registerBlock("blackstone_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block DARK_PRISMARINE_MORTAR = registerBlock("dark_prismarine_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block DEEPSLATE_MORTAR = registerBlock("deepslate_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block DIORITE_MORTAR = registerBlock("diorite_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block ENDSTONE_MORTAR = registerBlock("endstone_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block GRANITE_MORTAR = registerBlock("granite_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block OBSIDIAN_MORTAR = registerBlock("obsidian_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block PRISMARINE_MORTAR = registerBlock("prismarine_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block QUARTZ_MORTAR = registerBlock("quartz_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block STONE_MORTAR = registerBlock("stone_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block TUFF_MORTAR = registerBlock("tuff_mortar",
      new MortarBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));

  public static final Block COOKING_RANGE_BLOCK = registerBlock("cooking_range",
      new CookingRangeBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));

  private static Block registerBlock(String name, Block block) {
    registerBlockItem(name, block);
    return Registry.register(Registries.BLOCK, new Identifier(WitchsFeast.MOD_ID, name), block);
  }

  private static Item registerBlockItem(String name, Block block) {
    return Registry.register(Registries.ITEM, new Identifier(WitchsFeast.MOD_ID, name),
        new BlockItem(block, new FabricItemSettings()));
  }

  public static void registerModBlocks() {
    WitchsFeast.LOGGER.info("Registering ModBlocks for " + WitchsFeast.MOD_ID);
  }

  public static void addBlocksToGroup(ItemGroup.DisplayContext context, ItemGroup.Entries entries) {
    // Get all public static fields from ModBlocks
    Field[] fields = ModBlocks.class.getFields();

    for (Field field : fields) {
      try {
        Object obj = field.get(null); // Get static field value
        if (obj instanceof Block block) {
          if (block instanceof CookingRangeBlock || block instanceof CuttingBoardBlock|| block instanceof MortarBlock) {
            entries.add(block);
          }
        }
      } catch (IllegalAccessException e) {
        WitchsFeast.LOGGER.error("Failed to access block field: " + field.getName(), e);
      }
    }
  }
}
