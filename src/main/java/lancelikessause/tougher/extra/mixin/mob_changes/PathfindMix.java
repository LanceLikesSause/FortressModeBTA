package lancelikessause.tougher.extra.mixin.mob_changes;

import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.MobPathfinder;
import net.minecraft.core.world.pathfinder.Path;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MobPathfinder.class)
public abstract class PathfindMix {

	@Unique private static float EXTENDED_SEARCH_RANGE = 40f;

	@Shadow protected Path pathToEntity;

	/**mobs will now face their path unless that target is on the same Y level then it'll face the target directly**/
	@Redirect(
		method = "updateAI",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/entity/MobPathfinder;lookAt(Lnet/minecraft/core/entity/Entity;FF)V"
		)
	)
	private void reworkFacingDirection(MobPathfinder mob, Entity target, float maxYawChange, float maxPitchChange) {
		if (pathToEntity == null) {
			mob.lookAt(target, maxYawChange, maxPitchChange);
		}
	}

	/**Increase the maximum distance used when calculating a path to a target.**/
	@ModifyConstant(method = "updateAI", constant = @Constant(floatValue = 16.0f))
	private float increasePathSearchDistance(float original) {
		return EXTENDED_SEARCH_RANGE;
	}
}
