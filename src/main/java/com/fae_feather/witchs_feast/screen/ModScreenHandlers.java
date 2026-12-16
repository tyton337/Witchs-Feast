package com.fae_feather.witchs_feast.screen;

import com.fae_feather.witchs_feast.WitchsFeast;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class ModScreenHandlers {
  public static final ScreenHandlerType<CookingRangeScreenHandler> COOKING_RANGE_SCREEN_HANDLER =
      Registry.register(Registries.SCREEN_HANDLER, new Identifier(WitchsFeast.MOD_ID, "cooking_food_in_range"),
          new ExtendedScreenHandlerType<>(CookingRangeScreenHandler::new));
  public static final ScreenHandlerType<CuttingBoardScreenHandler> CUTTING_BOARD_SCREEN_HANDLER =
      Registry.register(Registries.SCREEN_HANDLER, new Identifier(WitchsFeast.MOD_ID, "chopping_food"),
          new ExtendedScreenHandlerType<>(CuttingBoardScreenHandler::new));
  public static final ScreenHandlerType<MortarScreenHandler> MORTAR_SCREEN_HANDLER =
      Registry.register(Registries.SCREEN_HANDLER, new Identifier(WitchsFeast.MOD_ID, "grinding_food"),
          new ExtendedScreenHandlerType<>(MortarScreenHandler::new));
  public static final ScreenHandlerType<CookingPotScreenHandler> COOKING_POT_SCREEN_HANDLER =
      Registry.register(Registries.SCREEN_HANDLER, new Identifier(WitchsFeast.MOD_ID, "boiling_food"),
          new ExtendedScreenHandlerType<>(CookingPotScreenHandler::new));
  public static final ScreenHandlerType<MixingBowlScreenHandler> MIXING_BOWL_SCREEN_HANDLER =
      Registry.register(Registries.SCREEN_HANDLER, new Identifier(WitchsFeast.MOD_ID, "mixing_food"),
          new ExtendedScreenHandlerType<>(MixingBowlScreenHandler::new));
  public static final ScreenHandlerType<DryingRackScreenHandler> DRYING_RACK_SCREEN_HANDLER =
      Registry.register(Registries.SCREEN_HANDLER, new Identifier(WitchsFeast.MOD_ID, "drying_herbs"),
          new ExtendedScreenHandlerType<>(DryingRackScreenHandler::new));

  public static final ScreenHandlerType<SpiceRackScreenHandler> SPICE_RACK_SCREEN_HANDLER =
      Registry.register(Registries.SCREEN_HANDLER, new Identifier(WitchsFeast.MOD_ID, "storing_spices"),
          new ExtendedScreenHandlerType<>(SpiceRackScreenHandler::new));

  public static void registerScreenHandlers() {
    WitchsFeast.LOGGER.info("Registering Screen Handlers for {}", WitchsFeast.MOD_ID);
  }
}
