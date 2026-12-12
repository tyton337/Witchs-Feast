package com.tyton.witchs_feast.datagen;

import com.tyton.witchs_feast.item.ModItems;
import com.tyton.witchs_feast.util.HerbUtil;
import com.tyton.witchs_feast.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryWrapper;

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

    FabricTagBuilder herbMeals = getOrCreateTagBuilder(ModTags.Items.HERB_MEALS);
    ModItems.HERB_MEAL_VARIANTS.values().forEach(herbMeals::add);
  }
}
