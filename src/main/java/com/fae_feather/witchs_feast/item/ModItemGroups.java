package com.fae_feather.witchs_feast.item;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
  public static final ItemGroup WITCHS_FEAST_GROUP = Registry.register(Registries.ITEM_GROUP,
      new Identifier(WitchsFeast.MOD_ID, "witchs_feast_group"),
      FabricItemGroup.builder()
          .displayName(Text.translatable("itemgroup.witchs_feast.the_witchs_feast"))
          .icon(() -> new ItemStack(ModItems.TAB_ICON))
          .entries((displayContext, entries) -> {
            Item patchouliBook = Registries.ITEM.get(new Identifier("patchouli", "guide_book"));
            if (patchouliBook != Items.AIR) {
              ItemStack bookStack = new ItemStack(patchouliBook);
              NbtCompound nbt = new NbtCompound();
              nbt.putString("patchouli:book", "witchs_feast:witchs_feast_guide");
              bookStack.setNbt(nbt);
              entries.add(bookStack);
            }
            ModItems.addItemsToIngredientItemGroup(entries);
            ModItems.addKnivesToItemGroup(entries);
            ModItems.addArmorToItemGroup(entries);
            ModBlocks.addBlocksToGroup(displayContext, entries);
          })
          .build());

  public static void registerItemGroups() {
    WitchsFeast.LOGGER.info("Registering item groups for {}", WitchsFeast.MOD_ID);
  }
}
