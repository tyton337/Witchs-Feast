package com.fae_feather.witchs_feast.util;

import com.fae_feather.witchs_feast.WitchsFeast;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {
  public static class Items {
    public static final TagKey<Item> HERBS = of("herbs");
    public static final TagKey<Item> HERB_MEALS = of("herb_meals");
    public static final TagKey<Item> MEALS = of("meals");
    public static final TagKey<Item> DRIED_HERBS = of("dried_herbs");
    public static final TagKey<Item> GROUND_HERBS = of("ground_herbs");

    private static TagKey<Item> of(String name) {
      return TagKey.of(RegistryKeys.ITEM, new Identifier(WitchsFeast.MOD_ID, name));
    }
  }
}
