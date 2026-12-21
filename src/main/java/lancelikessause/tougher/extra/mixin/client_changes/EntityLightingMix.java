package lancelikessause.tougher.extra.mixin.client_changes;

import lancelikessause.tougher.extra.utils.DynamicLighting;
import net.minecraft.core.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityLightingMix {
	@Inject(method = "calcLightIndex", at = @At("RETURN"), cancellable = true)
	private void addDynamicEntityLight(float partialTick, CallbackInfoReturnable<Byte> cir) {
		Entity entity = (Entity) (Object) this;
		cir.setReturnValue(DynamicLighting.addLight(cir.getReturnValue(), entity.x,
			entity.y - entity.heightOffset + entity.ySlideOffset + entity.bbHeight * 0.66,
			entity.z));
	}
}
