package lancelikessause.tougher.extra.mixin.client_changes;

import net.minecraft.client.render.LightmapHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightmapHelper.class)
public abstract class HardcoreDarknessMix {
	@Inject(method = "setLightmapTextureData", at = @At("HEAD"))
	private void tougher$makeUnlitTexelBlack(int[] lightmapData, CallbackInfo ci) {
		if (lightmapData.length > 0) {
			lightmapData[0] = 0xFF000000;
		}
	}
}
