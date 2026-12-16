package com.fae_feather.witchs_feast.screen;

import com.fae_feather.witchs_feast.block.entity.SpiceRackBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public class SpiceRackScreenHandler extends ScreenHandler {
  private static final int JARS = SpiceRackBlockEntity.JARS;
  private static final int COLUMNS = 5;

  private final Inventory inventory;

  public SpiceRackScreenHandler(int syncId, PlayerInventory inventory, PacketByteBuf buf) {
    this(syncId, inventory, inventory.player.getWorld().getBlockEntity(buf.readBlockPos()));
  }

  public SpiceRackScreenHandler(int syncId, PlayerInventory playerInventory, BlockEntity blockEntity) {
    super(ModScreenHandlers.SPICE_RACK_SCREEN_HANDLER, syncId);
    checkSize((Inventory) blockEntity, JARS);
    this.inventory = (Inventory) blockEntity;
    inventory.onOpen(playerInventory.player);

    for (int jar = 0; jar < JARS; jar++) {
      this.addSlot(new Slot(inventory, jar, 44 + (jar % COLUMNS) * 18, 17 + (jar / COLUMNS) * 18) {
        @Override
        public boolean canInsert(ItemStack stack) {
          return SpiceRackBlockEntity.isGroundHerb(stack);
        }
      });
    }

    addPlayerInventory(playerInventory);
    addPlayerHotbar(playerInventory);
  }

  @Override
  public ItemStack quickMove(PlayerEntity player, int invSlot) {
    ItemStack newStack = ItemStack.EMPTY;
    Slot slot = this.slots.get(invSlot);
    if (slot != null && slot.hasStack()) {
      ItemStack originalStack = slot.getStack();
      newStack = originalStack.copy();
      if (invSlot < JARS) {
        if (!this.insertItem(originalStack, JARS, this.slots.size(), true)) {
          return ItemStack.EMPTY;
        }
      } else if (!SpiceRackBlockEntity.isGroundHerb(originalStack)
          || !this.insertItem(originalStack, 0, JARS, false)) {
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

  @Override
  public void onClosed(PlayerEntity player) {
    super.onClosed(player);
    this.inventory.onClose(player);
  }

  private void addPlayerInventory(PlayerInventory playerInventory) {
    for (int i = 0; i < 3; ++i) {
      for (int l = 0; l < 9; ++l) {
        this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 66 + i * 18));
      }
    }
  }

  private void addPlayerHotbar(PlayerInventory playerInventory) {
    for (int i = 0; i < 9; ++i) {
      this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 124));
    }
  }
}
