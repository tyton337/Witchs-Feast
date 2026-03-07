package com.tyton.witchs_feast.block.entity;

import com.tyton.witchs_feast.item.ModItems;
import com.tyton.witchs_feast.item.custom.KnifeItem;
import com.tyton.witchs_feast.screen.CuttingBoardScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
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
  private static final int FUEL_SLOT = 1;
  private static final int OUTPUT_SLOT = 2;

  protected final PropertyDelegate propertyDelegate;
  private int progress = 0;
  private int max_progress = 72;

  public CuttingBoardBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
    super(type, pos, state);
    this.propertyDelegate = new PropertyDelegate() {
      @Override
      public int get(int index) {
        return switch (index) {
          case 0 -> CuttingBoardBlockEntity.this.progress;
          case 1 -> CuttingBoardBlockEntity.this.max_progress;
          default -> 0;
        };
      }

      @Override
      public void set(int index, int value) {
        switch (index) {
          case 0 -> CuttingBoardBlockEntity.this.progress = value;
          case 1 -> CuttingBoardBlockEntity.this.max_progress = value;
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
    nbt.putInt("cutting_board.progress", progress);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    Inventories.readNbt(nbt, inventory);
    progress = nbt.getInt("cutting_board.progress");
  }

  public PropertyDelegate getPropertyDelegate() {
    return this.propertyDelegate;
  }

  @Override
  public void markDirty() {
    super.markDirty();
    if (world != null && !world.isClient) {
      world.updateListeners(pos, getCachedState(), getCachedState(), Block.NOTIFY_LISTENERS);
    }
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity serverPlayerEntity, PacketByteBuf packetByteBuf) {
    packetByteBuf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("block.witchs_feast.cutting_board");
  }

  @Override
  public @Nullable ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new CuttingBoardScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
  }

  public void tick(World world, BlockPos pos, BlockState state) {
    if (world.isClient()) {
      if (propertyDelegate.get(0) > 0 && !getStack(INPUT_SLOT).isEmpty()) {
        spawnCraftingParticles(world, pos);
      }
      return;
    }
    ItemStack input = getStack(INPUT_SLOT);

    if (input.isEmpty()) {
      if (this.progress > 0) {
        this.resetProgress();
        markDirty();
      }
      return;
    }

    if (isOutputSlotEmptyOrReceivable() && this.hasRecipe()) {
      this.increaseCraftProgress();
      if (this.progress % 2 == 0) {
        markDirty();
      }
      if (hasCraftingFinished()) {
        this.craftItem();
        if (this.hasRecipe()) {
          this.progress = 1;
        } else {
          this.resetProgress();
        }

        markDirty();
      }
    } else {
      if (this.progress > 0) {
        this.resetProgress();
        markDirty();
      }
    }
  }

  private void resetProgress() {
    this.progress = 0;
  }

  private void craftItem() {
    ItemStack input = getStack(INPUT_SLOT);
    Item resultItem = getResultItem(input);

    if (resultItem != Items.AIR) {
      ItemStack tool = getStack(FUEL_SLOT);
      tool.setDamage(tool.getDamage() + 1);
      if (tool.getDamage() >= tool.getMaxDamage()) {
        this.setStack(FUEL_SLOT, ItemStack.EMPTY);
      }
      this.removeStack(INPUT_SLOT, 1);
      ItemStack currentOutput = getStack(OUTPUT_SLOT);
      if (currentOutput.isEmpty()) {
        this.setStack(OUTPUT_SLOT, new ItemStack(resultItem, 1));
      } else if (currentOutput.isOf(resultItem)) {
        int newCount = Math.min(currentOutput.getCount() + 1, currentOutput.getMaxCount());
        currentOutput.setCount(newCount);
        markDirty();
      }
    }
  }

  private Item getResultItem(ItemStack input) {
    if (input.isOf(Items.APPLE)) return ModItems.CHOPPED_APPLES;
    if (input.isOf(Items.BEEF)) return ModItems.CHOPPED_BEEF;
    if (input.isOf(Items.BEETROOT)) return ModItems.CHOPPED_BEETROOT;
    if (input.isOf(Items.BREAD)) return ModItems.CHOPPED_BREAD;
    if (input.isOf(Items.CARROT)) return ModItems.CHOPPED_CARROTS;
    if (input.isOf(ModItems.CELERY)) return ModItems.CHOPPED_CELERY;
    if (input.isOf(Items.CHICKEN)) return ModItems.CHOPPED_CHICKEN;
    if (input.isOf(Items.COD)) return ModItems.CHOPPED_COD;
    if (input.isOf(ModItems.GARLIC)) return ModItems.CHOPPED_GARLIC;
    if (input.isOf(ModItems.HOT_PEPPER)) return ModItems.HOT_PEPPER_SLICED;
    if (input.isOf(ModItems.LETTUCE)) return ModItems.CHOPPED_LETTUCE;
    if (input.isOf(Items.MUTTON)) return ModItems.CHOPPED_MUTTON;
    if (input.isOf(ModItems.ONION)) return ModItems.CHOPPED_ONIONS;
    if (input.isOf(ModItems.PARSNIP)) return ModItems.CHOPPED_PARSNIPS;
    if (input.isOf(Items.PORKCHOP)) return ModItems.CHOPPED_PORKCHOP;
    if (input.isOf(Items.POTATO)) return ModItems.CHOPPED_POTATOES;
    if (input.isOf(Items.RABBIT)) return ModItems.CHOPPED_RABBIT;
    if (input.isOf(Items.SALMON)) return ModItems.CHOPPED_SALMON;
    if (input.isOf(ModItems.STRAWBERRIES)) return ModItems.STRAWBERRIES_SLICED;
    if (input.isOf(ModItems.TOMATO)) return ModItems.CHOPPED_TOMATOES;
    return Items.AIR;
  }

  private boolean hasCraftingFinished() {
    return progress >= max_progress;
  }

  private void increaseCraftProgress() {
    progress++;
  }

  private boolean hasRecipe() {
    ItemStack input = getStack(INPUT_SLOT);
    ItemStack tool = getStack(FUEL_SLOT);
    ItemStack result;
    boolean hasInput;
    if (input.isOf(Items.APPLE)) {
      result = new ItemStack(ModItems.CHOPPED_APPLES);
      hasInput = true;
    } else if (input.isOf(Items.BEEF)) {
      result = new ItemStack(ModItems.CHOPPED_BEEF);
      hasInput = true;
    } else if (input.isOf(Items.BEETROOT)) {
      result = new ItemStack(ModItems.CHOPPED_BEETROOT);
      hasInput = true;
    } else if (input.isOf(Items.BREAD)) {
      result = new ItemStack(ModItems.CHOPPED_BREAD);
      hasInput = true;
    } else if (input.isOf(Items.CARROT)) {
      result = new ItemStack(ModItems.CHOPPED_CARROTS);
      hasInput = true;
    } else if (input.isOf(ModItems.CELERY)) {
      result = new ItemStack(ModItems.CHOPPED_CELERY);
      hasInput = true;
    } else if (input.isOf(Items.CHICKEN)) {
      result = new ItemStack(ModItems.CHOPPED_CHICKEN);
      hasInput = true;
    } else if (input.isOf(Items.COD)) {
      result = new ItemStack(ModItems.CHOPPED_COD);
      hasInput = true;
    } else if (input.isOf(ModItems.GARLIC)) {
      result = new ItemStack(ModItems.CHOPPED_GARLIC);
      hasInput = true;
    } else if (input.isOf(ModItems.HOT_PEPPER)) {
      result = new ItemStack(ModItems.HOT_PEPPER_SLICED);
      hasInput = true;
    } else if (input.isOf(ModItems.LETTUCE)) {
      result = new ItemStack(ModItems.CHOPPED_LETTUCE);
      hasInput = true;
    } else if (input.isOf(Items.MUTTON)) {
      result = new ItemStack(ModItems.CHOPPED_MUTTON);
      hasInput = true;
    } else if (input.isOf(ModItems.ONION)) {
      result = new ItemStack(ModItems.CHOPPED_ONIONS);
      hasInput = true;
    } else if (input.isOf(ModItems.PARSNIP)) {
      result = new ItemStack(ModItems.CHOPPED_PARSNIPS);
      hasInput = true;
    } else if (input.isOf(Items.PORKCHOP)) {
      result = new ItemStack(ModItems.CHOPPED_PORKCHOP);
      hasInput = true;
    } else if (input.isOf(Items.POTATO)) {
      result = new ItemStack(ModItems.CHOPPED_POTATOES);
      hasInput = true;
    } else if (input.isOf(Items.RABBIT)) {
      result = new ItemStack(ModItems.CHOPPED_RABBIT);
      hasInput = true;
    } else if (input.isOf(Items.SALMON)) {
      result = new ItemStack(ModItems.CHOPPED_SALMON);
      hasInput = true;
    } else if (input.isOf(ModItems.STRAWBERRIES)) {
      result = new ItemStack(ModItems.STRAWBERRIES_SLICED);
      hasInput = true;
    } else if (input.isOf(ModItems.TOMATO)) {
      result = new ItemStack(ModItems.CHOPPED_TOMATOES);
      hasInput = true;
    } else {
      result = ItemStack.EMPTY;
      hasInput = false;
    }
    boolean hasKnife = tool.getItem() instanceof KnifeItem;
    boolean canFit = canInsertAmountIntoOutputSlot(result) && canInsertItemIntoOutputSlot(result.getItem());

    return hasInput && hasKnife && canFit;
  }

  private boolean canInsertItemIntoOutputSlot(Item item) {
    return this.getStack(OUTPUT_SLOT).getItem() == item || this.getStack(OUTPUT_SLOT).isEmpty();
  }

  private boolean canInsertAmountIntoOutputSlot(ItemStack result) {
    return this.getStack(OUTPUT_SLOT).getCount() + result.getCount() <= getStack(OUTPUT_SLOT).getMaxCount();
  }

  private boolean isOutputSlotEmptyOrReceivable() {
    return this.getStack(OUTPUT_SLOT).isEmpty() ||
        this.getStack(OUTPUT_SLOT).getCount() < this.getStack(OUTPUT_SLOT).getMaxCount();
  }

  @Override
  public @Nullable Packet<ClientPlayPacketListener> toUpdatePacket() {
    return BlockEntityUpdateS2CPacket.create(this);
  }

  @Override
  public NbtCompound toInitialChunkDataNbt() {
    return createNbt();
  }

  private void spawnCraftingParticles(World world, BlockPos pos) {
    if (world.random.nextFloat() < 0.2f) {
      double offset = 0.25;
      double x = pos.getX() + 0.5;
      double y = pos.getY() + 0.25;
      double z = pos.getZ() + 0.5;

      Direction facing = this.getCachedState().get(HorizontalFacingBlock.FACING);
      if (facing == Direction.NORTH) { x += offset; }
      else if (facing == Direction.SOUTH) { x -= offset; }
      else if (facing == Direction.WEST) { z -= offset; }
      else if (facing == Direction.EAST) { z += offset; }
      x += (world.random.nextDouble() - 0.5) * 0.2;
      z += (world.random.nextDouble() - 0.5) * 0.2;
      world.addParticle(ParticleTypes.WITCH, x, y, z, 0.0, 0.1, 0.0);
       world.addParticle(new ItemStackParticleEffect(ParticleTypes.ITEM, getStack(0)), x, y, z, 0.0, 0.05, 0.0);
    }
  }
}