package lancelikessause.tougher.extra.mixin.mob_changes;

import net.minecraft.core.entity.animal.MobWolf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobWolf.class)
public abstract class WolfMix {

	@Unique private static final int WOLF_ANGRY_CHANCE = 50;


	/**Makes spiders find players to attack in all light levels**/
	@ModifyConstant(method = "getMaxHealth", constant = @Constant(intValue = 8))
	private int increaseWildHealth(int original) { return 20; }


	/**Makes wolves hostile sometimes if it isn't tamed**/
	@Inject(method = "tick", at = @At("TAIL"))
	private void makeSomeWolvesHostile(CallbackInfo ci) {
		MobWolf wolf = (MobWolf) (Object) this;
		if (!wolf.world.isClientSide) {
			if (wolf.world.rand.nextInt(WOLF_ANGRY_CHANCE) == 0) {
				if (!wolf.isWolfTamed()) {
					if (wolf.world.getClosestPlayerToEntity(wolf, 16) != null) {
						wolf.setWolfAngry(true);
					}
				}
			}
		}
	}
}
