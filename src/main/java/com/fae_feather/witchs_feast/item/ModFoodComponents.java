package com.fae_feather.witchs_feast.item;

import com.fae_feather.witchs_feast.effect.ModEffects;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.FoodComponent;

public class ModFoodComponents {
  public static final FoodComponent AppleCiderPorkRoast = new FoodComponent.Builder().hunger(9).saturationModifier(0.9f)
      .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 3600), 1f)
      .alwaysEdible().meat().build();
  public static final FoodComponent FairySalad = new FoodComponent.Builder().hunger(6).saturationModifier(0.6f)
      .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 6000), 1f)
      .alwaysEdible().build();
  public static final FoodComponent HeartyLambStew = new FoodComponent.Builder().hunger(7).saturationModifier(0.6f)
      .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 2400), 1f)
      .alwaysEdible().meat().build();
  public static final FoodComponent HotDragonPie = new FoodComponent.Builder().hunger(7).saturationModifier(1f)
      .statusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 2400), 1f)
      .alwaysEdible().meat().build();
  public static final FoodComponent RoyalBounty = new FoodComponent.Builder().hunger(10).saturationModifier(1.5f)
      .statusEffect(new StatusEffectInstance(ModEffects.XP_BOOST, 1200), 1f)
      .alwaysEdible().build();
  public static final FoodComponent SavoryHandPie = new FoodComponent.Builder().hunger(9).saturationModifier(1f)
      .statusEffect(new StatusEffectInstance(StatusEffects.INSTANT_HEALTH, 1, 2), 1f)
      .alwaysEdible().meat().build();
  public static final FoodComponent RabbitPotPie = new FoodComponent.Builder().hunger(8).saturationModifier(0.6f)
      .statusEffect(new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 6000, 3), 1f)
      .alwaysEdible().meat().build();
  public static final FoodComponent RoastedStuffedChicken =
      new FoodComponent.Builder().hunger(8).saturationModifier(1.3f)
          .statusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 1800), 1f)
          .alwaysEdible().meat().build();
  public static final FoodComponent SeafoodSalad = new FoodComponent.Builder().hunger(7).saturationModifier(1f)
      .statusEffect(new StatusEffectInstance(StatusEffects.WATER_BREATHING, 9600), 1f)
      .alwaysEdible().meat().build();
  public static final FoodComponent SweetBerryCreamPie = new FoodComponent.Builder().hunger(8).saturationModifier(0.3f)
      .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 1200, 2), 1f)
      .alwaysEdible().build();

  public static final FoodComponent AppleCider = new FoodComponent.Builder().hunger(3).saturationModifier(0.2f)
      .build();
  public static final FoodComponent Celery = new FoodComponent.Builder().hunger(2).saturationModifier(0.5f)
      .build();
  public static final FoodComponent ChoppedApples = new FoodComponent.Builder().hunger(4).saturationModifier(0.3F)
      .build();
  public static final FoodComponent ChoppedBeef = new FoodComponent.Builder().hunger(3).saturationModifier(0.3F)
      .build();
  public static final FoodComponent ChoppedBeetroot = new FoodComponent.Builder().hunger(1).saturationModifier(0.6F)
      .build();
  public static final FoodComponent ChoppedBread = new FoodComponent.Builder().hunger(5).saturationModifier(0.6F)
      .build();
  public static final FoodComponent ChoppedCarrots = new FoodComponent.Builder().hunger(3).saturationModifier(0.6F)
      .build();
  public static final FoodComponent ChoppedCelery = new FoodComponent.Builder().hunger(2).saturationModifier(0.5f)
      .build();
  public static final FoodComponent ChoppedChicken = new FoodComponent.Builder().hunger(2).saturationModifier(0.3F)
      .build();
  public static final FoodComponent ChoppedCod = new FoodComponent.Builder().hunger(2).saturationModifier(0.1F)
      .build();
  public static final FoodComponent ChoppedGarlic = new FoodComponent.Builder().hunger(2).saturationModifier(0.2f)
      .build();
  public static final FoodComponent ChoppedLettuce = new FoodComponent.Builder().hunger(2).saturationModifier(0.3f)
      .build();
  public static final FoodComponent ChoppedMutton = new FoodComponent.Builder().hunger(2).saturationModifier(0.3F)
      .build();
  public static final FoodComponent ChoppedOnions = new FoodComponent.Builder().hunger(2).saturationModifier(0.2f)
      .build();
  public static final FoodComponent ChoppedParsnips = new FoodComponent.Builder().hunger(2).saturationModifier(0.5f)
      .build();
  public static final FoodComponent ChoppedPorkchop = new FoodComponent.Builder().hunger(3).saturationModifier(0.3F)
      .build();
  public static final FoodComponent ChoppedPotatoes = new FoodComponent.Builder().hunger(1).saturationModifier(0.3F)
      .build();
  public static final FoodComponent ChoppedRabbit = new FoodComponent.Builder().hunger(3).saturationModifier(0.3F)
      .build();
  public static final FoodComponent ChoppedSalmon = new FoodComponent.Builder().hunger(2).saturationModifier(0.1F)
      .build();
  public static final FoodComponent ChoppedTomatoes = new FoodComponent.Builder().hunger(3).saturationModifier(0.2f)
      .build();
  public static final FoodComponent GarlicClove = new FoodComponent.Builder().hunger(1).saturationModifier(0.1f)
      .build();
  public static final FoodComponent GarlicCloveRoasted = new FoodComponent.Builder().hunger(2).saturationModifier(0.2f)
      .build();
  public static final FoodComponent HotPepper = new FoodComponent.Builder().hunger(1).saturationModifier(0.5f)
      .build();
  public static final FoodComponent HotPepperSliced = new FoodComponent.Builder().hunger(1).saturationModifier(0.5f)
      .build();
  public static final FoodComponent Lettuce = new FoodComponent.Builder().hunger(2).saturationModifier(0.3f)
      .build();
  public static final FoodComponent MashedPotatoes = new FoodComponent.Builder().hunger(5).saturationModifier(0.6F)
      .build();
  public static final FoodComponent Onion = new FoodComponent.Builder().hunger(2).saturationModifier(0.2f)
      .build();
  public static final FoodComponent Parsnip = new FoodComponent.Builder().hunger(2).saturationModifier(0.5f)
      .build();
  public static final FoodComponent PumpkinSeedsRoasted = new FoodComponent.Builder().hunger(2).saturationModifier(0.4f)
      .build();
  public static final FoodComponent StrawberriesSliced = new FoodComponent.Builder().hunger(2).saturationModifier(0.1f)
      .build();
  public static final FoodComponent SquidTentacle = new FoodComponent.Builder().hunger(1).saturationModifier(0.2F)
      .build();
  public static final FoodComponent Strawberries = new FoodComponent.Builder().hunger(2).saturationModifier(0.1f)
      .build();
  public static final FoodComponent SunflowerKernels = new FoodComponent.Builder().hunger(1).saturationModifier(0.1f)
      .build();
  public static final FoodComponent SunflowerKernelsRoasted =
      new FoodComponent.Builder().hunger(2).saturationModifier(0.4f)
          .build();
  public static final FoodComponent SunflowerSeeds = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f)
      .build();
  public static final FoodComponent Tomato = new FoodComponent.Builder().hunger(3).saturationModifier(0.2f)
      .build();
  public static final FoodComponent TomatoPaste = new FoodComponent.Builder().hunger(2).saturationModifier(0.1f)
      .build();
  public static final FoodComponent WhippedCream =
      new FoodComponent.Builder().hunger(4).saturationModifier(0.2F).build();
}
