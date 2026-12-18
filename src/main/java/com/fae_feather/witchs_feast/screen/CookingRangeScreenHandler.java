package com.fae_feather.witchs_feast.screen;

import com.fae_feather.witchs_feast.block.entity.CookingRangeBlockEntity;
import com.fae_feather.witchs_feast.util.RangeIngredients;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.ArrayPropertyDelegate;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public class CookingRangeScreenHandler extends ScreenHandler {
  private static final int SLOT_COUNT = 11;
  private static final int PROPERTY_COUNT = 4;
  private static final int FUEL_SLOT = 9;
  private static final int OUTPUT_SLOT = 10;

  private final Inventory inventory;
  private final PropertyDelegate propertyDelegate;
  private final CookingRangeBlockEntity blockEntity;

  public CookingRangeScreenHandler(int syncId, PlayerInventory inventory, PacketByteBuf buf) {
    this(syncId, inventory, inventory.player.getWorld().getBlockEntity(buf.readBlockPos()),
        new ArrayPropertyDelegate(PROPERTY_COUNT));
  }

  public CookingRangeScreenHandler(int syncId, PlayerInventory playerInventory, BlockEntity blockEntity,
                                   PropertyDelegate propertyDelegate) {
    super(ModScreenHandlers.COOKING_RANGE_SCREEN_HANDLER, syncId);
    checkSize((Inventory) blockEntity, SLOT_COUNT);
    checkDataCount(propertyDelegate, PROPERTY_COUNT);
    this.inventory = (Inventory) blockEntity;
    this.inventory.onOpen(playerInventory.player);
    this.propertyDelegate = propertyDelegate;
    this.blockEntity = (CookingRangeBlockEntity) blockEntity;

    for (int i = 0; i < 9; i++) {
      this.addSlot(new Slot(inventory, i, 10 + 18 * (i % 3), 17 + 18 * (i / 3)) {
        @Override
        public boolean canInsert(ItemStack stack) {
          return RangeIngredients.accepts(stack);
        }
      });
    }

    this.addSlot(new Slot(inventory, FUEL_SLOT, 83, 57) {
      @Override
      public boolean canInsert(ItemStack stack) {
        return RangeIngredients.fuelTime(stack) > 0;
      }
    });

    this.addSlot(new Slot(inventory, OUTPUT_SLOT, 124, 35) {
      @Override
      public boolean canInsert(ItemStack stack) {
        return false;
      }
    });

    addPlayerInventory(playerInventory);
    addPlayerHotbar(playerInventory);
    addProperties(propertyDelegate);
  }

  public boolean isCrafting() {
    return propertyDelegate.get(0) > 0;
  }

  public int getScaledProgress() {
    int progress = this.propertyDelegate.get(0);
    int maxProgress = this.propertyDelegate.get(1);
    int progressArrowSize = 22;

    return maxProgress != 0 && progress != 0 ? progress * progressArrowSize / maxProgress : 0;
  }

  @Override
  public ItemStack quickMove(PlayerEntity player, int invSlot) {
    ItemStack newStack = ItemStack.EMPTY;
    Slot slot = this.slots.get(invSlot);
    if (slot != null && slot.hasStack()) {
      ItemStack originalStack = slot.getStack();
      newStack = originalStack.copy();
      if (invSlot < this.inventory.size()) {
        if (!this.insertItem(originalStack, this.inventory.size(), this.slots.size(), true)) {
          return ItemStack.EMPTY;
        }
      } else if (!this.insertItem(originalStack, 0, this.inventory.size() - 1, false)) {
        return ItemStack.EMPTY;
      }

      if (originalStack.isEmpty()) {
        slot.setStack(ItemStack.EMPTY);
      } else {
        slot.markDirty();
      }
    }

    return newStack;
  }

  @Override
  public boolean canUse(PlayerEntity player) {
    return this.inventory.canPlayerUse(player);
  }

  private void addPlayerInventory(PlayerInventory playerInventory) {
    for (int i = 0; i < 3; ++i) {
      for (int l = 0; l < 9; ++l) {
        this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 84 + i * 18));
      }
    }
  }

  private void addPlayerHotbar(PlayerInventory playerInventory) {
    for (int i = 0; i < 9; ++i) {
      this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
    }
  }

  public boolean isBurning() {
    return propertyDelegate.get(2) > 0;
  }

  public int getBurnTime() {
    return propertyDelegate.get(2);
  }

  public int getMaxBurnTime() {
    return propertyDelegate.get(3);
  }
}