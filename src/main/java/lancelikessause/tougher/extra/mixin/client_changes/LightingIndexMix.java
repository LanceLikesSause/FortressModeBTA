package lancelikessause.tougher.extra.mixin.client_changes;

import lancelikessause.tougher.extra.utils.DynamicLighting;
import net.minecraft.client.render.LightingCache;
import net.minecraft.core.world.WorldSource;
import net.minecraft.core.world.pos.TilePos;
import net.minecraft.core.world.pos.TilePosc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LightingCache.class)
public abstract class LightingIndexMix {
	@Shadow @Final private WorldSource access;
	@Shadow @Final private TilePos offset;

	@Redirect(
		method = "getLightIndex",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/world/WorldSource;getLightIndex(Lnet/minecraft/core/world/pos/TilePosc;I)B"
		)
	)
	private byte addCoalLanternLight(WorldSource world, TilePosc position, int emission) {
		return DynamicLighting.addLight(world.getLightIndex(position, emission), position);
	}
}
