package lancelikessause.tougher.extra.mixin.block_changes;

import net.minecraft.core.block.BlockLogicLeavesBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(BlockLogicLeavesBase.class)
public abstract class LeavesMix {

	@ModifyConstant(method = "getBreakResult", constant = @org.spongepowered.asm.mixin.injection.Constant(floatValue = 20.0F))
	private float lowerSaplingDropChance(float chanceDenominator) {return 200f;}
}
