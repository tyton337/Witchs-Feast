package com.tyton.witchs_feast.item;

import com.tyton.witchs_feast.WitchsFeast;
import com.tyton.witchs_feast.block.ModBlocks;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.AliasedBlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.lang.reflect.Field;


public class ModItems {
  public static final Item APPLE_CIDER_PORK_ROAST = registerItem("apple_cider_pork_roast",
      new Item(new FabricItemSettings().food(ModFoodComponents.AppleCiderPorkRoast)));
  public static final Item FAIRY_SALAD = registerItem("fairy_salad",
      new Item(new FabricItemSettings().food(ModFoodComponents.FairySalad)));
  public static final Item HEARTY_LAMB_STEW = registerItem("hearty_lamb_stew",
      new Item(new FabricItemSettings().food(ModFoodComponents.HeartyLambStew)));
  public static final Item HOT_DRAGON_PIE = registerItem("hot_dragon_pie",
      new Item(new FabricItemSettings().food(ModFoodComponents.HotDragonPie)));
  public static final Item ROYAL_BOUNTY = registerItem("royal_bounty",
      new Item(new FabricItemSettings().food(ModFoodComponents.RoyalBounty)));
  public static final Item RABBIT_POT_PIE = registerItem("rabbit_pot_pie",
      new Item(new FabricItemSettings().food(ModFoodComponents.RabbitPotPie)));
  public static final Item ROASTED_STUFFED_CHICKEN = registerItem("roasted_stuffed_chicken",
      new Item(new FabricItemSettings().food(ModFoodComponents.RoastedStuffedChicken)));
  public static final Item SAVORY_HAND_PIE = registerItem("savory_hand_pie",
      new Item(new FabricItemSettings().food(ModFoodComponents.SavoryHandPie)));
  public static final Item SEAFOOD_SALAD = registerItem("seafood_salad",
      new Item(new FabricItemSettings().food(ModFoodComponents.SeafoodSalad)));
  public static final Item SWEET_BERRY_CREAM_PIE = registerItem("sweet_berry_cream_pie",
      new Item(new FabricItemSettings().food(ModFoodComponents.SweetBerryCreamPie)));

  public static final Item APPLE_CIDER = registerItem("apple_cider",
      new Item(new FabricItemSettings().food(ModFoodComponents.AppleCider)));
  public static final Item CELERY = registerItem("celery",
      new Item(new FabricItemSettings().food(ModFoodComponents.Celery)));
  public static final Item CHOPPED_APPLES = registerItem("chopped_apples",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedApples)));
  public static final Item CHOPPED_BEEF = registerItem("chopped_beef",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedBeef)));
  public static final Item CHOPPED_BEETROOT = registerItem("chopped_beetroot",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedBeetroot)));
  public static final Item CHOPPED_BREAD = registerItem("chopped_bread",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedBread)));
  public static final Item CHOPPED_CARROTS = registerItem("chopped_carrots",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedCarrots)));
  public static final Item CHOPPED_CELERY = registerItem("chopped_celery",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedCelery)));
  public static final Item CHOPPED_CHICKEN = registerItem("chopped_chicken",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedChicken)));
  public static final Item CHOPPED_COD = registerItem("chopped_cod",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedCod)));
  public static final Item CHOPPED_GARLIC = registerItem("chopped_garlic",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedGarlic)));
  public static final Item CHOPPED_LETTUCE = registerItem("chopped_lettuce",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedLettuce)));
  public static final Item CHOPPED_MUTTON = registerItem("chopped_mutton",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedMutton)));
  public static final Item CHOPPED_ONIONS = registerItem("chopped_onions",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedOnions)));
  public static final Item CHOPPED_PARSNIPS = registerItem("chopped_parsnips",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedParsnips)));
  public static final Item CHOPPED_PORKCHOP = registerItem("chopped_porkchop",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedPorkchop)));
  public static final Item CHOPPED_POTATOES = registerItem("chopped_potatoes",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedPotatoes)));
  public static final Item CHOPPED_RABBIT = registerItem("chopped_rabbit",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedRabbit)));
  public static final Item CHOPPED_SALMON = registerItem("chopped_salmon",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedSalmon)));
  public static final Item CHOPPED_TOMATOES = registerItem("chopped_tomatoes",
      new Item(new FabricItemSettings().food(ModFoodComponents.ChoppedTomatoes)));
  public static final Item DOUGH = registerItem("dough", new Item(new FabricItemSettings()));
  public static final Item FLOUR = registerItem("flour", new Item(new FabricItemSettings()));
  public static final Item GARLIC = registerItem("garlic",
      new Item(new FabricItemSettings().food(ModFoodComponents.Garlic)));
  public static final Item HOT_PEPPER = registerItem("hot_pepper",
      new Item(new FabricItemSettings().food(ModFoodComponents.HotPepper)));
  public static final Item LETTUCE = registerItem("lettuce",
      new Item(new FabricItemSettings().food(ModFoodComponents.Lettuce)));
  public static final Item MASHED_POTATOES = registerItem("mashed_potatoes",
      new Item(new FabricItemSettings().food(ModFoodComponents.MashedPotatoes)));
  public static final Item ONION = registerItem("onion",
      new Item(new FabricItemSettings().food(ModFoodComponents.Onion)));
  public static final Item PARSNIP = registerItem("parsnip",
      new Item(new FabricItemSettings().food(ModFoodComponents.Parsnip)));
  public static final Item PUMPKIN_SEEDS_ROASTED = registerItem("pumpkin_seeds_roasted",
      new Item(new FabricItemSettings().food(ModFoodComponents.PumpkinSeedsRoasted)));
  public static final Item SLICED_HOT_PEPPER = registerItem("sliced_hot_pepper",
      new Item(new FabricItemSettings().food(ModFoodComponents.SlicedHotPepper)));
  public static final Item SLICED_STRAWBERRIES = registerItem("sliced_strawberries",
      new Item(new FabricItemSettings().food(ModFoodComponents.SlicedStrawberries)));
  public static final Item STRAWBERRIES = registerItem("strawberries",
      new Item(new FabricItemSettings().food(ModFoodComponents.Strawberries)));
  public static final Item SUNFLOWER_KERNELS = registerItem("sunflower_kernels",
      new Item(new FabricItemSettings().food(ModFoodComponents.SunflowerKernels)));
  public static final Item SUNFLOWER_KERNELS_ROASTED = registerItem("sunflower_kernels_roasted",
      new Item(new FabricItemSettings().food(ModFoodComponents.SunflowerKernelsRoasted)));
  public static final Item SUNFLOWER_SEEDS = registerItem("sunflower_seeds",
      new Item(new FabricItemSettings().food(ModFoodComponents.SunflowerSeeds)));
  public static final Item SQUID_TENTACLE = registerItem("squid_tentacle",
      new Item(new FabricItemSettings().food(ModFoodComponents.SquidTentacle)));
  public static final Item TOMATO = registerItem("tomato",
      new Item(new FabricItemSettings().food(ModFoodComponents.Tomato)));
  public static final Item TOMATO_PASTE = registerItem("tomato_paste",
      new Item(new FabricItemSettings().food(ModFoodComponents.TomatoPaste)));
  public static final Item TOMATO_SEEDS = registerItem("tomato_seeds",
      new AliasedBlockItem(ModBlocks.TOMATO_CROP, new FabricItemSettings()));
  public static final Item WHIPPED_CREAM = registerItem("whipped_cream",
      new Item(new FabricItemSettings().food(ModFoodComponents.WhippedCream)));

  static void addItemsToIngredientItemGroup(ItemGroup.Entries entries) {
    Field[] fields = ModItems.class.getFields();
    for (Field field : fields) {
      try {
        Object obj = field.get(null); // Get static field value
        if (obj instanceof Item item) {
          entries.add(item);
        }
      } catch (IllegalAccessException ignored) {

      }
    }
  }

  private static Item registerItem(String name, Item item) {
    return Registry.register(Registries.ITEM, new Identifier(WitchsFeast.MOD_ID, name), item);
  }

  public static void registerModItems() {
    WitchsFeast.LOGGER.info("Registering Mod Items for " + WitchsFeast.MOD_ID);
    ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(ModItems::addItemsToIngredientItemGroup);
  }
}
