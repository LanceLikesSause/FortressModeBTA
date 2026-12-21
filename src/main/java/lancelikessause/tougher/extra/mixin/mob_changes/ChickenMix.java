package lancelikessause.tougher.extra.mixin.mob_changes;

import net.minecraft.core.entity.EntityItem;
import net.minecraft.core.entity.animal.MobChicken;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MobChicken.class)
public abstract class ChickenMix {
	@Redirect(
		method = "onLivingUpdate",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/entity/animal/MobChicken;dropItem(II)Lnet/minecraft/core/entity/EntityItem;",
			ordinal = 1
		)
	)
	private EntityItem preventRandomFeatherDrop(MobChicken chicken, int itemId, int count) {
		return null;
	}
}
