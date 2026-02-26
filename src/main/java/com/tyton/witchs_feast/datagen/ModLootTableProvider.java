package com.tyton.witchs_feast.datagen;

import com.tyton.witchs_feast.block.ModBlocks;
import com.tyton.witchs_feast.block.custom.TomatoCropBlock;
import com.tyton.witchs_feast.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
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

public class ModLootTableProvider extends FabricBlockLootTableProvider {
  public ModLootTableProvider(FabricDataOutput dataOutput) {
    super(dataOutput);
  }

  @Override
  public void generate() {
    BlockStatePropertyLootCondition.Builder fullyGrownTomato = BlockStatePropertyLootCondition.builder(ModBlocks.TOMATO_CROP)
        .properties(StatePredicate.Builder.create().exactMatch(TomatoCropBlock.AGE, 7));
    this.addDrop(ModBlocks.TOMATO_CROP, LootTable.builder()
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .with(ItemEntry.builder(ModItems.TOMATO_SEEDS)))
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .conditionally(fullyGrownTomato)
            .with(ItemEntry.builder(ModItems.TOMATO)
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f)))
                .apply(ApplyBonusLootFunction.binomialWithBonusCount(Enchantments.FORTUNE, 0.5714286f, 2))
            )
        )
    );
  }
}
