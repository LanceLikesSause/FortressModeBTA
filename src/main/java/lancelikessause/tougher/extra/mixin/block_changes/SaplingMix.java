package lancelikessause.tougher.extra.mixin.block_changes;

import net.minecraft.core.block.BlockLogicSaplingBase;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePosc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Random;

@Mixin(BlockLogicSaplingBase.class)
public abstract class SaplingMix {
	@Shadow
	public abstract void growTree(World world, TilePosc tilePos, Random random);

	@Redirect(
		method = "onBonemealUsed",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/block/BlockLogicSaplingBase;growTree(Lnet/minecraft/core/world/World;Lnet/minecraft/core/world/pos/TilePosc;Ljava/util/Random;)V"
		)
	)
	private void growTreeSometimes(BlockLogicSaplingBase sapling, World world, TilePosc tilePos, Random random) {
		if (random.nextInt(10) == 0) {
			sapling.growTree(world, tilePos, random);
		}
		world.spawnParticle("smoke", tilePos.x()+0.5, tilePos.y() , tilePos.z()+0.5,
			0, 0, 0, 0, true);
	}
}
