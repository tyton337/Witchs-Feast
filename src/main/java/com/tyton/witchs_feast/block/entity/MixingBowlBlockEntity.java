package com.tyton.witchs_feast.block.entity;

import com.tyton.witchs_feast.screen.MixingBowlScreenHandler;
import com.tyton.witchs_feast.util.CookingRecipeUtil;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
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
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class MixingBowlBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(10, ItemStack.EMPTY);
  private static final int[] INPUT_SLOTS = {0, 1, 2, 3, 4, 5, 6, 7, 8};
  private static final int OUTPUT_SLOT = 9;
  protected final PropertyDelegate propertyDelegate;
  public int progress = 0;
  private int maxProgress = 72;

  public MixingBowlBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.MIXING_BOWL_BLOCK_ENTITY, pos, state);
    this.propertyDelegate = new PropertyDelegate() {
      @Override
      public int get(int index) {
        return switch(index) {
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

  @Override
  public DefaultedList<ItemStack> getItems() {
    return inventory;
  }

  @Override
  protected void writeNbt(NbtCompound nbt) {
    super.writeNbt(nbt);
    Inventories.writeNbt(nbt, inventory);
    nbt.putInt("mixing_bowl.progress", progress);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    Inventories.readNbt(nbt, inventory);
    progress = nbt.getInt("mixing_bowl.progress");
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

  public static void tick(World world, BlockPos pos, BlockState state, MixingBowlBlockEntity be) {
    if (world.isClient()) {
      if (be.progress > 0) {
        spawnCraftingParticles(world, pos);
      }
      return;
    }

    // 1. Get the recipe result based on CURRENT inventory
    ItemStack result = CookingRecipeUtil.getCustomRecipeResult(state.getBlock(), be.inventory);

    // 2. Check if the recipe is valid AND there's no "trash" in the grid
    // If someone adds a Diamond to your Flour, result becomes EMPTY
    boolean isRecipeValid = !result.isEmpty() && CookingRecipeUtil.isGridPure(be.inventory, result);

    if (isRecipeValid && be.canInsertIntoOutput(result)) {
      be.progress++;
      world.updateListeners(pos, state, state, 3);
      markDirty(world, pos, state);

      if (be.progress >= be.maxProgress) {
        be.craftItem(result);
        be.progress = 0;
        world.updateListeners(pos, state, state, 3);
      }
    } else {
      // 3. Reset progress IMMEDIATELY if an invalid item is added
      if (be.progress > 0) {
        be.progress = 0;
        markDirty(world, pos, state);
      }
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
    // Remove 1 of each item from the 3x3 grid (slots 0-8)
    for (int i = 0; i < 9; i++) {
      this.removeStack(i, 1);
    }
    // Add result to output slot (9)
    this.setStack(OUTPUT_SLOT, new ItemStack(result.getItem(),
        this.getStack(OUTPUT_SLOT).getCount() + result.getCount()));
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
      double x = pos.getX() + 0.5 + (world.random.nextDouble() - 0.5) * 0.4;
      double y = pos.getY() + 0.4;
      double z = pos.getZ() + 0.5 + (world.random.nextDouble() - 0.5) * 0.4;
      if (world.random.nextFloat() < 0.2f) {
      world.addParticle(ParticleTypes.WITCH, x, y, z, 0.0, 0.02, 0.0);
    }
  }
}
