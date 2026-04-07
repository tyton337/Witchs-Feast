package com.tyton.witchs_feast.block.entity;

import com.tyton.witchs_feast.WitchsFeast;
import com.tyton.witchs_feast.block.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
  public static final BlockEntityType<CuttingBoardBlockEntity> ACACIA_CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "acacia_cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(
              // Use a lambda (pos, state) -> new Class(TYPE, pos, state)
              (pos, state) -> new CuttingBoardBlockEntity(ModBlockEntities.ACACIA_CUTTING_BOARD_BLOCK_ENTITY, pos, state),
              ModBlocks.ACACIA_CUTTING_BOARD
          ).build()
      );
  public static final BlockEntityType<CuttingBoardBlockEntity> BAMBOO_CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "bamboo_cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(
              // Use a lambda (pos, state) -> new Class(TYPE, pos, state)
              (pos, state) -> new CuttingBoardBlockEntity(ModBlockEntities.BAMBOO_CUTTING_BOARD_BLOCK_ENTITY, pos, state),
              ModBlocks.BAMBOO_CUTTING_BOARD
          ).build()
      );
  public static final BlockEntityType<CuttingBoardBlockEntity> BIRCH_CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "birch_cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(
              // Use a lambda (pos, state) -> new Class(TYPE, pos, state)
              (pos, state) -> new CuttingBoardBlockEntity(ModBlockEntities.BIRCH_CUTTING_BOARD_BLOCK_ENTITY, pos, state),
              ModBlocks.BIRCH_CUTTING_BOARD
          ).build()
      );
  public static final BlockEntityType<CuttingBoardBlockEntity> CHERRY_CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "cherry_cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(
              // Use a lambda (pos, state) -> new Class(TYPE, pos, state)
              (pos, state) -> new CuttingBoardBlockEntity(ModBlockEntities.CHERRY_CUTTING_BOARD_BLOCK_ENTITY, pos, state),
              ModBlocks.CHERRY_CUTTING_BOARD
          ).build()
      );
  public static final BlockEntityType<CuttingBoardBlockEntity> CRIMSON_CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "crimson_cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(
              // Use a lambda (pos, state) -> new Class(TYPE, pos, state)
              (pos, state) -> new CuttingBoardBlockEntity(ModBlockEntities.CRIMSON_CUTTING_BOARD_BLOCK_ENTITY, pos, state),
              ModBlocks.CRIMSON_CUTTING_BOARD
          ).build()
      );
  public static final BlockEntityType<CuttingBoardBlockEntity> DARK_OAK_CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "dark_oak_cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(
              // Use a lambda (pos, state) -> new Class(TYPE, pos, state)
              (pos, state) -> new CuttingBoardBlockEntity(ModBlockEntities.DARK_OAK_CUTTING_BOARD_BLOCK_ENTITY, pos, state),
              ModBlocks.DARK_OAK_CUTTING_BOARD
          ).build()
      );
  public static final BlockEntityType<CuttingBoardBlockEntity> JUNGLE_CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "jungle_cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(
              // Use a lambda (pos, state) -> new Class(TYPE, pos, state)
              (pos, state) -> new CuttingBoardBlockEntity(ModBlockEntities.JUNGLE_CUTTING_BOARD_BLOCK_ENTITY, pos, state),
              ModBlocks.JUNGLE_CUTTING_BOARD
          ).build()
      );
  public static final BlockEntityType<CuttingBoardBlockEntity> MANGROVE_CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "mangrove_cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(
              // Use a lambda (pos, state) -> new Class(TYPE, pos, state)
              (pos, state) -> new CuttingBoardBlockEntity(ModBlockEntities.MANGROVE_CUTTING_BOARD_BLOCK_ENTITY, pos, state),
              ModBlocks.MANGROVE_CUTTING_BOARD
          ).build()
      );
  public static final BlockEntityType<CuttingBoardBlockEntity> OAK_CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "oak_cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(
              // Use a lambda (pos, state) -> new Class(TYPE, pos, state)
              (pos, state) -> new CuttingBoardBlockEntity(ModBlockEntities.OAK_CUTTING_BOARD_BLOCK_ENTITY, pos, state),
              ModBlocks.OAK_CUTTING_BOARD
          ).build()
      );
  public static final BlockEntityType<CuttingBoardBlockEntity> SPRUCE_CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "spruce_cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(
              // Use a lambda (pos, state) -> new Class(TYPE, pos, state)
              (pos, state) -> new CuttingBoardBlockEntity(ModBlockEntities.SPRUCE_CUTTING_BOARD_BLOCK_ENTITY, pos, state),
              ModBlocks.SPRUCE_CUTTING_BOARD
          ).build()
      );
  public static final BlockEntityType<CuttingBoardBlockEntity> WARPED_CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "warped_cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(
              (pos, state) -> new CuttingBoardBlockEntity(ModBlockEntities.WARPED_CUTTING_BOARD_BLOCK_ENTITY, pos, state),
              ModBlocks.WARPED_CUTTING_BOARD
          ).build()
      );

  public static final BlockEntityType<MortarBlockEntity> MORTAR_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "mortar_be"),
          FabricBlockEntityTypeBuilder.create(
              MortarBlockEntity::new, // Use lambda
              ModBlocks.ANDESITE_MORTAR,
              ModBlocks.BASALT_MORTAR,
              ModBlocks.BLACKSTONE_MORTAR,
              ModBlocks.DARK_PRISMARINE_MORTAR,
              ModBlocks.DEEPSLATE_MORTAR,
              ModBlocks.DIORITE_MORTAR,
              ModBlocks.ENDSTONE_MORTAR,
              ModBlocks.GRANITE_MORTAR,
              ModBlocks.OBSIDIAN_MORTAR,
              ModBlocks.PRISMARINE_MORTAR,
              ModBlocks.QUARTZ_MORTAR,
              ModBlocks.STONE_MORTAR,
              ModBlocks.TUFF_MORTAR
          ).build()
      );

  public static final BlockEntityType<CookingRangeBlockEntity> COOKING_RANGE_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "cooking_range_be"),
          FabricBlockEntityTypeBuilder.create(CookingRangeBlockEntity::new,
              ModBlocks.BLACK_BRICK_COOKING_RANGE,
              ModBlocks.RED_BRICK_COOKING_RANGE,
              ModBlocks.SAND_BRICK_COOKING_RANGE,
              ModBlocks.STONE_BRICK_COOKING_RANGE,
              ModBlocks.WHITE_BRICK_COOKING_RANGE).build()
      );

  public static final BlockEntityType<CookingPotBlockEntity> COOKING_POT_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "cooking_pot_be"),
          FabricBlockEntityTypeBuilder.create(CookingPotBlockEntity::new, ModBlocks.COOKING_POT).build()
      );



  public static final BlockEntityType<MixingBowlBlockEntity> MIXING_BOWL_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "mixing_bowl_be"),
          FabricBlockEntityTypeBuilder.create(MixingBowlBlockEntity::new,
              ModBlocks.BLACK_MIXING_BOWL,
              ModBlocks.BLUE_MIXING_BOWL,
              ModBlocks.BROWN_MIXING_BOWL,
              ModBlocks.CLAY_MIXING_BOWL,
              ModBlocks.CYAN_MIXING_BOWL,
              ModBlocks.GRAY_MIXING_BOWL,
              ModBlocks.GREEN_MIXING_BOWL,
              ModBlocks.LIGHT_BLUE_MIXING_BOWL,
              ModBlocks.LIGHT_GRAY_MIXING_BOWL,
              ModBlocks.LIME_MIXING_BOWL,
              ModBlocks.MAGENTA_MIXING_BOWL,
              ModBlocks.ORANGE_MIXING_BOWL,
              ModBlocks.PINK_MIXING_BOWL,
              ModBlocks.PURPLE_MIXING_BOWL,
              ModBlocks.RED_MIXING_BOWL,
              ModBlocks.WHITE_MIXING_BOWL,
              ModBlocks.YELLOW_MIXING_BOWL).build()
      );

  public static void registerBlockEntities() {
    WitchsFeast.LOGGER.info("Registering block entities for {}", WitchsFeast.MOD_ID);
  }
}
