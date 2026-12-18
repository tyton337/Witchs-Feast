package com.fae_feather.witchs_feast.util;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.block.ModBlocks;
import com.fae_feather.witchs_feast.effect.ModEffects;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class HerbUtil {
  public static List<String> HERBS = List.of("Far Realm Fern", "Fairyblossom", "Netherthorn", "Skulkbud",
      "Cloudtop Hedge", "Rimestar", "Crystal Cluster", "Witches' Tongue", "Siren's Lure", "Corpse Grace");

  public static final Map<String, Item> DRIED_HERBS = new LinkedHashMap<>();
  public static final Map<String, Item> GROUND_HERBS = new LinkedHashMap<>();

  public static String slug(String herb) {
    return herb.toLowerCase().replace("'", "").replace("\u2019", "").replace(" ", "_");
  }

  public static final String BOOK_UNLOCK_FOLDER = "herb_unlocks/";

  public static Identifier bookUnlockId(String herb) {
    return new Identifier(WitchsFeast.MOD_ID, BOOK_UNLOCK_FOLDER + slug(herb));
  }

  public static boolean isBookUnlock(Identifier id) {
    return id.getNamespace().equals(WitchsFeast.MOD_ID) && id.getPath().startsWith(BOOK_UNLOCK_FOLDER);
  }

  public static Identifier dryingModelId(String herb) {
    return new Identifier(WitchsFeast.MOD_ID, "item/" + slug(herb) + "_drying");
  }

  public static List<Identifier> rackModelIds() {
    return HERBS.stream().map(HerbUtil::dryingModelId).toList();
  }

  public static String herbOf(Item item) {
    for (String herb : HERBS) {
      if (item == getHerb(slug(herb)) || item == DRIED_HERBS.get(herb) || item == GROUND_HERBS.get(herb)) {
        return herb;
      }
    }
    return null;
  }

  public static String groundHerbName(Item item) {
    for (Map.Entry<String, Item> entry : GROUND_HERBS.entrySet()) {
      if (entry.getValue() == item) return entry.getKey();
    }
    return null;
  }

  public static FoodComponent appendEffect(String herb, String meal, FoodComponent base) {
    FoodComponent.Builder builder = new FoodComponent.Builder()
        .hunger(base.getHunger())
        .saturationModifier(base.getSaturationModifier());

    base.getStatusEffects().forEach(pair -> builder.statusEffect(pair.getFirst(), pair.getSecond()));
    List<StatusEffectInstance> newEffects = getEffects(herb, meal);
    for (StatusEffectInstance newEffect : newEffects) builder.statusEffect(newEffect, 1.0f);
    if (base.isAlwaysEdible()) builder.alwaysEdible();
    if (base.isMeat()) builder.meat();
    if (base.isSnack()) builder.snack();

    return builder.build();
  }

  private static List<StatusEffectInstance> getEffects(String herb, String meal) {
    List<StatusEffectInstance> effects = new ArrayList<>();
    switch (herb) {
      case "Far Realm Fern" -> {
        if (meal.equals("Savory Hand Pie")) effects.add(new StatusEffectInstance(ModEffects.SILENT, 2700));
        effects.add(new StatusEffectInstance(StatusEffects.INVISIBILITY, 2700));
      }
      case "Fairyblossom" -> {
        if (meal.equals("Fairy Salad")) effects.add(new StatusEffectInstance(ModEffects.SWIMMING_IN_AIR, 1200));
        effects.add(new StatusEffectInstance(ModEffects.BONE_MEAL, 1, 0, false, false, false));
      }
      case "Netherthorn" -> {
        if (meal.equals("Royal Bounty")) effects.add(new StatusEffectInstance(StatusEffects.HERO_OF_THE_VILLAGE, 600));
        effects.add(new StatusEffectInstance(ModEffects.MIDAS_TOUCH, 600));
      }
      case "Skulkbud" -> {
        if (meal.equals("Rabbit Pot Pie")) effects.add(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 2700));
        effects.add(new StatusEffectInstance(StatusEffects.LUCK, 1200));
      }
      case "Cloudtop Hedge" -> {
        if (meal.equals("Roasted Stuffed Chicken"))
          effects.add(new StatusEffectInstance(ModEffects.CHICKEN_JOCKEY, 1200));
        effects.add(new StatusEffectInstance(StatusEffects.SLOW_FALLING, 1200));
      }
      case "Rimestar" -> {
        if (meal.equals("Hot Dragon Pie")) effects.add(new StatusEffectInstance(ModEffects.PHOENIX_SOUL, 3600));
        effects.add(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 1200));
      }
      case "Crystal Cluster" -> {
        if (meal.equals("Apple Cider Pork Roast")) effects.add(new StatusEffectInstance(ModEffects.FORTUITOUS, 1200));
        effects.add(new StatusEffectInstance(StatusEffects.GLOWING, 3600));
      }
      case "Witches' Tongue" -> {
        if (meal.equals("Hearty Lamb Stew"))
          effects.add(new StatusEffectInstance(ModEffects.WITCH, 1, 0, false, false, false));
        effects.add(new StatusEffectInstance(ModEffects.PURIFY, 1, 0, false, false, false));
      }
      case "Siren's Lure" -> {
        if (meal.equals("Seafood Salad")) effects.add(new StatusEffectInstance(StatusEffects.CONDUIT_POWER, 2700));
        effects.add(new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE, 1200));
      }
      case "Corpse Grace" -> {
        if (meal.equals("Sweet Berry Cream Pie")) effects.add(new StatusEffectInstance(ModEffects.CARING, 600));
        effects.add(new StatusEffectInstance(ModEffects.REPEL_UNDEAD, 2700));
      }
    }
    return effects;
  }

  public static Item getHerb(String id) {
    return switch (id) {
      case "far_realm_fern" -> ModBlocks.FAR_REALM_FERN.asItem();
      case "fairyblossom" -> ModBlocks.FAIRYBLOSSOM.asItem();
      case "netherthorn" -> ModBlocks.NETHERTHORN.asItem();
      case "skulkbud" -> ModBlocks.SKULKBUD.asItem();
      case "cloudtop_hedge" -> ModBlocks.CLOUDTOP_HEDGE.asItem();
      case "rimestar" -> ModBlocks.RIMESTAR.asItem();
      case "crystal_cluster" -> ModBlocks.CRYSTAL_CLUSTER.asItem();
      case "witches_tongue" -> ModBlocks.WITCHES_TONGUE.asItem();
      case "sirens_lure" -> ModBlocks.SIRENS_LURE.asItem();
      case "corpse_grace" -> ModBlocks.CORPSE_GRACE.asItem();
      default -> null;
    };
  }
}
