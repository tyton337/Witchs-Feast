package com.fae_feather.witchs_feast;

import com.fae_feather.witchs_feast.block.ModBlocks;
import com.fae_feather.witchs_feast.block.entity.ModBlockEntities;
import com.fae_feather.witchs_feast.effect.ModEffects;
import com.fae_feather.witchs_feast.effect.ModEffectsUtil;
import com.fae_feather.witchs_feast.item.ModItemGroups;
import com.fae_feather.witchs_feast.item.ModItems;
import com.fae_feather.witchs_feast.recipe.ModRecipes;
import com.fae_feather.witchs_feast.screen.ModScreenHandlers;
import com.fae_feather.witchs_feast.util.ModLootTableModifiers;
import com.fae_feather.witchs_feast.villager.ModTrades;
import com.fae_feather.witchs_feast.world.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;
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
    ModTrades.registerTrades();
    ModLootTableModifiers.modifyLootTables();
  }
}
