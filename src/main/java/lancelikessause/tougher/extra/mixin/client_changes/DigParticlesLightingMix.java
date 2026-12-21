package lancelikessause.tougher.extra.mixin.client_changes;

import lancelikessause.tougher.extra.utils.DynamicLighting;
import net.minecraft.client.render.particle.Particle;
import net.minecraft.client.render.particle.ParticleBlockBreaking;
import net.minecraft.core.util.helper.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleBlockBreaking.class)
public abstract class DigParticlesLightingMix {
	@Inject(method = "calcLightIndex", at = @At("RETURN"), cancellable = true)
	private void addDynamicBlockBreakingLight(float partialTick, CallbackInfoReturnable<Byte> cir) {
		Particle particle = (Particle) (Object) this;
		double x = MathHelper.lerp(particle.xo, particle.x, partialTick);
		double y = MathHelper.lerp(particle.yo, particle.y, partialTick);
		double z = MathHelper.lerp(particle.zo, particle.z, partialTick);
		cir.setReturnValue(DynamicLighting.addLight(cir.getReturnValue(), x, y, z));
	}
}
