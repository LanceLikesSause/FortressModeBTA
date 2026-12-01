package lancelikessause.fortressmode.mixin;

import lancelikessause.fortressmode.ModConfig;
import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.monster.MobMonster;
import net.minecraft.core.entity.monster.MobZombie;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MobMonster.class)
public class MonsterMixin {

	@ModifyConstant(method = "findPlayerToAttack", constant = @Constant(doubleValue = 16.0f))
	private double increaseZombieSearchDistance(double original) {
		Class<?> entityClass = this.getClass();
		if (MobZombie.class.isAssignableFrom(entityClass)) {
			return ModConfig.zombieSmellRange;
		} else if (MobMonster.class.isAssignableFrom(entityClass)) {
			return ModConfig.monsterSightRange;
		}
		return original;
	}

	@Redirect(
		method = "findPlayerToAttack",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/entity/monster/MobMonster;canEntityBeSeen(Lnet/minecraft/core/entity/Entity;)Z"
		)
	)
	private boolean makeZombiesTrackPlayersThroughBlocks(MobMonster mob, Entity player) {
		return mob instanceof MobZombie || mob.canEntityBeSeen(player);
	}

	/**Increase max health of monsters from 20 HP to 40 HP**/
	@ModifyConstant(method = "getMaxHealth", constant = @Constant(intValue = 20))
	private int setNewMaxHealth(int original) {
		Class<?> entityClass = this.getClass();
		if (MobZombie.class.isAssignableFrom(entityClass)) {
			return ModConfig.zombieMaxHealth;
		}
		return original;
	}

}
