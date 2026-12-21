package lancelikessause.tougher.extra.mixin.mob_changes;

import net.minecraft.core.entity.player.Player;
import net.minecraft.core.enums.EnumSleepStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerSleepMix {
	@Unique
	private static final int LIGHT_LEVEL_TO_SLEEP = 8;

	@Inject(method = "sleepInBedAt", at = @At("HEAD"), cancellable = true)
	private void requireHostileSpawnDarkness(int x, int y, int z, CallbackInfoReturnable<EnumSleepStatus> cir) {
		Player player = (Player) (Object) this;
		if (!player.world.isClientSide && player.world.skyDarken < LIGHT_LEVEL_TO_SLEEP) {
			player.sendStatusMessageTranslated("messages.bed.noSleep");
			cir.setReturnValue(EnumSleepStatus.NOT_POSSIBLE_NOW);
		}
	}
}
