package com.fae_feather.witchs_feast.effect;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.effect.custom.*;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEffects {
  public static final StatusEffect CARING = new CaringEffect();
  public static final StatusEffect CHICKEN_JOCKEY = new ChickenJockeyEffect();
  public static final StatusEffect FORTUITOUS = new FortuitousEffect();
  public static final StatusEffect PHOENIX_SOUL = new PhoenixSoulEffect();
  public static final StatusEffect PURIFY = new PurifyEffect();
  public static final StatusEffect MIDAS_TOUCH = new MidasTouchEffect();
  public static final StatusEffect REPEL_UNDEAD = new RepelEffect();
  public static final StatusEffect SILENT = new SilentEffect();
  public static final StatusEffect SWIMMING_IN_AIR = new SwimInAirEffect();
  public static final StatusEffect XP_BOOST = new XpBoostEffect();
  public static final StatusEffect BONE_MEAL = new BoneMealEffect();
  public static final StatusEffect WITCH = new RandomPotionEffect();

  private static void registerStatusEffect(String name, StatusEffect effect) {
    Registry.register(Registries.STATUS_EFFECT, new Identifier(WitchsFeast.MOD_ID, name), effect);
  }

  public static void registerEffects() {
    WitchsFeast.LOGGER.info("Registering Mod Effects for {}", WitchsFeast.MOD_ID);

    registerStatusEffect("bonemeal", BONE_MEAL);
    registerStatusEffect("caring", CARING);
    registerStatusEffect("chicken_jockey", CHICKEN_JOCKEY);
    registerStatusEffect("fortuitous", FORTUITOUS);
    registerStatusEffect("phoenix_soul", PHOENIX_SOUL);
    registerStatusEffect("purify_effect", PURIFY);
    registerStatusEffect("midas_touch", MIDAS_TOUCH);
    registerStatusEffect("repel_undead", REPEL_UNDEAD);
    registerStatusEffect("silent", SILENT);
    registerStatusEffect("swimming_in_air", SWIMMING_IN_AIR);
    registerStatusEffect("witch", WITCH);
    registerStatusEffect("xp_boost", XP_BOOST);
  }
}
