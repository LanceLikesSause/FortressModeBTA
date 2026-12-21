package lancelikessause.tougher.extra.mixin.client_changes;

import net.minecraft.client.Minecraft;
import net.minecraft.client.render.FogManager;
import net.minecraft.client.render.FogManager.FogState;
import net.minecraft.client.render.FogManager.FogState.Mode;
import net.minecraft.core.world.type.WorldTypes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogManager.class)
public class CaveFogMix {
	@Shadow @Final public Minecraft mc;

	@Shadow public float fogRed;
	@Shadow public float fogGreen;
	@Shadow public float fogBlue;

	@Inject(method = "setupFog", at = @At("RETURN"))
	private void createCaveFog(int fogMode, float partialTick, float viewDistance, FogState currentState,
		CallbackInfoReturnable<FogState> cir) {
		if (probablyInACaveTrust()) {
			FogState state = cir.getReturnValue();
			state.fogColor.set(0.0F, 0.0F, 0.0F, 1.0F);
			state.fogMode = Mode.EXP;
			state.fogDensity = 0.10F;
			state.fogStart = 0.0F;
			state.fogEnd = 20.0F;
		}
	}

	private boolean probablyInACaveTrust() {
		if (mc.currentWorld == null || mc.activeCamera == null) return false;
		var cameraPos = mc.activeCamera.getTilePos();
		if (mc.currentWorld.canBlockSeeSky(cameraPos)) return false;
		if (mc.currentWorld.getWorldType() == WorldTypes.OVERWORLD_EXTENDED) {
			return cameraPos.y() < 128;
		}
		else {
			return cameraPos.y() < 64;
		}
	}

}
