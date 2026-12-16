package com.fae_feather.witchs_feast.datagen;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.block.ModBlocks;
import com.fae_feather.witchs_feast.item.ModItems;
import com.fae_feather.witchs_feast.util.HerbUtil;
import com.fae_feather.witchs_feast.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.advancement.CriterionMerger;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.item.Item;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.function.Consumer;

public class ModAdvancementProvider extends FabricAdvancementProvider {
  public ModAdvancementProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generateAdvancement(Consumer<Advancement> consumer) {
    Advancement root = Advancement.Builder.create()
        .display(ModItems.TAB_ICON,
            Text.translatable("advancements.witchs_feast.root.title"),
            Text.translatable("advancements.witchs_feast.root.description"),
            new Identifier("minecraft", "textures/block/moss_block.png"),
            AdvancementFrame.TASK, false, false, false)
        .criterion("has_herb", InventoryChangedCriterion.Conditions.items(
            ItemPredicate.Builder.create().tag(ModTags.Items.HERBS).build()))
        .criterion("has_meal", InventoryChangedCriterion.Conditions.items(
            ItemPredicate.Builder.create().tag(ModTags.Items.MEALS).build()))
        .criteriaMerger(CriterionMerger.OR)
        .build(consumer, WitchsFeast.MOD_ID + ":root");

    Advancement.Builder.create()
        .parent(root)
        .display(ModItems.HEARTY_LAMB_STEW,
            Text.translatable("advancements.witchs_feast.cook_meal.title"),
            Text.translatable("advancements.witchs_feast.cook_meal.description"),
            null, AdvancementFrame.TASK, true, true, false)
        .criterion("has_meal", InventoryChangedCriterion.Conditions.items(
            ItemPredicate.Builder.create().tag(ModTags.Items.MEALS).build()))
        .build(consumer, WitchsFeast.MOD_ID + ":cook_meal");

    Advancement obtainHerb = Advancement.Builder.create()
        .parent(root)
        .display(ModBlocks.FAIRYBLOSSOM,
            Text.translatable("advancements.witchs_feast.obtain_herb.title"),
            Text.translatable("advancements.witchs_feast.obtain_herb.description"),
            null, AdvancementFrame.TASK, true, true, false)
        .criterion("has_herb", InventoryChangedCriterion.Conditions.items(
            ItemPredicate.Builder.create().tag(ModTags.Items.HERBS).build()))
        .build(consumer, WitchsFeast.MOD_ID + ":obtain_herb");

    for (String herb : HerbUtil.HERBS) {
      String slug = HerbUtil.slug(herb);
      Item herbItem = HerbUtil.getHerb(slug);
      Advancement.Builder.create()
          .parent(obtainHerb)
          .display(herbItem, herbItem.getName(), Text.empty(), null, AdvancementFrame.TASK, false, false, true)
          .criterion("has_" + slug, InventoryChangedCriterion.Conditions.items(herbItem))
          .build(consumer, HerbUtil.bookUnlockId(herb).toString());
    }
    Advancement cookHerbMeal = Advancement.Builder.create()
        .parent(obtainHerb)
        .display(ModItems.HERB_MEAL_VARIANTS.get("fairy_salad_fairyblossom"),
            Text.translatable("advancements.witchs_feast.cook_herb_meal.title"),
            Text.translatable("advancements.witchs_feast.cook_herb_meal.description"),
            null, AdvancementFrame.GOAL, true, true, false)
        .criterion("has_herb_meal", InventoryChangedCriterion.Conditions.items(
            ItemPredicate.Builder.create().tag(ModTags.Items.HERB_MEALS).build()))
        .build(consumer, WitchsFeast.MOD_ID + ":cook_herb_meal");

    for (String pairing : SIGNATURE_PAIRINGS) {
      Advancement.Builder.create()
          .parent(cookHerbMeal)
          .display(ModItems.HERB_MEAL_VARIANTS.get(pairing),
              Text.translatable("advancements.witchs_feast." + pairing + ".title"),
              Text.translatable("advancements.witchs_feast." + pairing + ".description"),
              null, AdvancementFrame.GOAL, true, true, true)
          .criterion("has_" + pairing, InventoryChangedCriterion.Conditions.items(
              ModItems.HERB_MEAL_VARIANTS.get(pairing)))
          .build(consumer, WitchsFeast.MOD_ID + ":" + pairing);
    }
  }

  private static final List<String> SIGNATURE_PAIRINGS = List.of(
      "apple_cider_pork_roast_crystal_cluster",
      "savory_hand_pie_far_realm_fern",
      "fairy_salad_fairyblossom",
      "royal_bounty_netherthorn",
      "rabbit_pot_pie_skulkbud",
      "roasted_stuffed_chicken_cloudtop_hedge",
      "hot_dragon_pie_rimestar",
      "hearty_lamb_stew_witches_tongue",
      "seafood_salad_sirens_lure",
      "sweet_berry_cream_pie_corpse_grace");
}
