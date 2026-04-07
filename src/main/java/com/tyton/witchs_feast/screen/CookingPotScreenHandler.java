package com.tyton.witchs_feast.screen;

import com.tyton.witchs_feast.block.entity.CookingPotBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.ArrayPropertyDelegate;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public class CookingPotScreenHandler extends ScreenHandler {
  private final Inventory inventory;
  private final PropertyDelegate propertyDelegate;
  public final CookingPotBlockEntity blockEntity;

  // Client-side constructor
  public CookingPotScreenHandler(int syncId, PlayerInventory inventory, PacketByteBuf packetByteBuf) {
    this(syncId, inventory, (CookingPotBlockEntity) inventory.player.getWorld().getBlockEntity(packetByteBuf.readBlockPos()),
        new ArrayPropertyDelegate(2));
  }

  // Server-side constructor
  public CookingPotScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate propertyDelegate) {
    super(ModScreenHandlers.COOKING_POT_SCREEN_HANDLER, syncId);
    checkSize(inventory, 10);
    this.inventory = inventory;
    inventory.onOpen(playerInventory.player);
    this.propertyDelegate = propertyDelegate;
    this.blockEntity = (CookingPotBlockEntity) inventory;

    this.addProperties(propertyDelegate);

    // --- Cooking Pot Slots (Indices 0-9) ---
    // 3x3 Input Grid (0-8)
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {
        this.addSlot(new Slot(inventory, j + i * 3, 30 + j * 18, 17 + i * 18));
      }
    }
    // Output Slot (9)
    this.addSlot(new Slot(inventory, 9, 124, 35) {
      @Override
      public boolean canInsert(ItemStack stack) { return false; } // Players can't put items IN output
    });

    // --- Player Inventory & Hotbar (Indices 10-45) ---
    addPlayerInventory(playerInventory);
    addPlayerHotbar(playerInventory);
  }

  public boolean isCrafting() {
    return propertyDelegate.get(0) > 0;
  }

  public int getScaledProgress() {
    int progress = this.propertyDelegate.get(0);
    int maxProgress = this.propertyDelegate.get(1);
    int progressArrowSize = 26; // Match this to your GUI texture arrow width

    return maxProgress != 0 && progress != 0 ? progress * progressArrowSize / maxProgress : 0;
  }

  @Override
  public boolean canUse(PlayerEntity player) {
    return this.inventory.canPlayerUse(player);
  }

  @Override
  public ItemStack quickMove(PlayerEntity player, int invSlot) {
    ItemStack newStack = ItemStack.EMPTY;
    Slot slot = this.slots.get(invSlot);
    if (slot != null && slot.hasStack()) {
      ItemStack originalStack = slot.getStack();
      newStack = originalStack.copy();

      if (invSlot < 10) { // If moving FROM Pot TO Player
        if (!this.insertItem(originalStack, 10, 46, true)) {
          return ItemStack.EMPTY;
        }
      } else { // If moving FROM Player TO Pot
        // Try to put in 3x3 grid (0-8)
        if (!this.insertItem(originalStack, 0, 9, false)) {
          return ItemStack.EMPTY;
        }
      }

      if (originalStack.isEmpty()) {
        slot.setStack(ItemStack.EMPTY);
      } else {
        slot.markDirty();
      }
    }
    return newStack;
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
}