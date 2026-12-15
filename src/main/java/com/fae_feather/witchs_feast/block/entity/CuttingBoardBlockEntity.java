package com.fae_feather.witchs_feast.block.entity;

import com.fae_feather.witchs_feast.item.custom.KnifeItem;
import com.fae_feather.witchs_feast.screen.CuttingBoardScreenHandler;
import com.fae_feather.witchs_feast.util.StationRecipes;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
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
import net.minecraft.particle.ItemStackParticleEffect;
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

public class CuttingBoardBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(3, ItemStack.EMPTY);

  private static final int INPUT_SLOT = 0;
  private static final int TOOL_SLOT = 1;
  private static final int OUTPUT_SLOT = 2;
  private static final int[] ALL_SLOTS = {0, 1, 2};

  protected final PropertyDelegate propertyDelegate;
  private int progress = 0;
  private int maxProgress = 72;

  private boolean working = false;

  public CuttingBoardBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.CUTTING_BOARD_BLOCK_ENTITY, pos, state);
    this.propertyDelegate = new PropertyDelegate() {
      @Override
      public int get(int index) {
        return switch (index) {
          case 0 -> CuttingBoardBlockEntity.this.progress;
          case 1 -> CuttingBoardBlockEntity.this.maxProgress;
          default -> 0;
        };
      }

      @Override
      public void set(int index, int value) {
        switch (index) {
          case 0 -> CuttingBoardBlockEntity.this.progress = value;
          case 1 -> CuttingBoardBlockEntity.this.maxProgress = value;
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
    nbt.putInt("cutting_board.progress", progress);
    nbt.putBoolean("cutting_board.working", working);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    this.inventory.clear();
    Inventories.readNbt(nbt, inventory);
    progress = nbt.getInt("cutting_board.progress");
    working = nbt.getBoolean("cutting_board.working");
  }

  public PropertyDelegate getPropertyDelegate() {
    return this.propertyDelegate;
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity serverPlayerEntity, PacketByteBuf packetByteBuf) {
    packetByteBuf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("container.witchs_feast.cutting_board");
  }

  @Override
  public @Nullable ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new CuttingBoardScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
  }

  public void tick(World world, BlockPos pos, BlockState state) {
    if (world.isClient()) {
      if (working && !getStack(INPUT_SLOT).isEmpty()) {
        spawnCraftingParticles(world, pos);
      }
      return;
    }

    Item result = currentResult();
    if (result != null && canWork(result)) {
      this.progress++;
      if (this.progress >= maxProgress) {
        craftItem(result);
        Item next = currentResult();
        this.progress = (next != null && canWork(next)) ? 1 : 0;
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
    return input.isEmpty() ? null : StationRecipes.choppingResult(input.getItem());
  }

  private boolean canWork(Item result) {
    if (!(getStack(TOOL_SLOT).getItem() instanceof KnifeItem)) return false;
    ItemStack output = getStack(OUTPUT_SLOT);
    return output.isEmpty() || (output.isOf(result) && output.getCount() < output.getMaxCount());
  }

  private void craftItem(Item result) {
    ItemStack tool = getStack(TOOL_SLOT);
    tool.setDamage(tool.getDamage() + 1);
    if (tool.getDamage() >= tool.getMaxDamage()) {
      this.setStack(TOOL_SLOT, ItemStack.EMPTY);
    }
    this.removeStack(INPUT_SLOT, 1);

    ItemStack output = getStack(OUTPUT_SLOT);
    if (output.isEmpty()) {
      this.setStack(OUTPUT_SLOT, new ItemStack(result, 1));
    } else {
      output.increment(1);
      syncToClient();
    }
  }

  @Override
  public @Nullable Packet<ClientPlayPacketListener> toUpdatePacket() {
    return BlockEntityUpdateS2CPacket.create(this);
  }

  @Override
  public NbtCompound toInitialChunkDataNbt() {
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
    return switch (slot) {
      case INPUT_SLOT -> StationRecipes.isChoppable(stack.getItem());
      case TOOL_SLOT -> stack.getItem() instanceof KnifeItem;
      default -> false;
    };
  }

  @Override
  public boolean canExtract(int slot, ItemStack stack, Direction side) {
    return slot == OUTPUT_SLOT;
  }

  private void spawnCraftingParticles(World world, BlockPos pos) {
    if (world.random.nextFloat() < 0.2f) {
      double offset = 0.25;
      double x = pos.getX() + 0.5;
      double y = pos.getY() + 0.25;
      double z = pos.getZ() + 0.5;

      Direction facing = this.getCachedState().get(HorizontalFacingBlock.FACING);
      if (facing == Direction.NORTH) {
        x += offset;
      } else if (facing == Direction.SOUTH) {
        x -= offset;
      } else if (facing == Direction.WEST) {
        z -= offset;
      } else if (facing == Direction.EAST) {
        z += offset;
      }
      x += (world.random.nextDouble() - 0.5) * 0.2;
      z += (world.random.nextDouble() - 0.5) * 0.2;
      world.addParticle(ParticleTypes.WITCH, x, y, z, 0.0, 0.1, 0.0);
      world.addParticle(new ItemStackParticleEffect(ParticleTypes.ITEM, getStack(INPUT_SLOT)), x, y, z, 0.0, 0.05, 0.0);
    }
  }
}