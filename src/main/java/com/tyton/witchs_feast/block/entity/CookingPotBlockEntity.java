package com.tyton.witchs_feast.block.entity;

import com.tyton.witchs_feast.block.custom.CookingPotBlock;
import com.tyton.witchs_feast.block.custom.CookingRangeBlock;
import com.tyton.witchs_feast.screen.CookingPotScreenHandler;
import com.tyton.witchs_feast.util.CookingRecipeUtil;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.CampfireBlock;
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
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CookingPotBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  /**
   * Ticks for the spoon to go once around the pot; the renderer and the particles share it.
   */
  public static final float STIR_PERIOD = 24f;

  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(10, ItemStack.EMPTY);
  private static final int OUTPUT_SLOT = 9;

  public final PropertyDelegate propertyDelegate;
  private int progress = 0;
  private int maxProgress = 72; // Default cooking time

  // The recipe is looked up when the ingredients change, not on every tick
  private ItemStack cachedResult = ItemStack.EMPTY;
  private boolean recipeDirty = true;

  public CookingPotBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.COOKING_POT_BLOCK_ENTITY, pos, state);
    this.propertyDelegate = new PropertyDelegate() {
      @Override
      public int get(int index) {
        return switch (index) {
          case 0 -> CookingPotBlockEntity.this.progress;
          case 1 -> CookingPotBlockEntity.this.maxProgress;
          default -> 0;
        };
      }

      @Override
      public void set(int index, int value) {
        switch (index) {
          case 0 -> CookingPotBlockEntity.this.progress = value;
          case 1 -> CookingPotBlockEntity.this.maxProgress = value;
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
  public void setStack(int slot, ItemStack stack) {
    ImplementedInventory.super.setStack(slot, stack);
    if (slot < OUTPUT_SLOT) recipeDirty = true;
  }

  @Override
  public ItemStack removeStack(int slot, int count) {
    ItemStack removed = ImplementedInventory.super.removeStack(slot, count);
    if (slot < OUTPUT_SLOT && !removed.isEmpty()) recipeDirty = true;
    return removed;
  }

  @Override
  public ItemStack removeStack(int slot) {
    ItemStack removed = ImplementedInventory.super.removeStack(slot);
    if (slot < OUTPUT_SLOT && !removed.isEmpty()) recipeDirty = true;
    return removed;
  }

  private static final int[] ALL_SLOTS = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

  // ImplementedInventory's version allocates a new array on every call, and hoppers call it constantly
  @Override
  public int[] getAvailableSlots(Direction side) {
    return ALL_SLOTS;
  }

  // Closes the screen when the player walks away or the block is removed
  @Override
  public boolean canPlayerUse(PlayerEntity player) {
    return Inventory.canPlayerUse(this, player);
  }

  @Override
  public boolean canInsert(int slot, ItemStack stack, @Nullable Direction side) {
    return slot < OUTPUT_SLOT;
  }

  @Override
  public boolean canExtract(int slot, ItemStack stack, Direction side) {
    return slot == OUTPUT_SLOT;
  }

  @Override
  protected void writeNbt(NbtCompound nbt) {
    super.writeNbt(nbt);
    Inventories.writeNbt(nbt, inventory);
    nbt.putInt("cooking_pot.progress", progress);
    nbt.putInt("cooking_pot.max_progress", maxProgress);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    this.inventory.clear();   // readNbt only writes non-empty slots, so clear first or old items linger
    Inventories.readNbt(nbt, inventory);
    this.progress = nbt.getInt("cooking_pot.progress");
    int savedMax = nbt.getInt("cooking_pot.max_progress");
    this.maxProgress = savedMax > 0 ? savedMax : 72;
    this.recipeDirty = true;
  }

  private void refreshRecipe(BlockState state) {
    this.cachedResult = CookingRecipeUtil.getCustomRecipeResult(state.getBlock(), inventory);
    this.recipeDirty = false;
  }

  public static void tick(World world, BlockPos pos, BlockState state, CookingPotBlockEntity be) {
    if (world.isClient) {
      clientTick(world, pos, state);
      return;
    }
    if (be.recipeDirty) be.refreshRecipe(state);

    ItemStack recipeResult = be.cachedResult;
    boolean canCraft = !recipeResult.isEmpty() && be.canAcceptOutput(recipeResult);
    boolean isHeated = isHeatSourceActive(world, pos.down(), canCraft);

    boolean important = false;

    if (state.get(CookingPotBlock.LIT) != isHeated) {
      state = state.with(CookingPotBlock.LIT, isHeated);
      world.setBlockState(pos, state, 3);
      important = true;
    }

    int before = be.progress;
    if (isHeated && canCraft) {
      be.progress++;
      if (be.progress >= be.maxProgress) {
        be.craftItem(recipeResult);
        be.progress = 0;
        important = true;
      }
    } else if (be.progress > 0) {
      be.progress = Math.max(be.progress - 1, 0);
    }

    if (be.updateBlockStates(state, isHeated)) important = true;

    if (important || (be.progress != before && world.getTime() % 20 == 0)) {
      be.markDirty();
    }
  }

  /**
   * Steam-like trail behind the spoon. Runs every tick on the client, so the rate doesn't depend on FPS.
   */
  private static void clientTick(World world, BlockPos pos, BlockState state) {
    if (!state.get(CookingPotBlock.IS_STIRRING) || world.random.nextFloat() >= 0.3f) return;
    float angle = (world.getTime() % STIR_PERIOD) / STIR_PERIOD * (float) (Math.PI * 2.0) - 0.4f;
    double radius = 0.15;
    world.addParticle(ParticleTypes.WITCH,
        pos.getX() + 0.5 + Math.cos(angle) * radius,
        pos.getY() + 0.45,
        pos.getZ() + 0.5 + Math.sin(angle) * radius,
        0, 0.01, 0);
  }

  private boolean canAcceptOutput(ItemStack result) {
    ItemStack out = this.getStack(OUTPUT_SLOT);
    if (out.isEmpty()) return true;
    if (!out.isOf(result.getItem())) return false;
    return out.getCount() + result.getCount() <= out.getMaxCount();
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
    }
  }

  private boolean updateBlockStates(BlockState state, boolean isHeated) {
    if (world == null) return false;

    boolean shouldLookFull = progress > 0 || !this.getStack(OUTPUT_SLOT).isEmpty();
    boolean isStirring = progress > 0 && isHeated;

    BlockState newState = state;
    if (state.contains(CookingPotBlock.HAS_OUTPUT)) {
      newState = newState.with(CookingPotBlock.HAS_OUTPUT, shouldLookFull);
    }
    if (state.contains(CookingPotBlock.IS_STIRRING)) {
      newState = newState.with(CookingPotBlock.IS_STIRRING, isStirring);
    }

    if (newState != state) {
      world.setBlockState(pos, newState, 3);
      return true;
    }
    return false;
  }

  private static boolean isHeatSourceActive(World world, BlockPos pos, boolean wantsHeat) {
    BlockState state = world.getBlockState(pos);
    if (state.isIn(BlockTags.FIRE)) return true;
    if (state.getBlock() instanceof CampfireBlock) {
      return state.get(CampfireBlock.LIT);
    }
    if (wantsHeat && state.getBlock() instanceof CookingRangeBlock
        && world.getBlockEntity(pos) instanceof CookingRangeBlockEntity range) {
      return range.requestHeat();
    }
    return false;
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity player, PacketByteBuf buf) {
    buf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("block.witchs_feast.cooking_pot");
  }

  @Nullable
  @Override
  public ScreenHandler createMenu(int syncId, PlayerInventory inv, PlayerEntity player) {
    return new CookingPotScreenHandler(syncId, inv, this, this.propertyDelegate);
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
}