package lancelikessause.fortressmode.mixin;

import lancelikessause.fortressmode.ModConfig;
import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.MobPathfinder;
import net.minecraft.core.entity.monster.MobMonster;
import net.minecraft.core.entity.monster.MobZombie;
import net.minecraft.core.world.pathfinder.Path;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MobPathfinder.class)
public abstract class PathfindingMixin {
	@Shadow
	protected Path pathToEntity;

	@Shadow
	protected abstract Entity findPlayerToAttack();

	/**changes if the mob will follow its pathfinding or if fit will follow its target directly**/
	@Redirect(
		method = "updateAI",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/entity/MobPathfinder;lookAt(Lnet/minecraft/core/entity/Entity;FF)V"
		)
	)
	private void keepFacingPathWhileNavigating(MobPathfinder mob, Entity target, float maxYawChange, float maxPitchChange) {
		if (this.pathToEntity == null) {
			mob.lookAt(target, maxYawChange, maxPitchChange);
		}
	}

	/**Increase the distance at which zombies will look for a player to follow**/
	@ModifyConstant(method = "updateAI", constant = @Constant(floatValue = 16.0f))
	private float increaseZombieSearchDistance(float original) {
		Class<?> entityClass = this.getClass();
		if (MobZombie.class.isAssignableFrom(entityClass)) {
			return ModConfig.zombieSmellRange;
		} else if (MobMonster.class.isAssignableFrom(entityClass)) {
			return ModConfig.monsterSightRange;
		}
		return original;
	}
}
