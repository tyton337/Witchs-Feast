package com.tyton.witchs_feast.datagen;

import com.tyton.witchs_feast.block.ModBlocks;
import com.tyton.witchs_feast.block.custom.CeleryCropBlock;
import com.tyton.witchs_feast.block.custom.StrawberryCropBlock;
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
    addDrop(ModBlocks.COOKING_RANGE_BLOCK);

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

    BlockStatePropertyLootCondition.Builder fullyGrownCelery = BlockStatePropertyLootCondition.builder(ModBlocks.CELERY_CROP)
        .properties(StatePredicate.Builder.create().exactMatch(CeleryCropBlock.AGE, 7));
    this.addDrop(ModBlocks.CELERY_CROP, LootTable.builder()
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .with(ItemEntry.builder(ModItems.CELERY_SEEDS)))
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .conditionally(fullyGrownCelery)
            .with(ItemEntry.builder(ModItems.CELERY)
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f)))
                .apply(ApplyBonusLootFunction.binomialWithBonusCount(Enchantments.FORTUNE, 0.5714286f, 2))
            )
        )
    );

    BlockStatePropertyLootCondition.Builder fullyGrownHotPepper = BlockStatePropertyLootCondition.builder(ModBlocks.HOT_PEPPER_CROP)
        .properties(StatePredicate.Builder.create().exactMatch(CeleryCropBlock.AGE, 7));
    this.addDrop(ModBlocks.HOT_PEPPER_CROP, LootTable.builder()
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .with(ItemEntry.builder(ModItems.HOT_PEPPER_SEEDS)))
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .conditionally(fullyGrownHotPepper)
            .with(ItemEntry.builder(ModItems.HOT_PEPPER)
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f)))
                .apply(ApplyBonusLootFunction.binomialWithBonusCount(Enchantments.FORTUNE, 0.5714286f, 2))
            )
        )
    );

    BlockStatePropertyLootCondition.Builder fullyGrownLettuce = BlockStatePropertyLootCondition.builder(ModBlocks.LETTUCE_CROP)
        .properties(StatePredicate.Builder.create().exactMatch(CeleryCropBlock.AGE, 7));
    this.addDrop(ModBlocks.LETTUCE_CROP, LootTable.builder()
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .with(ItemEntry.builder(ModItems.LETTUCE_SEEDS)))
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .conditionally(fullyGrownLettuce)
            .with(ItemEntry.builder(ModItems.LETTUCE)
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f)))
                .apply(ApplyBonusLootFunction.binomialWithBonusCount(Enchantments.FORTUNE, 0.5714286f, 2))
            )
        )
    );

    BlockStatePropertyLootCondition.Builder fullyGrownOnion = BlockStatePropertyLootCondition.builder(ModBlocks.ONION_CROP)
        .properties(StatePredicate.Builder.create().exactMatch(CeleryCropBlock.AGE, 7));
    this.addDrop(ModBlocks.ONION_CROP, LootTable.builder()
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .with(ItemEntry.builder(ModItems.ONION_SEEDS)))
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .conditionally(fullyGrownOnion)
            .with(ItemEntry.builder(ModItems.ONION)
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f)))
                .apply(ApplyBonusLootFunction.binomialWithBonusCount(Enchantments.FORTUNE, 0.5714286f, 2))
            )
        )
    );

    BlockStatePropertyLootCondition.Builder fullyGrownParsnip = BlockStatePropertyLootCondition.builder(ModBlocks.PARSNIP_CROP)
        .properties(StatePredicate.Builder.create().exactMatch(TomatoCropBlock.AGE, 7));

    this.addDrop(ModBlocks.PARSNIP_CROP, LootTable.builder()
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .with(ItemEntry.builder(ModItems.PARSNIP)
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 4.0f))
                    .conditionally(fullyGrownParsnip))
                .apply(ApplyBonusLootFunction.binomialWithBonusCount(Enchantments.FORTUNE, 0.5714286f, 3)
                    .conditionally(fullyGrownParsnip))
            )
        )
    );

    BlockStatePropertyLootCondition.Builder fullyGrownStrawberry = BlockStatePropertyLootCondition.builder(ModBlocks.STRAWBERRY_CROP)
        .properties(StatePredicate.Builder.create().exactMatch(StrawberryCropBlock.AGE, 7));
    this.addDrop(ModBlocks.STRAWBERRY_CROP, LootTable.builder()
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .with(ItemEntry.builder(ModItems.STRAWBERRY_SEEDS)))
        .pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .conditionally(fullyGrownStrawberry)
            .with(ItemEntry.builder(ModItems.STRAWBERRIES)
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3.0f, 5.0f)))
                .apply(ApplyBonusLootFunction.binomialWithBonusCount(Enchantments.FORTUNE, 0.5714286f, 3))
            )
        )
    );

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
