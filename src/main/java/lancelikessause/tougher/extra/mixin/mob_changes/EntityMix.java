package lancelikessause.tougher.extra.mixin.mob_changes;

import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.Mob;
import net.minecraft.core.entity.monster.MobSlime;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMix {

	@Inject(method = "positionRider", at = @At("TAIL"), cancellable = true)
	private void centerSlimesPassengers(CallbackInfo ci) {
		Mob mob = (Mob) (Object) this;
		if (mob instanceof MobSlime thisSlime) {
			Entity passenger = thisSlime.passenger;
			if (passenger == null) return;

			double centerY = (thisSlime.bb.minY + thisSlime.bb.maxY) / 2.0;
			double passengerY = centerY - passenger.bbHeight / 2.0
				+ passenger.heightOffset - passenger.ySlideOffset;

			passenger.setPos(thisSlime.x, passengerY, thisSlime.z);
			ci.cancel();
		}
	}

}
