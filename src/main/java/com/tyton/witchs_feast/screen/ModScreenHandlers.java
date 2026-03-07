package com.tyton.witchs_feast.screen;

import com.tyton.witchs_feast.WitchsFeast;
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

  public static void registerScreenHandlers() {
    WitchsFeast.LOGGER.info("Registering Screen Handlers for " + WitchsFeast.MOD_ID);
  }
}
