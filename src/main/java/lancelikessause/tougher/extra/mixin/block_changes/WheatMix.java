package lancelikessause.tougher.extra.mixin.block_changes;

import net.minecraft.core.block.BlockLogicCropsWheat;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePosc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(BlockLogicCropsWheat.class)
public abstract class WheatMix {

	@Redirect(
		method = "onBonemealUsed",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/world/World;setBlockDataNotify(Lnet/minecraft/core/world/pos/TilePosc;I)Z"
		)
	)
	private boolean growOneStage(World world, TilePosc pos, int ignoredMaxStage) {
		return world.setBlockDataNotify(pos, world.getBlockData(pos) + 1);
	}
}
