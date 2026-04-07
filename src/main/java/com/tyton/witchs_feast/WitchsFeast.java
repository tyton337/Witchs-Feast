package com.tyton.witchs_feast;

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
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WitchsFeast implements ModInitializer {
  public static final String MOD_ID = "witchs_feast";
  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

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

    LootTableEvents.MODIFY.register((resourceManager, lootManager,
                                     id, tableBuilder, source) -> {
      if (new Identifier("minecraft", "entities/squid").equals(id) ||
          new Identifier("minecraft", "entities/glow_squid").equals(id)) {
        LootPool.Builder poolBuilder = LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1)) // Drops 1 tentacle
            .conditionally(RandomChanceLootCondition.builder(0.5f)) // 50% drop rate
            .with(ItemEntry.builder(ModItems.SQUID_TENTACLE));

        tableBuilder.pool(poolBuilder);
      }
    });
  }
}