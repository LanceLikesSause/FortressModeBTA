package lancelikessause.fortressmode.mixin;

import lancelikessause.fortressmode.ModConfig;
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
public abstract class PigMixin {
	@Unique private int ramCountdown = ModConfig.pigRamWait;
	@Unique private int rammingLength = 60;
	@Unique private int rammingProgress;
	@Unique private float rammingSpeed = 0.1f;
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
		ramCountdown = 0;
	}


	@Inject(method = "updateAI", at = @At("TAIL"))
	private void hostilePigUpdate(CallbackInfo ci) {
		MobPig pig = (MobPig) (Object) this;
		Player target = (Player) findPlayerToRam();
		if (target != null) {
			if (ramCountdown == 0) {
				targetLastPos = target.getPosition(1, true);
			}

			ramCountdown--;

			if (targetLastPos != null) {
				if (ramCountdown <= 0) {
					rammingProgress--;

					pig.lookAt(target, 180.0F, 180.0F);

					double d = targetLastPos.x() - pig.x;
					double d1 = targetLastPos.z() - pig.z;
					float f2 = MathHelper.sqrt(d * d + d1 * d1);
					if (f2 > 2) {
						pig.xd = d / f2 * rammingSpeed + pig.xd;
						pig.zd = d1 / f2 * rammingSpeed + pig.zd;
					}

					damageWhenRammedInto(target, pig.distanceTo(target));

					if (rammingProgress <= 0) {
						rammingProgress = rammingLength;
						ramCountdown = pig.world.rand.nextInt(ModConfig.pigRamWait);
						targetLastPos = null;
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
