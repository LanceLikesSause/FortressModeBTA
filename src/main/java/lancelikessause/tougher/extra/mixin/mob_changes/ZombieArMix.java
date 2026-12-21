package lancelikessause.tougher.extra.mixin.mob_changes;

import net.minecraft.core.entity.monster.MobZombieArmored;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(MobZombieArmored.class)
public abstract class ZombieArMix {

	@Unique private static final int ARMORED_ZOMBIE_MAX_HEALTH = 80;

	@ModifyConstant(method = "getMaxHealth", constant = @Constant(intValue = 40))
	private int setNewMaxHealth(int original) {return ARMORED_ZOMBIE_MAX_HEALTH;}
}
