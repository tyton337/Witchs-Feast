package com.tyton.witchs_feast.datagen;

import com.tyton.witchs_feast.block.ModBlocks;
import com.tyton.witchs_feast.block.custom.*;
import com.tyton.witchs_feast.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.StatePredicate;
import org.jetbrains.annotations.Nullable;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
  public ModLootTableProvider(FabricDataOutput dataOutput) {
    super(dataOutput);
  }

  @Override
  public void generate() {
    addDrop(ModBlocks.BLACK_BRICK_COOKING_RANGE);
    addDrop(ModBlocks.RED_BRICK_COOKING_RANGE);
    addDrop(ModBlocks.SAND_BRICK_COOKING_RANGE);
    addDrop(ModBlocks.STONE_BRICK_COOKING_RANGE);
    addDrop(ModBlocks.WHITE_BRICK_COOKING_RANGE);

    //Cutting Boards
    addDrop(ModBlocks.ACACIA_CUTTING_BOARD);
    addDrop(ModBlocks.BAMBOO_CUTTING_BOARD);
    addDrop(ModBlocks.BIRCH_CUTTING_BOARD);
    addDrop(ModBlocks.CHERRY_CUTTING_BOARD);
    addDrop(ModBlocks.CRIMSON_CUTTING_BOARD);
    addDrop(ModBlocks.DARK_OAK_CUTTING_BOARD);
    addDrop(ModBlocks.JUNGLE_CUTTING_BOARD);
    addDrop(ModBlocks.MANGROVE_CUTTING_BOARD);
    addDrop(ModBlocks.OAK_CUTTING_BOARD);
    addDrop(ModBlocks.SPRUCE_CUTTING_BOARD);
    addDrop(ModBlocks.WARPED_CUTTING_BOARD);

    //Mortars
    addDrop(ModBlocks.ANDESITE_MORTAR);
    addDrop(ModBlocks.BASALT_MORTAR);
    addDrop(ModBlocks.BLACKSTONE_MORTAR);
    addDrop(ModBlocks.DARK_PRISMARINE_MORTAR);
    addDrop(ModBlocks.DEEPSLATE_MORTAR);
    addDrop(ModBlocks.DIORITE_MORTAR);
    addDrop(ModBlocks.ENDSTONE_MORTAR);
    addDrop(ModBlocks.GRANITE_MORTAR);
    addDrop(ModBlocks.OBSIDIAN_MORTAR);
    addDrop(ModBlocks.PRISMARINE_MORTAR);
    addDrop(ModBlocks.QUARTZ_MORTAR);
    addDrop(ModBlocks.STONE_MORTAR);
    addDrop(ModBlocks.TUFF_MORTAR);

    addDrop(ModBlocks.FAR_REALM_FERN);
    addPottedPlantDrops(ModBlocks.POTTED_FAR_REALM_FERN);
    addDrop(ModBlocks.FAIRYBLOSSOM);
    addPottedPlantDrops(ModBlocks.POTTED_FAIRYBLOSSOM);
    addDrop(ModBlocks.NETHERTHORN);
    addPottedPlantDrops(ModBlocks.POTTED_NETHERTHORN);
    addDrop(ModBlocks.SKULKBUD);
    addPottedPlantDrops(ModBlocks.POTTED_SKULKBUD);
    addDrop(ModBlocks.CLOUDTOP_HEDGE);
    addPottedPlantDrops(ModBlocks.POTTED_CLOUDTOP_HEDGE);
    addDrop(ModBlocks.RIMESTAR);
    addPottedPlantDrops(ModBlocks.POTTED_RIMESTAR);
    addDrop(ModBlocks.CRYSTAL_CLUSTER);
    addPottedPlantDrops(ModBlocks.POTTED_CRYSTAL_CLUSTER);
    addDrop(ModBlocks.WITCHES_TONGUE);
    addPottedPlantDrops(ModBlocks.POTTED_WITCHES_TONGUE);
    addDrop(ModBlocks.SIRENS_LURE);
    addPottedPlantDrops(ModBlocks.POTTED_SIRENS_LURE);
    addDrop(ModBlocks.CORPSE_GRACE);
    addPottedPlantDrops(ModBlocks.POTTED_CORPSE_GRACE);

    addDrop(ModBlocks.CELERY_CROP, cropDrop(ModBlocks.CELERY_CROP, ModItems.CELERY_SEEDS,
        ModItems.CELERY, CeleryCropBlock.AGE, 7, 1, 2, 2));
    addDrop(ModBlocks.HOT_PEPPER_CROP, cropDrop(ModBlocks.HOT_PEPPER_CROP, ModItems.HOT_PEPPER_SEEDS,
        ModItems.HOT_PEPPER, HotPepperCropBlock.AGE,  7, 1, 2, 2));
    addDrop(ModBlocks.LETTUCE_CROP, cropDrop(ModBlocks.LETTUCE_CROP, ModItems.LETTUCE_SEEDS,
        ModItems.LETTUCE, LettuceCropBlock.AGE, 7, 1, 2, 2));
    addDrop(ModBlocks.ONION_CROP, cropDrop(ModBlocks.ONION_CROP, ModItems.ONION_SEEDS,
        ModItems.ONION, OnionCropBlock.AGE,   7, 1, 2, 2));
    addDrop(ModBlocks.STRAWBERRY_CROP, cropDrop(ModBlocks.STRAWBERRY_CROP, ModItems.STRAWBERRY_SEEDS,
        ModItems.STRAWBERRIES,  StrawberryCropBlock.AGE, 7, 3, 5, 3));
    addDrop(ModBlocks.TOMATO_CROP,  cropDrop(ModBlocks.TOMATO_CROP,  ModItems.TOMATO_SEEDS,
        ModItems.TOMATO, TomatoCropBlock.AGE,  8, 1, 2, 2));
    addDrop(ModBlocks.PARSNIP_CROP, cropDrop(ModBlocks.PARSNIP_CROP, null,
        ModItems.PARSNIP, TomatoCropBlock.AGE, 7, 1, 4, 3));
  }

  private LootTable.Builder cropDrop(Block crop, @Nullable net.minecraft.item.Item seeds,
                                     net.minecraft.item.Item produce,
                                     net.minecraft.state.property.IntProperty ageProperty, int maxAge,
                                     float minCount, float maxCount, int bonusCount) {
    BlockStatePropertyLootCondition.Builder fullyGrown = BlockStatePropertyLootCondition.builder(crop)
        .properties(StatePredicate.Builder.create().exactMatch(ageProperty, maxAge));
    LootTable.Builder table = LootTable.builder();
    if (seeds != null) {
      table.pool(LootPool.builder()
          .rolls(ConstantLootNumberProvider.create(1.0f))
          .with(ItemEntry.builder(seeds)));
    }
    table.pool(LootPool.builder()
        .rolls(ConstantLootNumberProvider.create(1.0f))
        .conditionally(fullyGrown)
        .with(ItemEntry.builder(produce)
            .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(minCount, maxCount)))
            .apply(ApplyBonusLootFunction.binomialWithBonusCount(Enchantments.FORTUNE, 0.5714286f, bonusCount))
        )
    );
    return table;
  }
}
