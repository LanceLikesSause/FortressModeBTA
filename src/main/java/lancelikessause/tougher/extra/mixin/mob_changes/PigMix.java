package lancelikessause.tougher.extra.mixin.mob_changes;

import lancelikessause.tougher.TougherConfig;
import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.animal.MobPig;
import net.minecraft.core.item.Items;
import net.minecraft.core.WeightedRandomLootObject;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.util.helper.DamageType;
import net.minecraft.core.util.helper.MathHelper;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobPig.class)
public abstract class PigMix {
	@Unique static private int PIG_RAM_WAIT = 200;
	@Unique private int ramTimer = PIG_RAM_WAIT;
	@Unique static private int PIG_RAMMING_LENGTH = 300;
	@Unique private int rammingProgress;
	@Unique static private float PIG_RAMMING_SPEED = 0.08f;
	@Unique Vector3dc targetLastPos = null;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void lowerPorkchopDropRate(CallbackInfo ci) {
		MobPig pig = (MobPig) (Object) this;
		pig.mobDrops.removeIf(drop -> drop.getDefinedItemStack().getItem() == Items.FOOD_PORKCHOP_RAW);
		pig.mobDrops.add(new WeightedRandomLootObject(Items.FOOD_PORKCHOP_RAW.getDefaultStack(), 0, 2));
	}

	@Unique
	protected Entity findPlayerToRam() {
		MobPig pig = (MobPig) (Object) this;
		Player player = pig.world.getClosestPlayerToEntity(pig, 10);
		return player != null && !player.gamemode.hasHostileMobs() ? null : player;
	}

	@Inject(method = "hurt", at = @At("HEAD"))
	private void becomeAngryWhenAttacked(Entity attacker, int damage, DamageType type, CallbackInfoReturnable<Boolean> cir) {
		ramTimer = 0;
	}


	@Inject(method = "updateAI", at = @At("TAIL"))
	private void hostilePigUpdate(CallbackInfo ci) {
		if (TougherConfig.animalChanges) {
			MobPig pig = (MobPig) (Object) this;

			Player target = (Player) findPlayerToRam();
			if (target != null) {
				if (ramTimer == 0) {
					targetLastPos = target.getPosition(1, true);
				}

				ramTimer--;

				if (targetLastPos != null) {
					if (ramTimer <= 0) {
						rammingProgress--;

						double d = targetLastPos.x() - pig.x;
						double d1 = targetLastPos.z() - pig.z;
						float f2 = MathHelper.sqrt(d * d + d1 * d1);
						if (f2 > 2) {
							pig.xd = d / f2 * PIG_RAMMING_SPEED + pig.xd;
							pig.zd = d1 / f2 * PIG_RAMMING_SPEED + pig.zd;
						}
						//look at last target position
						float yaw = (float) (Math.atan2(d1, d) * 180.0 / Math.PI) - 90.0F;
						pig.setRot(yaw, pig.xRot);

						damageWhenRammedInto(target, pig.distanceTo(target));

						if (rammingProgress <= 0 || f2 < 2) {
							rammingProgress = PIG_RAMMING_LENGTH;
							ramTimer = pig.world.rand.nextInt(PIG_RAM_WAIT);
							targetLastPos = null;
						}
					}
				}
			}
		}
	}

	@Unique
	protected void damageWhenRammedInto(Entity entity, float distance) {
		MobPig pig = (MobPig) (Object) this;
		if (distance < 2.0F && entity.bb.maxY > pig.bb.minY && entity.bb.minY < pig.bb.maxY) {
			entity.hurt(pig, 3, DamageType.COMBAT);
			rammingProgress = 0;
		}
	}
}
