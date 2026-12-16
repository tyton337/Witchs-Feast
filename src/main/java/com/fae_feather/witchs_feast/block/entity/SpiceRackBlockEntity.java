package com.fae_feather.witchs_feast.block.entity;

import com.fae_feather.witchs_feast.screen.SpiceRackScreenHandler;
import com.fae_feather.witchs_feast.util.HerbUtil;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.Nullable;

public class SpiceRackBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  public static final int JARS = 10;

  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(JARS, ItemStack.EMPTY);

  public SpiceRackBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.SPICE_RACK_BLOCK_ENTITY, pos, state);
  }

  public static boolean isGroundHerb(ItemStack stack) {
    return HerbUtil.groundHerbName(stack.getItem()) != null;
  }

  public float getFill(int slot) {
    ItemStack stack = getStack(slot);
    return stack.isEmpty() ? 0f : Math.min(1f, (float) stack.getCount() / stack.getMaxCount());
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
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    inventory.clear();
    Inventories.readNbt(nbt, inventory);
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity player, PacketByteBuf buf) {
    buf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("container.witchs_feast.spice_rack");
  }

  @Override
  public @Nullable ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new SpiceRackScreenHandler(syncId, playerInventory, this);
  }

  @Override
  public boolean canPlayerUse(PlayerEntity player) {
    return Inventory.canPlayerUse(this, player);
  }

  @Override
  public boolean isValid(int slot, ItemStack stack) {
    return isGroundHerb(stack);
  }

  @Override
  public boolean canInsert(int slot, ItemStack stack, @Nullable Direction side) {
    return isValid(slot, stack);
  }
}
