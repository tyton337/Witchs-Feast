package com.fae_feather.witchs_feast.datagen;

import com.fae_feather.witchs_feast.item.ModItems;
import com.fae_feather.witchs_feast.util.HerbUtil;
import com.fae_feather.witchs_feast.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
  public ModItemTagProvider(FabricDataOutput output,
                            CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
    super(output, completableFuture);
  }

  @Override
  protected void configure(RegistryWrapper.WrapperLookup arg) {
    FabricTagBuilder herbs = getOrCreateTagBuilder(ModTags.Items.HERBS);
    for (String herb : HerbUtil.HERBS) {
      Item item = HerbUtil.getHerb(herb.toLowerCase().replace("'", "").replace(" ", "_"));
      if (item != null) herbs.add(item);
    }

    FabricTagBuilder driedHerbs = getOrCreateTagBuilder(ModTags.Items.DRIED_HERBS);
    HerbUtil.DRIED_HERBS.values().forEach(driedHerbs::add);
    FabricTagBuilder groundHerbs = getOrCreateTagBuilder(ModTags.Items.GROUND_HERBS);
    HerbUtil.GROUND_HERBS.values().forEach(groundHerbs::add);

    FabricTagBuilder herbMeals = getOrCreateTagBuilder(ModTags.Items.HERB_MEALS);
    ModItems.HERB_MEAL_VARIANTS.values().forEach(herbMeals::add);
    FabricTagBuilder meals = getOrCreateTagBuilder(ModTags.Items.MEALS);
    ModModelProvider.MEALS.forEach(meals::add);
    meals.addTag(ModTags.Items.HERB_MEALS);
    getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
        .add(ModItems.WITCH_HAT, ModItems.WITCH_ROBE, ModItems.WITCH_TROUSERS, ModItems.WITCH_BOOTS);
  }
}
