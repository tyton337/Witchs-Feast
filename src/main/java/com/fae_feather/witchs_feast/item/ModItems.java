package com.fae_feather.witchs_feast.item;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.block.ModBlocks;
import com.fae_feather.witchs_feast.item.custom.HerbMealItem;
import com.fae_feather.witchs_feast.item.custom.KnifeItem;
import com.fae_feather.witchs_feast.util.HerbUtil;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.util.DyeColor;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class ModItems {
  private static boolean initialized = false;
  public static final Map<String, HerbMealItem> HERB_MEAL_VARIANTS = new LinkedHashMap<>();
  public static final List<String> mealNames = List.of("Apple Cider Pork Roast", "Fairy Salad",
      "Hearty Lamb Stew", "Hot Dragon Pie", "Rabbit Pot Pie", "Roasted Stuffed Chicken",
      "Royal Bounty", "Savory Hand Pie", "Seafood Salad", "Sweet Berry Cream Pie");
  public static final Item TAB_ICON = registerItem("tab_icon", new Item(new FabricItemSettings()));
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
  public static final Item CELERY_SEEDS = registerItem("celery_seeds",
      new AliasedBlockItem(ModBlocks.CELERY_CROP, new FabricItemSettings()));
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
  public static final Item GARLIC = registerItem("garlic", new Item(new FabricItemSettings()));
  public static final Item GARLIC_CLOVE = registerItem("garlic_clove",
      new AliasedBlockItem(ModBlocks.GARLIC_CROP, new FabricItemSettings().food(ModFoodComponents.GarlicClove)));
  public static final Item GARLIC_CLOVE_ROASTED = registerItem("garlic_clove_roasted",
      new Item(new FabricItemSettings().food(ModFoodComponents.GarlicCloveRoasted)));
  public static final Item HOT_PEPPER = registerItem("hot_pepper",
      new Item(new FabricItemSettings().food(ModFoodComponents.HotPepper)));
  public static final Item HOT_PEPPER_SEEDS = registerItem("hot_pepper_seeds",
      new AliasedBlockItem(ModBlocks.HOT_PEPPER_CROP, new FabricItemSettings()));
  public static final Item HOT_PEPPER_SLICED = registerItem("hot_pepper_sliced",
      new Item(new FabricItemSettings().food(ModFoodComponents.HotPepperSliced)));
  public static final Item LETTUCE = registerItem("lettuce",
      new Item(new FabricItemSettings().food(ModFoodComponents.Lettuce)));
  public static final Item LETTUCE_SEEDS = registerItem("lettuce_seeds",
      new AliasedBlockItem(ModBlocks.LETTUCE_CROP, new FabricItemSettings()));
  public static final Item MASHED_POTATOES = registerItem("mashed_potatoes",
      new Item(new FabricItemSettings().food(ModFoodComponents.MashedPotatoes)));
  public static final Item ONION = registerItem("onion",
      new Item(new FabricItemSettings().food(ModFoodComponents.Onion)));
  public static final Item ONION_SEEDS = registerItem("onion_seeds",
      new AliasedBlockItem(ModBlocks.ONION_CROP, new FabricItemSettings()));
  public static final Item PARSNIP = registerItem("parsnip",
      new AliasedBlockItem(ModBlocks.PARSNIP_CROP, new FabricItemSettings().food(ModFoodComponents.Parsnip)));
  public static final Item PUMPKIN_SEEDS_ROASTED = registerItem("pumpkin_seeds_roasted",
      new Item(new FabricItemSettings().food(ModFoodComponents.PumpkinSeedsRoasted)));
  public static final Item STRAWBERRIES = registerItem("strawberries",
      new Item(new FabricItemSettings().food(ModFoodComponents.Strawberries)));
  public static final Item STRAWBERRY_SEEDS = registerItem("strawberry_seeds",
      new AliasedBlockItem(ModBlocks.STRAWBERRY_CROP, new FabricItemSettings()));
  public static final Item STRAWBERRIES_SLICED = registerItem("strawberries_sliced",
      new Item(new FabricItemSettings().food(ModFoodComponents.StrawberriesSliced)));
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

  public static final Item WOOD_KNIFE = registerItem("wooden_knife",
      new KnifeItem(ModToolMaterials.WOOD_KNIFE, 2, -2, new FabricItemSettings()));
  public static final Item STONE_KNIFE = registerItem("stone_knife",
      new KnifeItem(ModToolMaterials.STONE_KNIFE, 2, -2, new FabricItemSettings()));
  public static final Item COPPER_KNIFE = registerItem("copper_knife",
      new KnifeItem(ModToolMaterials.COPPER_KNIFE, 2, -2, new FabricItemSettings()));
  public static final Item IRON_KNIFE = registerItem("iron_knife",
      new KnifeItem(ModToolMaterials.IRON_KNIFE, 2, -2, new FabricItemSettings()));
  public static final Item GOLDEN_KNIFE = registerItem("golden_knife",
      new KnifeItem(ModToolMaterials.GOLD_KNIFE, 2, -2, new FabricItemSettings()));
  public static final Item DIAMOND_KNIFE = registerItem("diamond_knife",
      new KnifeItem(ModToolMaterials.DIAMOND_KNIFE, 2, -2, new FabricItemSettings()));
  public static final Item NETHERITE_KNIFE = registerItem("netherite_knife",
      new KnifeItem(ModToolMaterials.NETHERITE_KNIFE, 2, -2, new FabricItemSettings()));

  public static final Item ANDESITE_PESTLE = registerItem("andesite_pestle", new Item(new FabricItemSettings()));
  public static final Item BASALT_PESTLE = registerItem("basalt_pestle", new Item(new FabricItemSettings()));
  public static final Item BLACKSTONE_PESTLE = registerItem("blackstone_pestle", new Item(new FabricItemSettings()));
  public static final Item DARK_PRISMARINE_PESTLE = registerItem("dark_prismarine_pestle",
      new Item(new FabricItemSettings()));
  public static final Item DEEPSLATE_PESTLE = registerItem("deepslate_pestle", new Item(new FabricItemSettings()));
  public static final Item DIORITE_PESTLE = registerItem("diorite_pestle", new Item(new FabricItemSettings()));
  public static final Item ENDSTONE_PESTLE = registerItem("endstone_pestle", new Item(new FabricItemSettings()));
  public static final Item GRANITE_PESTLE = registerItem("granite_pestle", new Item(new FabricItemSettings()));
  public static final Item OBSIDIAN_PESTLE = registerItem("obsidian_pestle", new Item(new FabricItemSettings()));
  public static final Item PRISMARINE_PESTLE = registerItem("prismarine_pestle", new Item(new FabricItemSettings()));
  public static final Item QUARTZ_PESTLE = registerItem("quartz_pestle", new Item(new FabricItemSettings()));
  public static final Item STONE_PESTLE = registerItem("stone_pestle", new Item(new FabricItemSettings()));
  public static final Item TUFF_PESTLE = registerItem("tuff_pestle", new Item(new FabricItemSettings()));
  public static final Item WHISK = registerItem("whisk", new Item(new FabricItemSettings()));
  public static final Item COOKING_SPOON = registerItem("cooking_spoon", new Item(new FabricItemSettings()));

  public static final Map<DyeColor, Item> WITCH_HATS = registerWitchsRaiments("witch_hat", ArmorItem.Type.HELMET);
  public static final Map<DyeColor, Item> WITCH_ROBES = registerWitchsRaiments("witch_robe", ArmorItem.Type.CHESTPLATE);
  public static final Map<DyeColor, Item> WITCH_TROUSERS = registerWitchsRaiments("witch_trousers", ArmorItem.Type.LEGGINGS);
  public static final Map<DyeColor, Item> WITCH_BOOTS = registerWitchsRaiments("witch_boots", ArmorItem.Type.BOOTS);
  public static final List<Item> WITCHS_RAIMENTS = Arrays.stream(DyeColor.values())
      .flatMap(color -> witchsRaiments(color).stream()).toList();

  static void addItemsToIngredientItemGroup(ItemGroup.Entries entries) {
    Field[] fields = ModItems.class.getFields();
    for (Field field : fields) {
      try {
        Object obj = field.get(null);
        if (obj instanceof Item item) {
          if (item == ModItems.TAB_ICON || item == ModItems.ANDESITE_PESTLE ||
              item == ModItems.BASALT_PESTLE || item == ModItems.BLACKSTONE_PESTLE ||
              item == ModItems.DARK_PRISMARINE_PESTLE || item == ModItems.DEEPSLATE_PESTLE ||
              item == ModItems.DIORITE_PESTLE || item == ModItems.ENDSTONE_PESTLE ||
              item == ModItems.GRANITE_PESTLE || item == ModItems.OBSIDIAN_PESTLE ||
              item == ModItems.PRISMARINE_PESTLE || item == ModItems.QUARTZ_PESTLE ||
              item == ModItems.STONE_PESTLE || item == ModItems.TUFF_PESTLE ||
              item == ModItems.WHISK || item == ModItems.COOKING_SPOON ||
              item instanceof ArmorItem || item instanceof KnifeItem) continue;
          entries.add(item);
        }
      } catch (IllegalAccessException ignored) {

      }
    }
    HerbUtil.DRIED_HERBS.values().forEach(entries::add);
    HerbUtil.GROUND_HERBS.values().forEach(entries::add);
    ModItems.HERB_MEAL_VARIANTS.values().forEach(entries::add);
  }

  static void addKnivesToItemGroup(ItemGroup.Entries entries) {
    entries.add(WOOD_KNIFE);
    entries.add(STONE_KNIFE);
    entries.add(COPPER_KNIFE);
    entries.add(IRON_KNIFE);
    entries.add(GOLDEN_KNIFE);
    entries.add(DIAMOND_KNIFE);
    entries.add(NETHERITE_KNIFE);
  }

  static void addArmorToItemGroup(ItemGroup.Entries entries) {
    WITCHS_RAIMENTS.forEach(entries::add);
  }

  /** The hat, robe, trousers and boots of one color. */
  public static List<Item> witchsRaiments(DyeColor color) {
    return List.of(WITCH_HATS.get(color), WITCH_ROBES.get(color), WITCH_TROUSERS.get(color), WITCH_BOOTS.get(color));
  }

  private static Map<DyeColor, Item> registerWitchsRaiments(String piece, ArmorItem.Type type) {
    Map<DyeColor, Item> items = new EnumMap<>(DyeColor.class);
    for (DyeColor color : DyeColor.values()) {
      items.put(color, registerItem(piece + "_" + color.getName(),
          new ArmorItem(ModArmorMaterials.WITCHS_RAIMENTS, type, new FabricItemSettings())));
    }
    return Collections.unmodifiableMap(items);
  }

  private static Item registerItem(String name, Item item) {
    return Registry.register(Registries.ITEM, new Identifier(WitchsFeast.MOD_ID, name), item);
  }

  public static void registerModItems() {
    if (initialized) return;
    WitchsFeast.LOGGER.info("Registering Mod Items for {}", WitchsFeast.MOD_ID);
    ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(ModItems::addItemsToIngredientItemGroup);
    ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(ModItems::addArmorToItemGroup);
    ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(ModItems::addKnivesToItemGroup);
    for (String herb : HerbUtil.HERBS) {
      String slug = HerbUtil.slug(herb);
      HerbUtil.DRIED_HERBS.put(herb, registerItem(slug + "_dried", new Item(new FabricItemSettings())));
      HerbUtil.GROUND_HERBS.put(herb, registerItem(slug + "_ground", new Item(new FabricItemSettings())));
    }
    for (String meal : mealNames) {
      FoodComponent baseComponent = getBaseComponent(meal);

      for (String herb : HerbUtil.HERBS) {
        String idName = meal + "_" + herb;
        idName = idName.toLowerCase().replaceAll(" ", "_").replace("'", "");

        if (baseComponent != null) {
          FoodComponent finalComponent = HerbUtil.appendEffect(herb, meal, baseComponent);
          HerbMealItem item = new HerbMealItem(new FabricItemSettings().food(finalComponent), herb, meal);
          Registry.register(Registries.ITEM, new Identifier(WitchsFeast.MOD_ID, idName), item);
          HERB_MEAL_VARIANTS.put(idName, item);
        }
      }
    }
    initialized = true;
  }

  public static Item getBaseMeal(String name) {
    return switch (name) {
      case "Apple Cider Pork Roast" -> APPLE_CIDER_PORK_ROAST;
      case "Fairy Salad" -> FAIRY_SALAD;
      case "Hearty Lamb Stew" -> HEARTY_LAMB_STEW;
      case "Hot Dragon Pie" -> HOT_DRAGON_PIE;
      case "Rabbit Pot Pie" -> RABBIT_POT_PIE;
      case "Roasted Stuffed Chicken" -> ROASTED_STUFFED_CHICKEN;
      case "Royal Bounty" -> ROYAL_BOUNTY;
      case "Savory Hand Pie" -> SAVORY_HAND_PIE;
      case "Seafood Salad" -> SEAFOOD_SALAD;
      case "Sweet Berry Cream Pie" -> SWEET_BERRY_CREAM_PIE;
      default -> null;
    };
  }

  public static HerbMealItem getHerbVariant(Item baseMeal, String herb) {
    for (String meal : mealNames) {
      if (getBaseMeal(meal) == baseMeal) {
        return HERB_MEAL_VARIANTS.get(HerbUtil.slug(meal + "_" + herb));
      }
    }
    return null;
  }

  private static FoodComponent getBaseComponent(String name) {
    return switch (name) {
      case "Apple Cider Pork Roast" -> ModFoodComponents.AppleCiderPorkRoast;
      case "Fairy Salad" -> ModFoodComponents.FairySalad;
      case "Hearty Lamb Stew" -> ModFoodComponents.HeartyLambStew;
      case "Hot Dragon Pie" -> ModFoodComponents.HotDragonPie;
      case "Rabbit Pot Pie" -> ModFoodComponents.RabbitPotPie;
      case "Roasted Stuffed Chicken" -> ModFoodComponents.RoastedStuffedChicken;
      case "Royal Bounty" -> ModFoodComponents.RoyalBounty;
      case "Savory Hand Pie" -> ModFoodComponents.SavoryHandPie;
      case "Seafood Salad" -> ModFoodComponents.SeafoodSalad;
      case "Sweet Berry Cream Pie" -> ModFoodComponents.SweetBerryCreamPie;
      default -> null;
    };
  }
}
