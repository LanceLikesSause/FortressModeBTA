package lancelikessause.tougher.extra.mixin.mob_changes;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.entity.Mob;
import net.minecraft.core.entity.monster.MobSlime;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.util.helper.DamageType;
import net.minecraft.core.util.helper.MathHelper;
import net.minecraft.core.world.weather.Weather;
import org.joml.primitives.AABBd;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(MobSlime.class)
public abstract class SlimeMix {

	@Unique private static final int SLIME_JUMP_DELAY = 4;
	@Unique private static final int SLIME_MAX_HEALTH = 10;
	@Unique private static final int SWIM_REDIRECT_WAIT = 100;
	@Unique private int swimTimer;
	@Unique private double swimDirectionX;
	@Unique private double swimDirectionZ;

	@ModifyReturnValue(method = "getMaxHealth", at = @At(value = "RETURN"))
	public int getMaxHealth(int original) {
		return original + SLIME_MAX_HEALTH;
	}

    @ModifyConstant(method = "<init>*", constant = @Constant(intValue = 20))
    private int decreaseJumpDelay(int original) {return SLIME_JUMP_DELAY;}

	@Inject(method = "tick", at = @At("TAIL"))
	private void slimesCaptureMobs(CallbackInfo ci) {
		MobSlime thisSlime = (MobSlime)(Object)this;
		if (thisSlime.getHealth() < 1) {
			thisSlime.ejectRider();
			return;
		}
		int size = thisSlime.getSlimeSize();
		double touchDistance = size == 1 ? 1.0 : 0.6 * size;
		AABBd touchArea = new AABBd(thisSlime.bb);
		MathHelper.aabbGrow(touchArea, touchDistance, touchDistance, touchDistance, touchArea);
		List<Mob> nearbyMobs = thisSlime.world.getEntitiesWithinAABB(Mob.class, touchArea);

		for (Mob mob : nearbyMobs) {
			if ((mob instanceof MobSlime) || mob == thisSlime || !thisSlime.canEntityBeSeen(mob) || (double) thisSlime.distanceTo(mob) >= touchDistance
			|| mob instanceof Player && !((Player) mob).getGamemode().hasHostileMobs()) {
				continue;
			}

			if (size > 1 && thisSlime.passenger == null && mob.vehicle == null) {
				mob.startRiding(thisSlime);
			}

			if (mob.hurt(thisSlime, size, DamageType.COMBAT)) {
				thisSlime.world.playSoundAtEntity(null, thisSlime, "mob.slimeattack", 1.0F,
					(thisSlime.world.rand.nextFloat() - thisSlime.world.rand.nextFloat()) * 0.2F + 1.0F);
			}

		}
	}

	@Inject(method = "updateAI", at = @At("TAIL"))
	private void slimeSwimming(CallbackInfo ci) {
		MobSlime thisSlime = (MobSlime) (Object) this;
		if (thisSlime.isInWater()) {
			thisSlime.yd += 0.04D;
			if (swimTimer <= 0) {
				double angle = thisSlime.world.rand.nextDouble() * Math.PI * 2.0;
				swimDirectionX = Math.cos(angle);
				swimDirectionZ = Math.sin(angle);
				swimTimer = SWIM_REDIRECT_WAIT;
			}
			swimTimer--;
			thisSlime.xd += swimDirectionX * 0.02;
			thisSlime.zd += swimDirectionZ * 0.02;
		} else {
			swimTimer = 0;
		}
	}

	@Inject(method = "canSpawnHere", at = @At("RETURN"), cancellable = true)
	private void allowSlimeSpawningInRain(CallbackInfoReturnable<Boolean> cir) {
		MobSlime thisSlime = (MobSlime)(Object)this;
		Weather currentWeather = thisSlime.world.getCurrentWeather();
		if (currentWeather != null && currentWeather.isDamp() && thisSlime.world.getDifficulty().canHostileMobsSpawn()) {
			cir.setReturnValue(true);
		}
	}
}
