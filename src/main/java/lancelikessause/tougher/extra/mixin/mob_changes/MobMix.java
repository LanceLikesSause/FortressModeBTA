package lancelikessause.tougher.extra.mixin.mob_changes;

//import lancelikessause.tougher.core.entity.unused.MobWraith;
import net.minecraft.core.entity.monster.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(net.minecraft.core.entity.Mob.class)
public abstract class MobMix {

	@Unique private static final float SKELETON_MOVE_SPEED = 1f;
	@Unique private static final float CREEPER_MOVE_SPEED = 1f;
	@Unique private static final float MONSTER_KNOCKBACK = 0.2f;
	@Unique private static final float WRAITH_KNOCKBACK = 0.0f;

	/**find the Skeleton and Creeper's walking speed variable which is 0.7f and change it to 1.0f**/
	@ModifyConstant(method = "<init>", constant = @Constant(floatValue = 0.7F))
	private float increaseSpeed(float original) {
		Class<?> entityClass = this.getClass();
		if (MobSkeleton.class.isAssignableFrom(entityClass)) {
			return SKELETON_MOVE_SPEED;
		} else if (MobCreeper.class.isAssignableFrom(entityClass)) {
			return CREEPER_MOVE_SPEED;
		}
		return original;
	}

	/*** lower base knockback when attacking mobs and lower it more with shields**/
	@ModifyConstant(method = "knockBack", constant = @Constant(floatValue = 0.4f))
	private float lowerKnockback(float original) {
		Class<?> entityClass = this.getClass();
		//if (MobWraith.class.isAssignableFrom(entityClass)) {
		//	original = WRAITH_KNOCKBACK;
		//}
		if (MobMonster.class.isAssignableFrom(entityClass)) {
			original = MONSTER_KNOCKBACK;
		}

		/*Mob mob = (Mob) (Object) this;
		ItemStack heldItem;
		if (mob instanceof Player player) {
			heldItem = player.getHeldItem();
		}
		else {
			heldItem = null;
		}
		if (heldItem != null && heldItem.getItem() instanceof ItemShield) {
			original -= ((ItemShield) heldItem.getItem()).getKnockbackReduction();
			if (original < 0) { original = 0; }
		}
		 */

		return original;
	}



	/*
	/**reduce damage when holding a shield and make hammers deal more damage when falling
	@ModifyArg(
		method = "hurt",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/entity/Mob;damageEntity(ILnet/minecraft/core/util/helper/DamageType;)V"
		),
		index = 0
	)
	private int specialItemEffects(int damage, @Local(argsOnly = true) Entity attacker) {
		Mob mob = (Mob) (Object) this;
		ItemStack heldItem;
		if (mob instanceof Player player) {
			heldItem = player.getHeldItem();
		} else {
			heldItem = null;
		}
		if (heldItem != null) {
			if (heldItem.getItem() instanceof ItemShield) {
				heldItem.damageItem(1, mob);
				if (heldItem.stackSize <= 0) {
					if (mob instanceof Player player) {
						player.setHeldItem(null);
					}
				}
				damage -= ((ItemShield) heldItem.getItem()).getProtection();
				if (damage < 0) { damage = 0; }
			}
		}

		if (attacker instanceof Player player) {
			ItemStack attackingItem = player.getHeldItem();
			if (attackingItem != null && attackingItem.getItem() instanceof ItemHammer hammer) {
				damage += hammer.getFallDamageBonus(player.fallDistance);
			}
		}

		return damage;
	}
	 */
}
