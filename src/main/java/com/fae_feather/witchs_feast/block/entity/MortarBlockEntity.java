package com.fae_feather.witchs_feast.block.entity;

import com.fae_feather.witchs_feast.screen.MortarScreenHandler;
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
import net.minecraft.particle.ParticleTypes;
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
  private static final int[] ALL_SLOTS = {0, 1};

  protected final PropertyDelegate propertyDelegate;
  private int progress = 0;
  private int maxProgress = 72;

  private boolean working = false;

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

  public boolean isWorking() {
    return working;
  }

  @Override
  public DefaultedList<ItemStack> getItems() {
    return inventory;
  }

  @Override
  public void setStack(int slot, ItemStack stack) {
    ImplementedInventory.super.setStack(slot, stack);
    syncToClient();
  }

  @Override
  public ItemStack removeStack(int slot, int count) {
    ItemStack removed = ImplementedInventory.super.removeStack(slot, count);
    if (!removed.isEmpty()) syncToClient();
    return removed;
  }

  @Override
  public ItemStack removeStack(int slot) {
    ItemStack removed = ImplementedInventory.super.removeStack(slot);
    if (!removed.isEmpty()) syncToClient();
    return removed;
  }

  private void syncToClient() {
    if (world != null && !world.isClient) {
      world.updateListeners(pos, getCachedState(), getCachedState(), Block.NOTIFY_ALL);
    }
  }

  @Override
  protected void writeNbt(NbtCompound nbt) {
    super.writeNbt(nbt);
    Inventories.writeNbt(nbt, inventory);
    nbt.putInt("mortar.progress", progress);
    nbt.putBoolean("mortar.working", working);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    this.inventory.clear();
    Inventories.readNbt(nbt, this.inventory);
    this.progress = nbt.getInt("mortar.progress");
    this.working = nbt.getBoolean("mortar.working");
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
  public void writeScreenOpeningData(ServerPlayerEntity serverPlayerEntity, PacketByteBuf packetByteBuf) {
    packetByteBuf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("container.witchs_feast.mortar");
  }

  @Override
  public @Nullable ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new MortarScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
  }

  public void tick(World world, BlockPos pos, BlockState state) {
    if (world.isClient()) {
      if (working && world.random.nextFloat() < 0.15f) {
        world.addParticle(ParticleTypes.WITCH, pos.getX() + 0.5, pos.getY() + 0.4, pos.getZ() + 0.5, 0, 0.02, 0);
      }
      return;
    }

    Item result = currentResult();
    if (result != null && canOutput(result)) {
      this.progress++;
      if (this.progress >= maxProgress) {
        craftItem(result);
        Item next = currentResult();
        this.progress = (next != null && canOutput(next)) ? 1 : 0;
      }
    } else if (this.progress > 0) {
      this.progress = 0;
    }

    boolean nowWorking = progress > 0;
    if (nowWorking != working) {
      working = nowWorking;
      markDirty();
      syncToClient();
    } else if (nowWorking && world.getTime() % 20 == 0) {
      markDirty();
    }
  }

  @Nullable
  private Item currentResult() {
    ItemStack input = getStack(INPUT_SLOT);
    return input.isEmpty() ? null : StationRecipes.grindingResult(input.getItem());
  }

  private boolean canOutput(Item result) {
    ItemStack output = getStack(OUTPUT_SLOT);
    return output.isEmpty() || (output.isOf(result) && output.getCount() < output.getMaxCount());
  }

  private void craftItem(Item result) {
    this.removeStack(INPUT_SLOT, 1);
    ItemStack output = getStack(OUTPUT_SLOT);
    if (output.isEmpty()) {
      this.setStack(OUTPUT_SLOT, new ItemStack(result));
    } else {
      output.increment(1);
      syncToClient();
    }
  }

  public PropertyDelegate getPropertyDelegate() {
    return this.propertyDelegate;
  }

  public NbtCompound toUpdateNbt() {
    return createNbt();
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
  public boolean canInsert(int slot, ItemStack stack, @Nullable Direction side) {
    return slot == INPUT_SLOT && StationRecipes.isGrindable(stack.getItem());
  }

  @Override
  public boolean canExtract(int slot, ItemStack stack, Direction side) {
    return slot == OUTPUT_SLOT;
  }
}