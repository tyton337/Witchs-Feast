package com.fae_feather.witchs_feast.datagen;

import com.fae_feather.witchs_feast.block.ModBlockGroups;
import com.fae_feather.witchs_feast.block.ModBlocks;
import com.fae_feather.witchs_feast.block.custom.*;
import com.fae_feather.witchs_feast.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.condition.SurvivesExplosionLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.StatePredicate;
import org.jetbrains.annotations.Nullable;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
  private static final float SHEARS_DOUBLE_DROP_CHANCE = 0.125f;

  public ModLootTableProvider(FabricDataOutput dataOutput) {
    super(dataOutput);
  }

  @Override
  public void generate() {
    ModBlockGroups.COOKING_RANGES.forEach(this::addDrop);
    ModBlockGroups.CUTTING_BOARDS.forEach(this::addDrop);
    ModBlockGroups.MORTARS.forEach(this::addDrop);
    ModBlockGroups.MIXING_BOWLS.forEach(this::addDrop);
    addDrop(ModBlocks.COOKING_POT);
    ModBlockGroups.DRYING_RACKS.forEach(this::addDrop);
    ModBlockGroups.SPICE_RACKS.forEach(this::addDrop);

    for (ModBlockGroups.PlantPair pair : ModBlockGroups.POTTED_PLANTS) {
      if (pair.plant() instanceof HabitatFlowerBlock) {
        addDrop(pair.plant(), shearsBonusDrop(pair.plant()));
      } else {
        addDrop(pair.plant());
      }
      addPottedPlantDrops(pair.potted());
    }

    addDrop(ModBlocks.CELERY_CROP, cropDrop(ModBlocks.CELERY_CROP, ModItems.CELERY_SEEDS,
        ModItems.CELERY, CeleryCropBlock.AGE, 7, 1, 2, 2));
    addDrop(ModBlocks.GARLIC_CROP, cropDrop(ModBlocks.GARLIC_CROP, ModItems.GARLIC_CLOVE,
        ModItems.GARLIC, GarlicCropBlock.AGE, 7, 1, 2, 2));
    addDrop(ModBlocks.HOT_PEPPER_CROP, cropDrop(ModBlocks.HOT_PEPPER_CROP, ModItems.HOT_PEPPER_SEEDS,
        ModItems.HOT_PEPPER, HotPepperCropBlock.AGE, 7, 1, 2, 2));
    addDrop(ModBlocks.LETTUCE_CROP, cropDrop(ModBlocks.LETTUCE_CROP, ModItems.LETTUCE_SEEDS,
        ModItems.LETTUCE, LettuceCropBlock.AGE, 7, 1, 2, 2));
    addDrop(ModBlocks.ONION_CROP, cropDrop(ModBlocks.ONION_CROP, ModItems.ONION_SEEDS,
        ModItems.ONION, OnionCropBlock.AGE, 7, 1, 2, 2));
    addDrop(ModBlocks.STRAWBERRY_CROP, cropDrop(ModBlocks.STRAWBERRY_CROP, ModItems.STRAWBERRY_SEEDS,
        ModItems.STRAWBERRIES, StrawberryCropBlock.AGE, 7, 3, 5, 3));
    addDrop(ModBlocks.TOMATO_CROP, cropDrop(ModBlocks.TOMATO_CROP, ModItems.TOMATO_SEEDS,
        ModItems.TOMATO, TomatoCropBlock.AGE, 8, 1, 2, 2));
    addDrop(ModBlocks.PARSNIP_CROP, cropDrop(ModBlocks.PARSNIP_CROP, null,
        ModItems.PARSNIP, TomatoCropBlock.AGE, 7, 1, 4, 3));
  }

  private LootTable.Builder shearsBonusDrop(Block plant) {
    return LootTable.builder().pool(LootPool.builder()
        .rolls(ConstantLootNumberProvider.create(1.0f))
        .conditionally(SurvivesExplosionLootCondition.builder())
        .with(ItemEntry.builder(plant)
            .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(2.0f))
                .conditionally(WITH_SHEARS)
                .conditionally(RandomChanceLootCondition.builder(SHEARS_DOUBLE_DROP_CHANCE)))));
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