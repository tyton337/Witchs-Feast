package com.fae_feather.witchs_feast.util;

import com.fae_feather.witchs_feast.item.ModItems;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.minecraft.item.Item;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.KilledByPlayerLootCondition;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.condition.RandomChanceWithLootingLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.Set;

public final class ModLootTableModifiers {
  private ModLootTableModifiers() {
  }

  private static final Set<Identifier> SQUID_LOOT_TABLES = Set.of(
      new Identifier("minecraft", "entities/squid"),
      new Identifier("minecraft", "entities/glow_squid"));

  private static final Set<Identifier> ZOMBIE_LOOT_TABLES = Set.of(
      new Identifier("minecraft", "entities/zombie"),
      new Identifier("minecraft", "entities/husk"),
      new Identifier("minecraft", "entities/zombie_villager"));

  public static void modifyLootTables() {
    LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) -> {
      if (SQUID_LOOT_TABLES.contains(id)) {
        LootPool.Builder poolBuilder = LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1))
            .conditionally(RandomChanceLootCondition.builder(0.5f))
            .with(ItemEntry.builder(ModItems.SQUID_TENTACLE));

        tableBuilder.pool(poolBuilder);
      }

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
