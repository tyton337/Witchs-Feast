package com.tyton.witchs_feast.block.entity;

import com.tyton.witchs_feast.screen.MixingBowlScreenHandler;
import com.tyton.witchs_feast.util.CookingRecipeUtil;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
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

public class MixingBowlBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(10, ItemStack.EMPTY);
  private static final int OUTPUT_SLOT = 9;
  protected final PropertyDelegate propertyDelegate;
  public int progress = 0;
  private int maxProgress = 72;

  /**
   * True while a mix is running. Synced to the client only when it changes, so animations can follow it.
   */
  private boolean working = false;

  // The recipe is looked up when the ingredients change, not on every tick
  private ItemStack cachedResult = ItemStack.EMPTY;
  private boolean recipeValid = false;
  private boolean recipeDirty = true;

  public MixingBowlBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.MIXING_BOWL_BLOCK_ENTITY, pos, state);
    this.propertyDelegate = new PropertyDelegate() {
      @Override
      public int get(int index) {
        return switch (index) {
          case 0 -> MixingBowlBlockEntity.this.progress;
          case 1 -> MixingBowlBlockEntity.this.maxProgress;
          default -> 0;
        };
      }

      @Override
      public void set(int index, int value) {
        switch (index) {
          case 0 -> MixingBowlBlockEntity.this.progress = value;
          case 1 -> MixingBowlBlockEntity.this.maxProgress = value;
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

  // Items are drawn on the bowl, so any item change is sent to the client
  @Override
  public void setStack(int slot, ItemStack stack) {
    ImplementedInventory.super.setStack(slot, stack);
    if (slot < OUTPUT_SLOT) recipeDirty = true;
    syncToClient();
  }

  @Override
  public ItemStack removeStack(int slot, int count) {
    ItemStack removed = ImplementedInventory.super.removeStack(slot, count);
    if (!removed.isEmpty()) {
      if (slot < OUTPUT_SLOT) recipeDirty = true;
      syncToClient();
    }
    return removed;
  }

  @Override
  public ItemStack removeStack(int slot) {
    ItemStack removed = ImplementedInventory.super.removeStack(slot);
    if (!removed.isEmpty()) {
      if (slot < OUTPUT_SLOT) recipeDirty = true;
      syncToClient();
    }
    return removed;
  }

  @Override
  public boolean canInsert(int slot, ItemStack stack, @Nullable Direction side) {
    return slot < OUTPUT_SLOT;
  }

  @Override
  public boolean canExtract(int slot, ItemStack stack, Direction side) {
    return slot == OUTPUT_SLOT;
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
    nbt.putInt("mixing_bowl.progress", progress);
    nbt.putBoolean("mixing_bowl.working", working);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    this.inventory.clear();   // readNbt only writes non-empty slots, so clear first or old items linger
    Inventories.readNbt(nbt, inventory);
    progress = nbt.getInt("mixing_bowl.progress");
    working = nbt.getBoolean("mixing_bowl.working");
    recipeDirty = true;
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity serverPlayerEntity, PacketByteBuf packetByteBuf) {
    packetByteBuf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("block.witchs_feast.mixing_bowl");
  }

  @Override
  public @Nullable ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new MixingBowlScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
  }

  private void refreshRecipe(BlockState state) {
    ItemStack result = CookingRecipeUtil.getCustomRecipeResult(state.getBlock(), inventory);
    this.cachedResult = result;
    this.recipeValid = !result.isEmpty() && CookingRecipeUtil.isGridPure(inventory, result);
    this.recipeDirty = false;
  }

  public static void tick(World world, BlockPos pos, BlockState state, MixingBowlBlockEntity be) {
    if (world.isClient()) {
      if (be.working) {
        spawnCraftingParticles(world, pos);
      }
      return;
    }
    if (be.recipeDirty) be.refreshRecipe(state);

    if (be.recipeValid && be.canInsertIntoOutput(be.cachedResult)) {
      be.progress++;
      if (be.progress >= be.maxProgress) {
        be.craftItem(be.cachedResult);
        be.progress = 0;
      }
    } else if (be.progress > 0) {
      be.progress = 0;
    }

    // Send an update only when mixing starts or stops; the client animates by itself in between
    boolean nowWorking = be.progress > 0;
    if (nowWorking != be.working) {
      be.working = nowWorking;
      be.markDirty();
      be.syncToClient();
    } else if (nowWorking && world.getTime() % 20 == 0) {
      be.markDirty();
    }
  }

  private boolean canInsertIntoOutput(ItemStack result) {
    ItemStack outputStack = this.getStack(OUTPUT_SLOT);
    if (outputStack.isEmpty()) return true;
    return outputStack.isOf(result.getItem()) &&
        (outputStack.getCount() + result.getCount() <= outputStack.getMaxCount());
  }

  public PropertyDelegate getPropertyDelegate() {
    return this.propertyDelegate;
  }

  private void craftItem(ItemStack result) {
    for (int i = 0; i < 9; i++) {
      this.removeStack(i, 1);
    }

    ItemStack currentOutput = this.getStack(OUTPUT_SLOT);
    if (currentOutput.isEmpty()) {
      this.setStack(OUTPUT_SLOT, result.copy());
    } else {
      currentOutput.increment(result.getCount());
      syncToClient();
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

  private static void spawnCraftingParticles(World world, BlockPos pos) {
    if (world.random.nextFloat() < 0.2f) {
      double x = pos.getX() + 0.5 + (world.random.nextDouble() - 0.5) * 0.4;
      double y = pos.getY() + 0.4;
      double z = pos.getZ() + 0.5 + (world.random.nextDouble() - 0.5) * 0.4;
      world.addParticle(ParticleTypes.WITCH, x, y, z, 0.0, 0.02, 0.0);
    }
  }
}