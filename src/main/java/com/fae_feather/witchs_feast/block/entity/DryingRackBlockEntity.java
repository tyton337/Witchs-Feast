package com.fae_feather.witchs_feast.block.entity;

import com.fae_feather.witchs_feast.screen.DryingRackScreenHandler;
import com.fae_feather.witchs_feast.util.StationRecipes;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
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

public class DryingRackBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  public static final int LANES = 4;
  public static final int DRY_TIME = 600;
  private static final int[] ALL_SLOTS = {0, 1, 2, 3, 4, 5, 6, 7};

  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(LANES * 2, ItemStack.EMPTY);
  private final int[] progress = new int[LANES];
  private final PropertyDelegate propertyDelegate;

  public DryingRackBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.DRYING_RACK_BLOCK_ENTITY, pos, state);
    this.propertyDelegate = new PropertyDelegate() {
      @Override
      public int get(int index) {
        if (index < LANES) return progress[index];
        return index == LANES ? DRY_TIME : 0;
      }

      @Override
      public void set(int index, int value) {
        if (index < LANES) progress[index] = value;
      }

      @Override
      public int size() {
        return LANES + 1;
      }
    };
  }

  public static boolean isInputSlot(int slot) {
    return slot < LANES;
  }

  public void tick(World world, BlockPos pos, BlockState state) {
    if (world.isClient()) return;
    boolean changed = false;
    for (int lane = 0; lane < LANES; lane++) {
      Item result = resultFor(lane);
      if (result != null && canOutput(lane, result)) {
        progress[lane]++;
        if (progress[lane] >= DRY_TIME) {
          finishDrying(lane, result);
          progress[lane] = 0;
          changed = true;
        }
      } else if (progress[lane] > 0) {
        progress[lane] = 0;
        changed = true;
      }
    }
    if (changed || world.getTime() % 20 == 0) markDirty(world, pos, state);
  }

  public ItemStack getHangingStack(int lane) {
    ItemStack output = getStack(lane + LANES);
    return output.isEmpty() ? getStack(lane) : output;
  }

  @Nullable
  private Item resultFor(int lane) {
    ItemStack input = getStack(lane);
    return input.isEmpty() ? null : StationRecipes.dryingResult(input.getItem());
  }

  private boolean canOutput(int lane, Item result) {
    ItemStack output = getStack(lane + LANES);
    return output.isEmpty() || (output.isOf(result) && output.getCount() < output.getMaxCount());
  }

  private void finishDrying(int lane, Item result) {
    removeStack(lane, 1);
    ItemStack output = getStack(lane + LANES);
    if (output.isEmpty()) {
      setStack(lane + LANES, new ItemStack(result));
    } else {
      output.increment(1);
      markDirty();
    }
  }

  @Override
  public void markDirty() {
    super.markDirty();
    if (world != null && !world.isClient) {
      world.updateListeners(pos, getCachedState(), getCachedState(), Block.NOTIFY_LISTENERS);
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

  @Override
  public DefaultedList<ItemStack> getItems() {
    return inventory;
  }

  @Override
  protected void writeNbt(NbtCompound nbt) {
    super.writeNbt(nbt);
    Inventories.writeNbt(nbt, inventory);
    nbt.putIntArray("drying_rack.progress", progress);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    inventory.clear();
    Inventories.readNbt(nbt, inventory);
    int[] saved = nbt.getIntArray("drying_rack.progress");
    for (int lane = 0; lane < LANES; lane++) {
      progress[lane] = lane < saved.length ? saved[lane] : 0;
    }
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity player, PacketByteBuf buf) {
    buf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("container.witchs_feast.drying_rack");
  }

  @Override
  public @Nullable ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new DryingRackScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
  }

  @Override
  public int[] getAvailableSlots(Direction side) {
    return ALL_SLOTS;
  }

  @Override
  public boolean canPlayerUse(PlayerEntity player) {
    return Inventory.canPlayerUse(this, player);
  }

  @Override
  public boolean isValid(int slot, ItemStack stack) {
    return isInputSlot(slot);
  }

  @Override
  public boolean canInsert(int slot, ItemStack stack, @Nullable Direction side) {
    return isValid(slot, stack);
  }

  @Override
  public boolean canExtract(int slot, ItemStack stack, Direction side) {
    return !isInputSlot(slot);
  }
}
