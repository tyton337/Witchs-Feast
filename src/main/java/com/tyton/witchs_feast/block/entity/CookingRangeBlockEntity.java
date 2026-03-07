package com.tyton.witchs_feast.block.entity;

import com.tyton.witchs_feast.screen.CookingRangeScreenHandler;
import com.tyton.witchs_feast.util.CookingRecipeUtil;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.recipe.RecipeType;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;

public class CookingRangeBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(11, ItemStack.EMPTY);
  private static final ArrayList<Integer> INPUT_SLOTS = new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8));
  private static final int FUEL_SLOT = 9;
  private static final int OUTPUT_SLOT = 10;

  protected final PropertyDelegate propertyDelegate;
  private int progress = 0;
  private int maxProgress = 72;
  private int burnTime = 0;
  private int maxBurnTime = 0;

  public CookingRangeBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.COOKING_RANGE_BLOCK_ENTITY, pos, state);
    this.propertyDelegate = new PropertyDelegate() {
      @Override
      public int get(int index) {
        return switch (index) {
          case 0 -> CookingRangeBlockEntity.this.progress;
          case 1 -> CookingRangeBlockEntity.this.maxProgress;
          case 2 -> CookingRangeBlockEntity.this.burnTime;
          case 3 -> CookingRangeBlockEntity.this.maxBurnTime;
          default -> 0;
        };
      }

      @Override
      public void set(int index, int value) {
        switch (index) {
          case 0 -> CookingRangeBlockEntity.this.progress = value;
          case 1 -> CookingRangeBlockEntity.this.maxProgress = value;
          case 2 -> CookingRangeBlockEntity.this.burnTime = value;
          case 3 -> CookingRangeBlockEntity.this.maxBurnTime = value;
        }
      }

      @Override
      public int size() {
        return 4;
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
    nbt.putInt("cooking_range.progress", progress);
    nbt.putInt("cooking_range.burnTime", burnTime);
    nbt.putInt("cooking_range.maxBurnTime", maxBurnTime);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    this.inventory.clear();
    Inventories.readNbt(nbt, this.inventory);
    this.progress = nbt.getInt("cooking_range.progress");
    this.burnTime = nbt.getInt("cooking_range.burnTime");
    this.maxBurnTime = nbt.getInt("cooking_range.maxBurnTime");
  }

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

  public NbtCompound toUpdateNbt() {
    return createNbt();
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity serverPlayerEntity, PacketByteBuf packetByteBuf) {
    packetByteBuf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("block.witchs_feast.cooking_range");
  }

  @Override
  public @Nullable ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new CookingRangeScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
  }

  public void tick(World world, BlockPos pos, BlockState state) {
    if (world.isClient()) return;

    boolean dirty = false;
    boolean isBurning = this.burnTime > 0;

    if (isBurning) {
      this.burnTime--;
      dirty = true;
    }

    boolean hasValidRecipe = this.hasRecipe();
    ItemStack recipeStack = this.getRecipe();

    if (!hasValidRecipe) {
      if (this.progress > 0) {
        this.progress = 0;
        dirty = true;
      }
    } else {
      if (canInsertAmountIntoOutputSlot(recipeStack) && canInsertItemIntoOutputSlot(recipeStack.getItem())) {
        if (!isBurning) {
          ItemStack fuelStack = getStack(FUEL_SLOT);
          if (!fuelStack.isEmpty() && AbstractFurnaceBlockEntity.canUseAsFuel(fuelStack)) {
            this.maxBurnTime = getBurnTime(fuelStack);
            this.burnTime = this.maxBurnTime;
            this.removeStack(FUEL_SLOT, 1);
            isBurning = true;
            dirty = true;
          }
        }

        if (isBurning) {
          this.progress++;
          if (this.progress % 2 == 0) dirty = true;
          if (this.progress >= maxProgress) {
            this.craftItem(recipeStack);
            this.progress = this.hasRecipe() ? 1 : 0;
            dirty = true;
          }
        } else if (this.progress > 0) {
          this.progress = 0;
          dirty = true;
        }
      } else if (this.progress > 0) {
        this.progress = 0;
        dirty = true;
      }
    }
    if (dirty) markDirty();
  }

  private void craftItem(ItemStack result) {
    if (getOccupiedInputSlots() == 1) {
      this.removeStack(0, 1);
    } else {
      for (int i : INPUT_SLOTS) {
        this.removeStack(i, 1);
      }
    }

    ItemStack currentOutput = getStack(OUTPUT_SLOT);
    if (currentOutput.isEmpty()) {
      this.setStack(OUTPUT_SLOT, result.copy());
    } else {
      currentOutput.increment(1);
    }
  }

  private boolean hasRecipe() {
    ItemStack result = getRecipe();
    if (result.isEmpty()) return false;
    int occupied = getOccupiedInputSlots();
    if (occupied == 1 && result.getItem().isFood()) return true;
    return occupied == CookingRecipeUtil.getRequiredCount(result);
  }

  private ItemStack getRecipe() {
    ItemStack customResult = CookingRecipeUtil.getCustomRecipeResult(this.inventory);
    if (!customResult.isEmpty()) return customResult;
    if (this.world != null) {
      ItemStack inputStack = this.getStack(0);
      if (!inputStack.isEmpty() && inputStack.getItem().isFood() && getOccupiedInputSlots() == 1) {
        return this.world.getRecipeManager()
            .getFirstMatch(RecipeType.SMELTING, new SimpleInventory(inputStack), this.world)
            .map(recipe -> recipe.getOutput(this.world.getRegistryManager()))
            .orElse(ItemStack.EMPTY);
      }
    }
    return ItemStack.EMPTY;
  }

  private int getOccupiedInputSlots() {
    int count = 0;
    for (int i : INPUT_SLOTS) {
      if (!getStack(i).isEmpty()) count++;
    }
    return count;
  }

  private int getBurnTime(ItemStack stack) {
    if (stack.isEmpty()) return 0;
    return AbstractFurnaceBlockEntity.createFuelTimeMap().getOrDefault(stack.getItem(), 0);
  }

  private boolean canInsertItemIntoOutputSlot(Item item) {
    return this.getStack(OUTPUT_SLOT).getItem() == item || this.getStack(OUTPUT_SLOT).isEmpty();
  }

  private boolean canInsertAmountIntoOutputSlot(ItemStack result) {
    return this.getStack(OUTPUT_SLOT).getCount() + result.getCount() <= getStack(OUTPUT_SLOT).getMaxCount();
  }

  public PropertyDelegate getPropertyDelegate() {
    return this.propertyDelegate;
  }

  @Override
  public boolean canInsert(int slot, ItemStack stack, @Nullable Direction side) {
    if (slot <= 8) {
      return stack.getItem().isFood() || stack.isOf(Items.GLISTERING_MELON_SLICE) || stack.isOf(Items.BOWL);
    } else if (slot == FUEL_SLOT) {
      return AbstractFurnaceBlockEntity.canUseAsFuel(stack);
    }
    return false;
  }

  @Override
  public boolean canExtract(int slot, ItemStack stack, Direction side) {
    return slot == OUTPUT_SLOT;
  }
}