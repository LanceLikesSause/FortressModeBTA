package lancelikessause.tougher.extra.mixin.client_changes;

import lancelikessause.tougher.extra.utils.DynamicLighting;
import net.minecraft.client.render.particle.Particle;
import net.minecraft.core.util.helper.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Particle.class)
public abstract class ParticleLightingMix {
	@Inject(method = "calcBrightness", at = @At("RETURN"), cancellable = true)
	private void addDynamicParticleBrightness(float partialTick, CallbackInfoReturnable<Float> cir) {
		Particle particle = (Particle) (Object) this;
		double x = MathHelper.lerp(particle.xo, particle.x, partialTick);
		double y = MathHelper.lerp(particle.yo, particle.y, partialTick);
		double z = MathHelper.lerp(particle.zo, particle.z, partialTick);
		int blockLight = DynamicLighting.dynamicBlockLight(x, y, z);
		float[] brightnessRamp = particle.world.getWorldType().getBrightnessRamp();
		cir.setReturnValue(Math.max(cir.getReturnValue(), brightnessRamp[blockLight]));
	}

	@Inject(method = "calcLightIndex", at = @At("RETURN"), cancellable = true)
	private void addDynamicParticleLight(float partialTick, CallbackInfoReturnable<Byte> cir) {
		Particle particle = (Particle) (Object) this;
		double x = MathHelper.lerp(particle.xo, particle.x, partialTick);
		double y = MathHelper.lerp(particle.yo, particle.y, partialTick);
		double z = MathHelper.lerp(particle.zo, particle.z, partialTick);
		cir.setReturnValue(DynamicLighting.addLight(cir.getReturnValue(), x, y, z));
	}
}
