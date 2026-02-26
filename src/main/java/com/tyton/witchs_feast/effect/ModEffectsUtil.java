package com.tyton.witchs_feast.effect;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.minecraft.block.Blocks;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.EntityPropertiesLootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.entity.EntityEffectPredicate;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import org.spongepowered.include.com.google.common.collect.ImmutableMap;

public class ModEffectsUtil {
  public static void setupChickenJockeyEffect() {
    //Chicken Jockey
    ServerLifecycleEvents.SERVER_STARTED.register(server -> {
      Scoreboard scoreboard = server.getScoreboard();
      if (scoreboard.getNullableObjective("jumps") == null) {
        // Use the proper identifier for 1.20.1 jump statistics
        scoreboard.addObjective("jumps",
            ScoreboardCriterion.getOrCreateStatCriterion("minecraft.custom:minecraft.jump").get(),
            Text.literal("jumps"),
            ScoreboardCriterion.RenderType.INTEGER);
      }
    });
    UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
      // Check if player has the effect and entity is a chicken
      if (!world.isClient() && player.hasStatusEffect(ModEffects.CHICKEN_JOCKEY)) {
        if (entity instanceof ChickenEntity chicken && !chicken.hasPassengers()) {
          player.startRiding(chicken);
          return ActionResult.SUCCESS;
        }
      }
      return ActionResult.PASS;
    });
  }

  public static void setupFortuitousEffect() {
    //Fortuitous
    LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) -> {
      if (id.equals(Blocks.DIAMOND_ORE.getLootTableId()) || id.equals(Blocks.DEEPSLATE_DIAMOND_ORE.getLootTableId())) {

        // 1.20.1: Create EffectData using ANY ranges for amplifier, duration, etc.
        // This signifies "we only care that the effect exists"
        EntityEffectPredicate.EffectData effectData = new EntityEffectPredicate.EffectData(
            NumberRange.IntRange.ANY, // Amplifier
            NumberRange.IntRange.ANY, // Duration
            null,                     // Ambient
            null                      // Visible
        );

        EntityEffectPredicate effectPredicate = new EntityEffectPredicate(
            ImmutableMap.of(ModEffects.FORTUITOUS, effectData)
        );

        tableBuilder.pool(LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS,
                EntityPredicate.Builder.create().effects(effectPredicate).build()))
            .with(ItemEntry.builder(Items.DIAMOND))
            // Adds bonus diamonds based on the player's Fortune level
            .apply(ApplyBonusLootFunction.oreDrops(Enchantments.FORTUNE))
        );
      }
    });
  }
}
