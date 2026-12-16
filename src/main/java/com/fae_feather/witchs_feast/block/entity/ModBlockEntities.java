package com.fae_feather.witchs_feast.block.entity;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.block.ModBlockGroups;
import com.fae_feather.witchs_feast.block.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
  public static final BlockEntityType<CuttingBoardBlockEntity> CUTTING_BOARD_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "cutting_board_be"),
          FabricBlockEntityTypeBuilder.create(CuttingBoardBlockEntity::new,
              ModBlockGroups.CUTTING_BOARDS.toArray(new Block[0])).build()
      );

  public static final BlockEntityType<CuttingBoardBlockEntity> ACACIA_CUTTING_BOARD_BLOCK_ENTITY =
      CUTTING_BOARD_BLOCK_ENTITY;
  public static final BlockEntityType<CuttingBoardBlockEntity> BAMBOO_CUTTING_BOARD_BLOCK_ENTITY =
      CUTTING_BOARD_BLOCK_ENTITY;
  public static final BlockEntityType<CuttingBoardBlockEntity> BIRCH_CUTTING_BOARD_BLOCK_ENTITY =
      CUTTING_BOARD_BLOCK_ENTITY;
  public static final BlockEntityType<CuttingBoardBlockEntity> CHERRY_CUTTING_BOARD_BLOCK_ENTITY =
      CUTTING_BOARD_BLOCK_ENTITY;
  public static final BlockEntityType<CuttingBoardBlockEntity> CRIMSON_CUTTING_BOARD_BLOCK_ENTITY =
      CUTTING_BOARD_BLOCK_ENTITY;
  public static final BlockEntityType<CuttingBoardBlockEntity> DARK_OAK_CUTTING_BOARD_BLOCK_ENTITY =
      CUTTING_BOARD_BLOCK_ENTITY;
  public static final BlockEntityType<CuttingBoardBlockEntity> JUNGLE_CUTTING_BOARD_BLOCK_ENTITY =
      CUTTING_BOARD_BLOCK_ENTITY;
  public static final BlockEntityType<CuttingBoardBlockEntity> MANGROVE_CUTTING_BOARD_BLOCK_ENTITY =
      CUTTING_BOARD_BLOCK_ENTITY;
  public static final BlockEntityType<CuttingBoardBlockEntity> OAK_CUTTING_BOARD_BLOCK_ENTITY =
      CUTTING_BOARD_BLOCK_ENTITY;
  public static final BlockEntityType<CuttingBoardBlockEntity> SPRUCE_CUTTING_BOARD_BLOCK_ENTITY =
      CUTTING_BOARD_BLOCK_ENTITY;
  public static final BlockEntityType<CuttingBoardBlockEntity> WARPED_CUTTING_BOARD_BLOCK_ENTITY =
      CUTTING_BOARD_BLOCK_ENTITY;

  public static final BlockEntityType<MortarBlockEntity> MORTAR_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "mortar_be"),
          FabricBlockEntityTypeBuilder.create(MortarBlockEntity::new,
              ModBlockGroups.MORTARS.toArray(new Block[0])).build()
      );

  public static final BlockEntityType<CookingRangeBlockEntity> COOKING_RANGE_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "cooking_range_be"),
          FabricBlockEntityTypeBuilder.create(CookingRangeBlockEntity::new,
              ModBlockGroups.COOKING_RANGES.toArray(new Block[0])).build()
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
              ModBlockGroups.MIXING_BOWLS.toArray(new Block[0])).build()
      );

  public static final BlockEntityType<DryingRackBlockEntity> DRYING_RACK_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "drying_rack_be"),
          FabricBlockEntityTypeBuilder.create(DryingRackBlockEntity::new,
              ModBlockGroups.DRYING_RACKS.toArray(new Block[0])).build()
      );

  public static final BlockEntityType<SpiceRackBlockEntity> SPICE_RACK_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE,
          new Identifier(WitchsFeast.MOD_ID, "spice_rack_be"),
          FabricBlockEntityTypeBuilder.create(SpiceRackBlockEntity::new,
              ModBlockGroups.SPICE_RACKS.toArray(new Block[0])).build()
      );

  public static void registerBlockEntities() {
    WitchsFeast.LOGGER.info("Registering block entities for {}", WitchsFeast.MOD_ID);
  }
}