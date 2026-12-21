package lancelikessause.tougher.extra.mixin.block_changes;

import net.minecraft.core.block.BlockLogicFlowerStackable;
import net.minecraft.core.enums.EnumDropCause;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.world.World;
import net.minecraft.core.block.entity.TileEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockLogicFlowerStackable.class)

public class FlowerMixin {
	@Inject(method = "getBreakResult", at = @At("HEAD"), cancellable = true)
	private void onlyDropIfHitDirectly(World world, EnumDropCause cause, int data, TileEntity tileEntity,
										  CallbackInfoReturnable<ItemStack[]> cir) {
		if (cause == EnumDropCause.WORLD) {
			cir.setReturnValue(null);
		}
	}
}

