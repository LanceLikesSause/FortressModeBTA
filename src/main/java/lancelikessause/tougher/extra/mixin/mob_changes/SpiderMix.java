package lancelikessause.tougher.extra.mixin.mob_changes;

import lancelikessause.tougher.core.entity.projectiles.ProjectileSpiderweb;
import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.Mob;
import net.minecraft.core.entity.monster.MobSpider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobSpider.class)
public abstract class SpiderMix {

	@Unique private static final float SPIDER_MOVE_SPEED = 1.4f;
	@Unique private static final float SPIDER_SHOOT_RANGE = 15f;
	@Unique private static final float SPIDER_WEB_SPEED = 1.5f;
	@Unique private static final int SPIDER_SHOOT_RATE = 30;

	/**Finds the Spiders's walking speed variable which is 0.8f and change it to 1.0f**/
	@ModifyConstant(method = "<init>", constant = @Constant(floatValue = 0.8F))
	private float increaseSpiderSpeed(float original) { return SPIDER_MOVE_SPEED; }

	/**Makes spiders find players to attack in all light levels**/
	@ModifyConstant(method = "findPlayerToAttack", constant = @Constant(floatValue = 0.5F))
	private float ignoreLightLevelWhenChoosingTarget(float original) { return Float.MAX_VALUE; }

	/**Changes Spiders to remain hostile will attacking in all light levels**/
	@ModifyConstant(method = "attackEntity", constant = @Constant(floatValue = 0.5F))
	private float ignoreLightLevelWhenKeepingTarget(float original) { return Float.MAX_VALUE; }

	/**Changes Spiders to shoot web at the target**/
	@Inject(method = "attackEntity", at = @At("TAIL"))
	private void shootCobwebs(Entity entity, float distance, CallbackInfo ci) {
		Mob spider = (MobSpider) (Object) this;
		if (distance > 6.0f && distance < SPIDER_SHOOT_RANGE) {
			double d = entity.x - spider.x;
			double d1 = entity.z - spider.z;
			if (spider.attackTime == 0) {
				if (!spider.world.isClientSide) {
					ProjectileSpiderweb web = new ProjectileSpiderweb(spider.world, spider, false);
					double d2 = entity.y + (double) entity.getHeadHeight() - web.y;
					web.setHeading(d, d2, d1, SPIDER_WEB_SPEED, 8f);
					spider.world.entityJoinedWorld(web);
					spider.attackTime = SPIDER_SHOOT_RATE;
				}
			}
		}
	}
}
