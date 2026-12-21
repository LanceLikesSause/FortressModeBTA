package lancelikessause.tougher.extra.mixin.block_changes;

import net.minecraft.core.block.BlockLogicTorch;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.Items;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePosc;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.Mixin;

import java.util.Random;

@Mixin(BlockLogicTorch.class)
public abstract class TorchMix {

	@Inject(method = "updateTick", at = @At("TAIL"))
	private void torchUpdateTick(World world, TilePosc tilePos, Random rand, boolean isRandomTick, CallbackInfo ci) {
		if (world.isBlockBeingRainedOn(tilePos)) {
			world.setBlockTypeNotify(tilePos, Blocks.AIR);
			world.dropItem(tilePos, new ItemStack(Items.STICK, 1));
		}
	}
}
