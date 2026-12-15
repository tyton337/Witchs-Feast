package com.fae_feather.witchs_feast.villager;

import com.fae_feather.witchs_feast.item.ModItems;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.VillagerProfession;

import java.util.List;

public class ModTrades {
  private static final int NOVICE = 1;

  public static void registerTrades() {
    List<Item> seeds = List.of(ModItems.CELERY_SEEDS, ModItems.GARLIC_CLOVE, ModItems.HOT_PEPPER_SEEDS,
        ModItems.LETTUCE_SEEDS,
        ModItems.ONION_SEEDS, ModItems.STRAWBERRY_SEEDS, ModItems.TOMATO_SEEDS);

    TradeOfferHelper.registerVillagerOffers(VillagerProfession.FARMER, NOVICE, factories ->
        factories.add((entity, random) -> new TradeOffer(
            new ItemStack(Items.EMERALD, 1),
            new ItemStack(seeds.get(random.nextInt(seeds.size())), 4),
            12, 2, 0.05f)));
  }
}
