package com.fae_feather.witchs_feast.block;

import net.minecraft.block.Block;

import java.util.Arrays;
import java.util.List;


public final class ModBlockGroups {
  private ModBlockGroups() {
  }

  public record PlantPair(Block plant, Block potted) {
  }

  public static final List<Block> DRYING_RACKS = List.of(
      ModBlocks.DRYING_HERBS, ModBlocks.DRYING_HERBS_IRON, ModBlocks.DRYING_HERBS_CHARCOAL);

  public static final List<String> DRYING_RACK_FINISHES = List.of("gold", "iron", "charcoal");

  public static final List<Block> SPICE_RACKS = Arrays.stream(ModBlocks.SPICE_RACKS_BY_WOOD)
      .flatMap(Arrays::stream).toList();

  public static final List<Block> COOKING_RANGES = List.of(
      ModBlocks.BLACK_BRICK_COOKING_RANGE, ModBlocks.RED_BRICK_COOKING_RANGE,
      ModBlocks.SAND_BRICK_COOKING_RANGE, ModBlocks.STONE_BRICK_COOKING_RANGE,
      ModBlocks.WHITE_BRICK_COOKING_RANGE);

  public static final List<Block> CUTTING_BOARDS = List.of(
      ModBlocks.ACACIA_CUTTING_BOARD, ModBlocks.BAMBOO_CUTTING_BOARD, ModBlocks.BIRCH_CUTTING_BOARD,
      ModBlocks.CHERRY_CUTTING_BOARD, ModBlocks.CRIMSON_CUTTING_BOARD, ModBlocks.DARK_OAK_CUTTING_BOARD,
      ModBlocks.JUNGLE_CUTTING_BOARD, ModBlocks.MANGROVE_CUTTING_BOARD, ModBlocks.OAK_CUTTING_BOARD,
      ModBlocks.SPRUCE_CUTTING_BOARD, ModBlocks.WARPED_CUTTING_BOARD);

  public static final List<Block> MORTARS = List.of(
      ModBlocks.ANDESITE_MORTAR, ModBlocks.BASALT_MORTAR, ModBlocks.BLACKSTONE_MORTAR,
      ModBlocks.DARK_PRISMARINE_MORTAR, ModBlocks.DEEPSLATE_MORTAR, ModBlocks.DIORITE_MORTAR,
      ModBlocks.ENDSTONE_MORTAR, ModBlocks.GRANITE_MORTAR, ModBlocks.OBSIDIAN_MORTAR,
      ModBlocks.PRISMARINE_MORTAR, ModBlocks.QUARTZ_MORTAR, ModBlocks.STONE_MORTAR,
      ModBlocks.TUFF_MORTAR);

  public static final List<Block> MIXING_BOWLS = List.of(
      ModBlocks.BLACK_MIXING_BOWL, ModBlocks.BLUE_MIXING_BOWL, ModBlocks.BROWN_MIXING_BOWL,
      ModBlocks.CLAY_MIXING_BOWL, ModBlocks.CYAN_MIXING_BOWL, ModBlocks.GRAY_MIXING_BOWL,
      ModBlocks.GREEN_MIXING_BOWL, ModBlocks.LIGHT_BLUE_MIXING_BOWL, ModBlocks.LIGHT_GRAY_MIXING_BOWL,
      ModBlocks.LIME_MIXING_BOWL, ModBlocks.MAGENTA_MIXING_BOWL, ModBlocks.ORANGE_MIXING_BOWL,
      ModBlocks.PINK_MIXING_BOWL, ModBlocks.PURPLE_MIXING_BOWL, ModBlocks.RED_MIXING_BOWL,
      ModBlocks.WHITE_MIXING_BOWL, ModBlocks.YELLOW_MIXING_BOWL);

  public static final List<PlantPair> POTTED_PLANTS = List.of(
      new PlantPair(ModBlocks.FAR_REALM_FERN, ModBlocks.POTTED_FAR_REALM_FERN),
      new PlantPair(ModBlocks.FAIRYBLOSSOM, ModBlocks.POTTED_FAIRYBLOSSOM),
      new PlantPair(ModBlocks.NETHERTHORN, ModBlocks.POTTED_NETHERTHORN),
      new PlantPair(ModBlocks.SKULKBUD, ModBlocks.POTTED_SKULKBUD),
      new PlantPair(ModBlocks.CLOUDTOP_HEDGE, ModBlocks.POTTED_CLOUDTOP_HEDGE),
      new PlantPair(ModBlocks.RIMESTAR, ModBlocks.POTTED_RIMESTAR),
      new PlantPair(ModBlocks.CRYSTAL_CLUSTER, ModBlocks.POTTED_CRYSTAL_CLUSTER),
      new PlantPair(ModBlocks.WITCHES_TONGUE, ModBlocks.POTTED_WITCHES_TONGUE),
      new PlantPair(ModBlocks.SIRENS_LURE, ModBlocks.POTTED_SIRENS_LURE),
      new PlantPair(ModBlocks.CORPSE_GRACE, ModBlocks.POTTED_CORPSE_GRACE));
}
