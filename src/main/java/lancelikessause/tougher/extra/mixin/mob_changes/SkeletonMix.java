package lancelikessause.tougher.extra.mixin.mob_changes;

import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.monster.MobSkeleton;
import net.minecraft.core.util.helper.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobSkeleton.class)
public abstract class SkeletonMix {

	@Unique private static final float SKELETON_PROJETILE_SPEED = 0.7f;
	@Unique private static final int SKELETON_SHOOT_RATE = 25;
	@Unique private static final float SKELETON_RETREAT_RANGE = 5f;
	@Unique private static final float SKELETON_RETREAT_SPEED = 0.06f;

	/**Increase the skeleton's arrow's speed**/
	@ModifyConstant(method = "attackEntity", constant = @Constant(floatValue = 0.6f))
	private float increaseArrowSpeed(float original) {
		return SKELETON_PROJETILE_SPEED;
	}

	/**Increase the skeleton's rate of firing arrows at the target/player**/
	@ModifyConstant(method = "attackEntity", constant = @Constant(intValue = 30))
	private int increaseFireRate(int original) {
		return SKELETON_SHOOT_RATE;
	}

	/**back away from the player**/
	@Inject(method = "attackEntity", at = @At("HEAD"))
	private void backUpFromTarget(Entity target, float distance, CallbackInfo ci) {
		Entity skeleton = (MobSkeleton) (Object) this;
		if (!skeleton.world.isClientSide && distance < SKELETON_RETREAT_RANGE) {
			double dx = target.x - skeleton.x;
			double dz = target.z - skeleton.z;
			double horizontalDistance = MathHelper.sqrt(dx * dx + dz * dz);

			if (horizontalDistance > 0.001) {
				skeleton.xd -= dx / horizontalDistance * SKELETON_RETREAT_SPEED;
				skeleton.zd -= dz / horizontalDistance * SKELETON_RETREAT_SPEED;
			}

			if (skeleton.onGround && skeleton.horizontalCollision) {
				skeleton.yd = 0.42D;
			}
		}
	}
}
