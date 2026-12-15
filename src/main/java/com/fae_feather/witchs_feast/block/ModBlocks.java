package com.fae_feather.witchs_feast.block;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.block.custom.*;
import com.fae_feather.witchs_feast.effect.ModEffects;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;


public class ModBlocks {
  //Crops
  public static final Block CELERY_CROP = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "celery_crop"),
      new CeleryCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));
  public static final Block GARLIC_CROP = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "garlic_crop"),
      new GarlicCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));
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
      new ParsnipCropBlock(FabricBlockSettings.copyOf(Blocks.CARROTS)));
  public static final Block STRAWBERRY_CROP = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "strawberry_crop"),
      new StrawberryCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));
  public static final Block TOMATO_CROP = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "tomato_crop"),
      new TomatoCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));

  //Cutting Boards
  public static final Block ACACIA_CUTTING_BOARD = registerBlock("acacia_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS)));
  public static final Block BAMBOO_CUTTING_BOARD = registerBlock("bamboo_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.BAMBOO_PLANKS)));
  public static final Block BIRCH_CUTTING_BOARD = registerBlock("birch_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_PLANKS)));
  public static final Block CHERRY_CUTTING_BOARD = registerBlock("cherry_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_PLANKS)));
  public static final Block CRIMSON_CUTTING_BOARD = registerBlock("crimson_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.CRIMSON_PLANKS)));
  public static final Block DARK_OAK_CUTTING_BOARD = registerBlock("dark_oak_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_PLANKS)));
  public static final Block JUNGLE_CUTTING_BOARD = registerBlock("jungle_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.JUNGLE_PLANKS)));
  public static final Block MANGROVE_CUTTING_BOARD = registerBlock("mangrove_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.MANGROVE_PLANKS)));
  public static final Block OAK_CUTTING_BOARD = registerBlock("oak_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS)));
  public static final Block SPRUCE_CUTTING_BOARD = registerBlock("spruce_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.SPRUCE_PLANKS)));
  public static final Block WARPED_CUTTING_BOARD = registerBlock("warped_cutting_board",
      new CuttingBoardBlock(FabricBlockSettings.copyOf(Blocks.WARPED_PLANKS)));

  //Mortar and Pestles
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

  //Cooking Ranges
  public static final Block BLACK_BRICK_COOKING_RANGE = registerBlock("black_brick_cooking_range",
      new CookingRangeBlock(CookingRangeBlock.RangeVariant.BLACK_BRICK,
          FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block RED_BRICK_COOKING_RANGE = registerBlock("red_brick_cooking_range",
      new CookingRangeBlock(CookingRangeBlock.RangeVariant.RED_BRICK,
          FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block SAND_BRICK_COOKING_RANGE = registerBlock("sand_brick_cooking_range",
      new CookingRangeBlock(CookingRangeBlock.RangeVariant.SAND_BRICK,
          FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block STONE_BRICK_COOKING_RANGE = registerBlock("stone_brick_cooking_range",
      new CookingRangeBlock(CookingRangeBlock.RangeVariant.STONE_BRICK,
          FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));
  public static final Block WHITE_BRICK_COOKING_RANGE = registerBlock("white_brick_cooking_range",
      new CookingRangeBlock(CookingRangeBlock.RangeVariant.WHITE_BRICK,
          FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));

  //Mixing Bowls
  public static final Block BLACK_MIXING_BOWL = registerBlock("black_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.BLACK,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block BLUE_MIXING_BOWL = registerBlock("blue_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.BLUE,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block BROWN_MIXING_BOWL = registerBlock("brown_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.BROWN,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block CLAY_MIXING_BOWL = registerBlock("clay_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.CLAY,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block CYAN_MIXING_BOWL = registerBlock("cyan_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.CYAN,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block GRAY_MIXING_BOWL = registerBlock("gray_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.GRAY,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block GREEN_MIXING_BOWL = registerBlock("green_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.GREEN,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block LIGHT_BLUE_MIXING_BOWL = registerBlock("light_blue_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.LIGHT_BLUE,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block LIGHT_GRAY_MIXING_BOWL = registerBlock("light_gray_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.LIGHT_GRAY,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block LIME_MIXING_BOWL = registerBlock("lime_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.LIME,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block MAGENTA_MIXING_BOWL = registerBlock("magenta_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.MAGENTA,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block ORANGE_MIXING_BOWL = registerBlock("orange_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.ORANGE,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block PINK_MIXING_BOWL = registerBlock("pink_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.PINK,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block PURPLE_MIXING_BOWL = registerBlock("purple_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.PURPLE,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block RED_MIXING_BOWL = registerBlock("red_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.RED,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block WHITE_MIXING_BOWL = registerBlock("white_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.WHITE,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));
  public static final Block YELLOW_MIXING_BOWL = registerBlock("yellow_mixing_bowl",
      new MixingBowlBlock(MixingBowlBlock.BowlVariant.YELLOW,
          FabricBlockSettings.copyOf(Blocks.CLAY).nonOpaque()));

  public static final Block COOKING_POT = registerBlock("cooking_pot",
      new CookingPotBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque()));

  // Drying racks
  public static final Block DRYING_HERBS = registerBlock("drying_herbs",
      new DryingHerbsBlock(FabricBlockSettings.create().strength(0.5f).nonOpaque().sounds(BlockSoundGroup.CROP)));
  public static final Block DRYING_HERBS_IRON = registerBlock("drying_herbs_iron",
      new DryingHerbsBlock(FabricBlockSettings.create().strength(0.5f).nonOpaque().sounds(BlockSoundGroup.CROP)));
  public static final Block DRYING_HERBS_CHARCOAL = registerBlock("drying_herbs_charcoal",
      new DryingHerbsBlock(FabricBlockSettings.create().strength(0.5f).nonOpaque().sounds(BlockSoundGroup.CROP)));

  // Spice racks
  public static final String[] SPICE_RACK_WOODS = {
      "acacia", "birch", "cherry", "crimson", "dark_oak", "jungle", "mangrove", "oak", "spruce", "warped"};
  public static final String[] SPICE_RACK_FINISHES = {"gold", "iron", "charcoal"};
  public static final Block[][] SPICE_RACKS_BY_WOOD = registerSpiceRacks();

  private static Block[][] registerSpiceRacks() {
    Block[][] racks = new Block[SPICE_RACK_WOODS.length][SPICE_RACK_FINISHES.length];
    for (int wood = 0; wood < SPICE_RACK_WOODS.length; wood++) {
      Block planks = Registries.BLOCK.get(new Identifier(SPICE_RACK_WOODS[wood] + "_planks"));
      for (int finish = 0; finish < SPICE_RACK_FINISHES.length; finish++) {
        String name = SPICE_RACK_WOODS[wood] + "_spice_rack"
            + (finish == 0 ? "" : "_" + SPICE_RACK_FINISHES[finish]);
        racks[wood][finish] = registerBlock(name,
            new SpiceRackBlock(FabricBlockSettings.copyOf(planks).nonOpaque()));
      }
    }
    return racks;
  }

  //Herbs
  public static final Block FAR_REALM_FERN = registerBlock("far_realm_fern",
      new FarRealmFernBlock(AbstractBlock.Settings.copy(Blocks.GRASS).nonOpaque().noCollision()));
  public static final Block POTTED_FAR_REALM_FERN = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "potted_far_realm_fern"),
      new FlowerPotBlock(FAR_REALM_FERN, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()));
  public static final Block FAIRYBLOSSOM = registerBlock("fairyblossom",
      new FlowerBlock(ModEffects.BONE_MEAL, 10,
          FabricBlockSettings.copyOf(Blocks.ALLIUM).nonOpaque().noCollision()));
  public static final Block POTTED_FAIRYBLOSSOM = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "potted_fairyblossom"),
      new FlowerPotBlock(FAIRYBLOSSOM, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()));
  public static final Block NETHERTHORN = registerBlock("netherthorn",
      new NetherthornFlowerBlock(AbstractBlock.Settings.copy(Blocks.GRASS).nonOpaque().noCollision()));
  public static final Block POTTED_NETHERTHORN = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "potted_netherthorn"),
      new FlowerPotBlock(NETHERTHORN, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()));
  public static final Block SKULKBUD = registerBlock("skulkbud",
      new DeepDarkFlowerBlock(AbstractBlock.Settings.copy(Blocks.GRASS).nonOpaque().noCollision().luminance(state -> 10)));
  public static final Block POTTED_SKULKBUD = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "potted_skulkbud"),
      new FlowerPotBlock(SKULKBUD,
          FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque().luminance(state -> 10)));
  public static final Block CLOUDTOP_HEDGE = registerBlock("cloudtop_hedge",
      new FlowerBlock(StatusEffects.SLOW_FALLING, 10,
          FabricBlockSettings.copyOf(Blocks.ALLIUM).nonOpaque().noCollision()));
  public static final Block POTTED_CLOUDTOP_HEDGE = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "potted_cloudtop_hedge"),
      new FlowerPotBlock(CLOUDTOP_HEDGE, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()));
  public static final Block RIMESTAR = registerBlock("rimestar",
      new RimestarFlowerBlock(AbstractBlock.Settings.copy(Blocks.GRASS).nonOpaque().noCollision()));
  public static final Block POTTED_RIMESTAR = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "potted_rimestar"),
      new FlowerPotBlock(RIMESTAR, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()));
  public static final Block CRYSTAL_CLUSTER = registerBlock("crystal_cluster",
      new CrystalClusterFlowerBlock(AbstractBlock.Settings.copy(Blocks.GRASS).nonOpaque().noCollision()));
  public static final Block POTTED_CRYSTAL_CLUSTER = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "potted_crystal_cluster"),
      new FlowerPotBlock(CRYSTAL_CLUSTER, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()));
  public static final Block WITCHES_TONGUE = registerBlock("witches_tongue",
      new FlowerBlock(ModEffects.PURIFY, 1,
          FabricBlockSettings.copyOf(Blocks.ALLIUM).nonOpaque().noCollision()));
  public static final Block POTTED_WITCHES_TONGUE = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "potted_witches_tongue"),
      new FlowerPotBlock(WITCHES_TONGUE, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()));
  public static final Block SIRENS_LURE = registerBlock("sirens_lure",
      new AquaFlowerBlock(AbstractBlock.Settings.copy(Blocks.ALLIUM)
          .nonOpaque()
          .noCollision()
          .breakInstantly()
          .sounds(BlockSoundGroup.GRASS)
          .pistonBehavior(PistonBehavior.DESTROY)));
  public static final Block POTTED_SIRENS_LURE = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "potted_sirens_lure"),
      new FlowerPotBlock(SIRENS_LURE, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()));
  public static final Block CORPSE_GRACE = registerBlock("corpse_grace",
      new CorpseGraceFlowerBlock(AbstractBlock.Settings.copy(Blocks.GRASS).nonOpaque().noCollision()));
  public static final Block POTTED_CORPSE_GRACE = Registry.register(Registries.BLOCK,
      new Identifier(WitchsFeast.MOD_ID, "potted_corpse_grace"),
      new FlowerPotBlock(CORPSE_GRACE, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()));

  private static Block registerBlock(String name, Block block) {
    registerBlockItem(name, block);
    return Registry.register(Registries.BLOCK, new Identifier(WitchsFeast.MOD_ID, name), block);
  }

  private static Item registerBlockItem(String name, Block block) {
    return Registry.register(Registries.ITEM, new Identifier(WitchsFeast.MOD_ID, name),
        new BlockItem(block, new FabricItemSettings()));
  }

  public static void registerModBlocks() {
    WitchsFeast.LOGGER.info("Registering ModBlocks for {}", WitchsFeast.MOD_ID);
  }

  public static void addBlocksToGroup(ItemGroup.DisplayContext context, ItemGroup.Entries entries) {
    for (Block block : ModBlockGroups.CUTTING_BOARDS) entries.add(block);
    for (Block block : ModBlockGroups.MORTARS) entries.add(block);
    for (Block block : ModBlockGroups.COOKING_RANGES) entries.add(block);
    for (Block block : ModBlockGroups.MIXING_BOWLS) entries.add(block);
    entries.add(COOKING_POT);
    for (Block block : ModBlockGroups.DRYING_RACKS) entries.add(block);
    for (Block block : ModBlockGroups.SPICE_RACKS) entries.add(block);
    for (ModBlockGroups.PlantPair pair : ModBlockGroups.POTTED_PLANTS) entries.add(pair.plant());
  }
}