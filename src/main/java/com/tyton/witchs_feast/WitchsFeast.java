package com.tyton.witchs_feast;

import com.tyton.witchs_feast.villager.ModTrades;
import com.tyton.witchs_feast.block.ModBlocks;
import com.tyton.witchs_feast.block.entity.ModBlockEntities;
import com.tyton.witchs_feast.effect.ModEffects;
import com.tyton.witchs_feast.effect.ModEffectsUtil;
import com.tyton.witchs_feast.item.ModItemGroups;
import com.tyton.witchs_feast.item.ModItems;
import com.tyton.witchs_feast.recipe.ModRecipes;
import com.tyton.witchs_feast.screen.ModScreenHandlers;
import com.tyton.witchs_feast.world.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.minecraft.item.Item;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.KilledByPlayerLootCondition;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.condition.RandomChanceWithLootingLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Set;

public class WitchsFeast implements ModInitializer {
  public static final String MOD_ID = "witchs_feast";
  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
  private static final Set<Identifier> ZOMBIE_LOOT_TABLES = Set.of(
      new Identifier("minecraft", "entities/zombie"),
      new Identifier("minecraft", "entities/husk"),
      new Identifier("minecraft", "entities/zombie_villager"));

  @Override
  public void onInitialize() {
    ModItems.registerModItems();
    ModRecipes.registerRecipes();
    ModBlocks.registerModBlocks();
    ModBlockEntities.registerBlockEntities();
    ModEffects.registerEffects();
    ModItemGroups.registerItemGroups();

    ModEffectsUtil.setupChickenJockeyEffect();
    ModEffectsUtil.setupFortuitousEffect();
    ModScreenHandlers.registerScreenHandlers();
    ModWorldGeneration.generateModWorldGen();
    ModTrades.registerTrades();

    LootTableEvents.MODIFY.register((resourceManager, lootManager,
                                     id, tableBuilder, source) -> {
      if (new Identifier("minecraft", "entities/squid").equals(id) ||
          new Identifier("minecraft", "entities/glow_squid").equals(id)) {
        LootPool.Builder poolBuilder = LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1))
            .conditionally(RandomChanceLootCondition.builder(0.5f))
            .with(ItemEntry.builder(ModItems.SQUID_TENTACLE));

        tableBuilder.pool(poolBuilder);
      }

      // Rare vegetable drops, mirroring vanilla's carrot/potato drop: player kill only,
      // 2.5% chance +1% per Looting level, one random vegetable.
      if (source.isBuiltin() && ZOMBIE_LOOT_TABLES.contains(id)) {
        LootPool.Builder poolBuilder = LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1))
            .conditionally(KilledByPlayerLootCondition.builder())
            .conditionally(RandomChanceWithLootingLootCondition.builder(0.025f, 0.01f));
        for (Item vegetable : List.of(ModItems.CELERY, ModItems.GARLIC, ModItems.HOT_PEPPER, ModItems.LETTUCE,
            ModItems.ONION, ModItems.PARSNIP, ModItems.TOMATO)) {
          poolBuilder.with(ItemEntry.builder(vegetable));
        }

        tableBuilder.pool(poolBuilder);
      }
    });
  }
}