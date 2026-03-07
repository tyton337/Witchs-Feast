package com.tyton.witchs_feast.block.entity;

import com.tyton.witchs_feast.item.ModItems;
import com.tyton.witchs_feast.screen.MortarScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class MortarBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(2, ItemStack.EMPTY);
  private static final int INPUT_SLOT = 0;
  private static final int OUTPUT_SLOT = 1;

  protected final PropertyDelegate propertyDelegate;
  private int progress = 0;
  private int maxProgress = 72;

  public MortarBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.MORTAR_BLOCK_ENTITY, pos, state);
    this.propertyDelegate = new PropertyDelegate() {
      @Override
      public int get(int index) {
        return switch (index) {
          case 0 -> MortarBlockEntity.this.progress;
          case 1 -> MortarBlockEntity.this.maxProgress;
          default -> 0;
        };
      }

      @Override
      public void set(int index, int value) {
        switch (index) {
          case 0 -> MortarBlockEntity.this.progress = value;
          case 1 -> MortarBlockEntity.this.maxProgress = value;
        }
      }

      @Override
      public int size() {
        return 2;
      }
    };
  }

  @Override
  public DefaultedList<ItemStack> getItems() {
    return inventory;
  }

  @Override
  protected void writeNbt(NbtCompound nbt) {
    super.writeNbt(nbt);
    Inventories.writeNbt(nbt, inventory);
    nbt.putInt("mortar.progress", progress);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    this.inventory.clear(); // Clear local client inventory before reading new data
    Inventories.readNbt(nbt, this.inventory);
    this.progress = nbt.getInt("mortar.progress");
  }

  // --- SYNCING LOGIC (The Cutting Board Fix) ---

  @Override
  public void markDirty() {
    super.markDirty();
    if (this.world != null && !this.world.isClient) {
      this.world.updateListeners(this.pos, this.getCachedState(), this.getCachedState(), 3);
    }
  }

  @Nullable
  @Override
  public Packet<ClientPlayPacketListener> toUpdatePacket() {
    return BlockEntityUpdateS2CPacket.create(this);
  }

  @Override
  public NbtCompound toInitialChunkDataNbt() {
    return createNbt();
  }

  // --- SCREEN LOGIC ---

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity serverPlayerEntity, PacketByteBuf packetByteBuf) {
    packetByteBuf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("block.witchs_feast.mortar");
  }

  @Override
  public @Nullable ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new MortarScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
  }

  // --- TICK LOGIC ---

  public void tick(World world, BlockPos pos, BlockState state) {
    if (world.isClient()) {
      return;
    }

    ItemStack input = getStack(INPUT_SLOT);

    // 1. If input is removed while crafting, reset progress immediately
    if (input.isEmpty()) {
      if (this.progress > 0) {
        this.progress = 0;
        markDirty();
      }
      return;
    }

    // 2. Crafting Logic
    if (isOutputSlotEmptyOrReceivable() && this.hasRecipe()) {
      this.progress++;

      // Sync every few ticks for smooth animation, similar to your Cutting Board
      if (this.progress % 2 == 0) {
        markDirty();
      }

      if (this.progress >= maxProgress) {
        this.craftItem();

        // Immediately check if we can start the next item to prevent a 1-tick flicker
        if (this.hasRecipe()) {
          this.progress = 1;
        } else {
          this.progress = 0;
        }

        markDirty();
      }
    } else {
      // Stop progress if recipe becomes invalid mid-craft
      if (this.progress > 0) {
        this.progress = 0;
        markDirty();
      }
    }
  }

  private void craftItem() {
    ItemStack input = getStack(INPUT_SLOT);
    Item resultItem = Items.AIR;

    if (input.isOf(ModItems.TOMATO)) {
      resultItem = ModItems.TOMATO_PASTE;
    } else if (input.isOf(Items.WHEAT)) {
      resultItem = ModItems.FLOUR;
    }

    if (resultItem != Items.AIR) {
      this.removeStack(INPUT_SLOT, 1);
      this.setStack(OUTPUT_SLOT, new ItemStack(resultItem, getStack(OUTPUT_SLOT).getCount() + 1));
    }
  }

  private boolean hasRecipe() {
    ItemStack input = getStack(INPUT_SLOT);
    ItemStack result;
    boolean hasInput;

    if (input.isOf(ModItems.TOMATO)) {
      result = new ItemStack(ModItems.TOMATO_PASTE);
      hasInput = true;
    } else if (input.isOf(Items.WHEAT)) {
      result = new ItemStack(ModItems.FLOUR);
      hasInput = true;
    } else {
      result = ItemStack.EMPTY;
      hasInput = false;
    }

    return hasInput && canInsertAmountIntoOutputSlot(result) && canInsertItemIntoOutputSlot(result.getItem());
  }

  private boolean canInsertItemIntoOutputSlot(Item item) {
    return this.getStack(OUTPUT_SLOT).getItem() == item || this.getStack(OUTPUT_SLOT).isEmpty();
  }

  private boolean canInsertAmountIntoOutputSlot(ItemStack result) {
    return this.getStack(OUTPUT_SLOT).getCount() + result.getCount() <= getStack(OUTPUT_SLOT).getMaxCount();
  }

  private boolean isOutputSlotEmptyOrReceivable() {
    return this.getStack(OUTPUT_SLOT).isEmpty() || this.getStack(OUTPUT_SLOT).getCount() < this.getStack(OUTPUT_SLOT).getMaxCount();
  }

  public PropertyDelegate getPropertyDelegate() {
    return this.propertyDelegate;
  }

  public NbtCompound toUpdateNbt() {
    return createNbt();
  }

  @Override
  public boolean canInsert(int slot, ItemStack stack, @Nullable Direction side) {
    if (slot == OUTPUT_SLOT) return false;
    return stack.isOf(Items.WHEAT) || stack.isOf(ModItems.TOMATO);
  }
}
