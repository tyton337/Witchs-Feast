package com.tyton.witchs_feast.block.entity;

import com.tyton.witchs_feast.block.custom.CookingRangeBlock;
import com.tyton.witchs_feast.screen.CookingRangeScreenHandler;
import com.tyton.witchs_feast.util.CookingRecipeUtil;
import net.fabricmc.fabric.api.registry.FuelRegistry;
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

import java.util.Map;

public class CookingRangeBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(11, ItemStack.EMPTY);

  private static final int[] INPUT_SLOTS = {0, 1, 2, 3, 4, 5, 6, 7, 8};
  private static final int FUEL_SLOT = 9;
  private static final int OUTPUT_SLOT = 10;
  private static final Map<Item, Integer> FUEL_TIME_MAP = AbstractFurnaceBlockEntity.createFuelTimeMap();

  protected final PropertyDelegate propertyDelegate;
  private int progress = 0;
  private int maxProgress = 72;
  private int burnTime = 0;
  private int maxBurnTime = 0;
  private ItemStack cachedRecipe = ItemStack.EMPTY;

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
      public int size() { return 4; }
    };
  }

  public boolean isBurning() {
    return this.burnTime > 0;
  }

  @Override
  public DefaultedList<ItemStack> getItems() {
    return inventory;
  }

  @Override
  public void setStack(int slot, ItemStack stack) {
    ItemStack existing = inventory.get(slot);
    boolean sameItem = !stack.isEmpty() && ItemStack.canCombine(existing, stack);
    inventory.set(slot, stack);
    if (stack.getCount() > stack.getMaxCount()) {
      stack.setCount(stack.getMaxCount());
    }
    if (slot >= 0 && slot <= 8 && !sameItem) {
      this.cachedRecipe = this.getRecipeFromManager();
      this.markDirty();
    }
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
    this.cachedRecipe = this.getRecipeFromManager();
  }

  @Override
  public NbtCompound toInitialChunkDataNbt() { return createNbt(); }

  @Nullable
  @Override
  public Packet<ClientPlayPacketListener> toUpdatePacket() {
    return BlockEntityUpdateS2CPacket.create(this);
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity player, PacketByteBuf buf) {
    buf.writeBlockPos(this.pos);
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
    if (!(world.getBlockState(pos).getBlock() instanceof CookingRangeBlock)) return;

    boolean dirty = false;
    boolean isBurning = this.burnTime > 0;

    if (isBurning) {
      this.burnTime--;
      dirty = true;
    }

    ItemStack recipeStack = this.cachedRecipe;
    boolean hasValidRecipe = !recipeStack.isEmpty() && hasRecipe() && canOutput(recipeStack);

    if (hasValidRecipe) {
      if (!isBurning) {
        ItemStack fuelStack = getStack(FUEL_SLOT);
        int fuelTime = getFuelTime(fuelStack);
        if (fuelTime > 0) {
          this.maxBurnTime = fuelTime;
          this.burnTime = fuelTime;
          Item fuelItem = fuelStack.getItem();
          fuelStack.decrement(1);
          if (fuelStack.isEmpty()) {
            Item remainder = fuelItem.getRecipeRemainder();
            setStack(FUEL_SLOT, remainder == null ? ItemStack.EMPTY : new ItemStack(remainder));
          }
          isBurning = true;
          dirty = true;
        }
      }

      if (isBurning) {
        this.progress++;
        if (this.progress >= maxProgress) {
          craftItem(recipeStack);
          this.progress = 0;
        }
        dirty = true;
      }
    } else if (this.progress > 0) {
      this.progress = 0;
      dirty = true;
    }

    if (dirty) {
      markDirty();
      BlockState currentState = world.getBlockState(pos);
      if (currentState.getBlock() instanceof CookingRangeBlock
          && currentState.get(CookingRangeBlock.LIT) != isBurning) {
        BlockState newState = currentState.with(CookingRangeBlock.LIT, isBurning);
        world.setBlockState(pos, newState, 3);
        world.updateListeners(pos, currentState, newState, 3);
      }
    }
  }

  private void craftItem(ItemStack result) {
    int occupied = getOccupiedInputSlots();
    for (int i : INPUT_SLOTS) {
      ItemStack stack = getStack(i);
      if (!stack.isEmpty()) {
        stack.decrement(1);
        if (occupied == 1) break;
      }
    }

    ItemStack currentOutput = getStack(OUTPUT_SLOT);
    if (currentOutput.isEmpty()) {
      setStack(OUTPUT_SLOT, result.copy());
    } else if (currentOutput.isOf(result.getItem())) {
      currentOutput.increment(result.getCount());
    }

    this.cachedRecipe = getRecipeFromManager();
  }

  private boolean hasRecipe() {
    ItemStack result = this.cachedRecipe;
    if (result.isEmpty()) return false;
    int occupied = getOccupiedInputSlots();
    if (occupied == 1 && result.getItem().isFood()) return true;
    return occupied == CookingRecipeUtil.getRequiredCount(result);
  }

  private boolean canOutput(ItemStack result) {
    ItemStack output = getStack(OUTPUT_SLOT);
    if (output.isEmpty()) return true;
    return output.isOf(result.getItem())
        && output.getCount() + result.getCount() <= output.getMaxCount();
  }

  private ItemStack getRecipeFromManager() {
    ItemStack customResult = CookingRecipeUtil.getCustomRecipeResult(
        this.getCachedState().getBlock(), this.inventory);
    if (!customResult.isEmpty()) return customResult;

    if (this.world != null) {
      ItemStack inputStack = ItemStack.EMPTY;
      for (int i : INPUT_SLOTS) {
        if (!getStack(i).isEmpty()) {
          inputStack = getStack(i);
          break;
        }
      }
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

  private int getFuelTime(ItemStack stack) {
    if (stack.isEmpty()) return 0;
    return FUEL_TIME_MAP.getOrDefault(stack.getItem(), 0);
  }

  @Override
  public boolean canInsert(int slot, ItemStack stack, @Nullable Direction side) {
    if (slot <= 8) return true;
    return slot == FUEL_SLOT && AbstractFurnaceBlockEntity.canUseAsFuel(stack);
  }

  @Override
  public boolean canExtract(int slot, ItemStack stack, Direction side) {
    return slot == OUTPUT_SLOT;
  }

  public boolean tryConsumeFuel() {
    ItemStack fuelStack = getStack(FUEL_SLOT);
    if (!fuelStack.isEmpty()) {
      Integer fuelTime = FuelRegistry.INSTANCE.get(fuelStack.getItem());
      if (fuelTime != null && fuelTime > 0) {
        this.maxBurnTime = fuelTime;
        this.burnTime = fuelTime;
        fuelStack.decrement(1);
        markDirty();
        return true;
      }
    }
    return false;
  }

  public int getBurnTime() {
    return this.burnTime;
  }
}