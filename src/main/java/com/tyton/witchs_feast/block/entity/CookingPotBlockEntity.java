package com.tyton.witchs_feast.block.entity;

import com.tyton.witchs_feast.block.custom.CookingPotBlock;
import com.tyton.witchs_feast.screen.CookingPotScreenHandler;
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
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CookingPotBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(10, ItemStack.EMPTY);
  private static final int OUTPUT_SLOT = 9;

  public final PropertyDelegate propertyDelegate;
  private int progress = 0;
  private int maxProgress = 72; // Default cooking time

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
  protected void writeNbt(NbtCompound nbt) {
    super.writeNbt(nbt);
    Inventories.writeNbt(nbt, inventory);
    nbt.putInt("cooking_pot.progress", progress);
    nbt.putInt("cooking_pot.max_progress", maxProgress);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    Inventories.readNbt(nbt, inventory);
    this.progress = nbt.getInt("cooking_pot.progress");
    // Fix for instant cooking: ensure maxProgress isn't 0 after loading
    int savedMax = nbt.getInt("cooking_pot.max_progress");
    this.maxProgress = savedMax > 0 ? savedMax : 72;
  }

  public static void tick(World world, BlockPos pos, BlockState state, CookingPotBlockEntity be) {
    if (world.isClient) return;

    // 1. Gather info
    boolean isHeated = isHeatSourceActive(world, pos.down());
    ItemStack recipeResult = CookingRecipeUtil.getCustomRecipeResult(state.getBlock(), be.inventory);
    boolean canCraft = !recipeResult.isEmpty() && be.canAcceptOutput(recipeResult);

    // 2. Update Heat BlockState (LIT)
    if (state.get(CookingPotBlock.LIT) != isHeated) {
      state = state.with(CookingPotBlock.LIT, isHeated);
      world.setBlockState(pos, state, 3);
    }

    // 3. Progress Logic
    if (isHeated && canCraft) {
      be.progress++;
      if (be.progress >= be.maxProgress) {
        be.craftItem(recipeResult);
        be.progress = 0;
      }
    } else {
      if (be.progress > 0) {
        be.progress = Math.max(be.progress - 1, 0);
      }
    }

    // 4. Update Visual States and save
    be.updateBlockStates(state);
    be.markDirty();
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

  private void updateBlockStates(BlockState state) {
    if (world == null) return;

    // "Full" if progress > 0 OR there is an item in the output
    boolean shouldLookFull = progress > 0 || !this.getStack(OUTPUT_SLOT).isEmpty();
    // Spoon only stirs if we are actively moving progress forward
    boolean isStirring = progress > 0 && isHeatSourceActive(world, pos.down());

    BlockState newState = state;
    if (state.contains(CookingPotBlock.HAS_OUTPUT)) {
      newState = newState.with(CookingPotBlock.HAS_OUTPUT, shouldLookFull);
    }
    if (state.contains(CookingPotBlock.IS_STIRRING)) {
      newState = newState.with(CookingPotBlock.IS_STIRRING, isStirring);
    }

    if (newState != state) {
      world.setBlockState(pos, newState, 3);
    }
  }

  private static boolean isHeatSourceActive(World world, BlockPos pos) {
    BlockState state = world.getBlockState(pos);
    if (state.isIn(net.minecraft.registry.tag.BlockTags.FIRE)) return true;
    if (state.getBlock() instanceof net.minecraft.block.CampfireBlock) {
      return state.get(net.minecraft.block.CampfireBlock.LIT);
    }
    BlockEntity belowBe = world.getBlockEntity(pos);
    if (belowBe instanceof CookingRangeBlockEntity range) {
      return range.getBurnTime() > 0 || range.tryConsumeFuel();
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
