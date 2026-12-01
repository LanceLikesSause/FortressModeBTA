package lancelikessause.fortressmode.mixin;

import net.minecraft.core.entity.player.Player;
import net.minecraft.core.enums.EnumSleepStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerMixin {
	@Unique
	private static final int MIN_SKY_DARKEN_FOR_HOSTILE_SPAWNS = 11;

	@Inject(method = "sleepInBedAt", at = @At("HEAD"), cancellable = true)
	private void requireHostileSpawnDarkness(int x, int y, int z, CallbackInfoReturnable<EnumSleepStatus> cir) {
		Player player = (Player) (Object) this;
		if (!player.world.isClientSide && player.world.skyDarken < MIN_SKY_DARKEN_FOR_HOSTILE_SPAWNS) {
			player.sendStatusMessageTranslated("messages.bed.noSleep");
			cir.setReturnValue(EnumSleepStatus.NOT_POSSIBLE_NOW);
		}
	}
}
