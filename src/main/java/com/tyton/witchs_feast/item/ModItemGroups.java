package com.tyton.witchs_feast.item;

import com.tyton.witchs_feast.WitchsFeast;
import com.tyton.witchs_feast.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
  public static final ItemGroup WITCHS_FEAST_GROUP = Registry.register(Registries.ITEM_GROUP,
      new Identifier(WitchsFeast.MOD_ID, "witchs_feast_group"),
      FabricItemGroup.builder()
          .displayName(Text.translatable("itemgroup.witchs_feast.a_witchs_feast"))
          .icon(() -> new ItemStack(ModItems.ROYAL_BOUNTY))
          .entries((displayContext, entries) -> {
            ModItems.addItemsToIngredientItemGroup(entries);
            ModBlocks.addBlocksToGroup(displayContext, entries);
          })
          .build());

  public static void registerItemGroups() {
    WitchsFeast.LOGGER.info("Registering item groups for " + WitchsFeast.MOD_ID);
  }
}
