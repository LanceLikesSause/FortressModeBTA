package lancelikessause.tougher.extra.mixin.item_changes;

import lancelikessause.tougher.TougherConfig;
import net.minecraft.core.item.Item;
import net.minecraft.core.item.ItemFood;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.Items;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.util.helper.DamageType;
import net.minecraft.core.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemFood.class)
public abstract class RawMeatMix {

	@Unique
	private static final int RAW_MEAT_POSION_CHANCE = 3;

	/**Makes raw meat items hurt the player sometimes**/
	@Inject(
		method = "onUse",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/entity/player/Player;eatFood(Lnet/minecraft/core/item/ItemStack;)V",
			shift = At.Shift.AFTER
		)
	)
	private void damagePlayerFromRawPorkchop(ItemStack selfStack, World world, Player player, CallbackInfoReturnable<ItemStack> cir) {
		if (TougherConfig.foodChanges) {
			if (world.rand.nextInt(RAW_MEAT_POSION_CHANCE) == 0) {
				if (!world.isClientSide && (Item) (Object) this == Items.FOOD_VENISON_RAW) {
					player.hurt(null, 7, DamageType.GENERIC);
				} else if (!world.isClientSide && (Item) (Object) this == Items.FOOD_PORKCHOP_RAW) {
					player.hurt(null, 4, DamageType.GENERIC);
				} else if (!world.isClientSide && (Item) (Object) this == Items.FOOD_FISH_RAW) {
					player.hurt(null, 1, DamageType.GENERIC);
				}
			}
		}
	}
}
