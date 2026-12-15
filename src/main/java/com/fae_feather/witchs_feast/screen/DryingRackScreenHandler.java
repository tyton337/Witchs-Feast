package com.fae_feather.witchs_feast.screen;

import com.fae_feather.witchs_feast.block.entity.DryingRackBlockEntity;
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

public class DryingRackScreenHandler extends ScreenHandler {
  private static final int LANES = DryingRackBlockEntity.LANES;
  private static final int ARROW_HEIGHT = 26;

  private final Inventory inventory;
  private final PropertyDelegate propertyDelegate;

  public DryingRackScreenHandler(int syncId, PlayerInventory inventory, PacketByteBuf buf) {
    this(syncId, inventory, inventory.player.getWorld().getBlockEntity(buf.readBlockPos()),
        new ArrayPropertyDelegate(LANES + 1));
  }

  public DryingRackScreenHandler(int syncId, PlayerInventory playerInventory, BlockEntity blockEntity,
                                 PropertyDelegate propertyDelegate) {
    super(ModScreenHandlers.DRYING_RACK_SCREEN_HANDLER, syncId);
    checkSize((Inventory) blockEntity, LANES * 2);
    this.inventory = (Inventory) blockEntity;
    inventory.onOpen(playerInventory.player);
    this.propertyDelegate = propertyDelegate;

    for (int lane = 0; lane < LANES; lane++) {
      this.addSlot(new Slot(inventory, lane, 46 + lane * 23, 17) {
        @Override
        public boolean canInsert(ItemStack stack) {
          return inventory.isValid(getIndex(), stack);
        }
      });
    }
    for (int lane = 0; lane < LANES; lane++) {
      this.addSlot(new Slot(inventory, lane + LANES, 46 + lane * 23, 65) {
        @Override
        public boolean canInsert(ItemStack stack) {
          return false;
        }
      });
    }

    addPlayerInventory(playerInventory);
    addPlayerHotbar(playerInventory);
    addProperties(propertyDelegate);
  }

  private int bestProgress() {
    int best = 0;
    for (int lane = 0; lane < LANES; lane++) best = Math.max(best, propertyDelegate.get(lane));
    return best;
  }

  public boolean isDrying() {
    return bestProgress() > 0;
  }

  public int getScaledProgress() {
    int maxProgress = propertyDelegate.get(LANES);
    int progress = bestProgress();
    return maxProgress != 0 && progress != 0 ? progress * ARROW_HEIGHT / maxProgress : 0;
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
      } else if (!this.insertItem(originalStack, 0, LANES, false)) {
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
        this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 90 + i * 18));
      }
    }
  }

  private void addPlayerHotbar(PlayerInventory playerInventory) {
    for (int i = 0; i < 9; ++i) {
      this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 148));
    }
  }
}
