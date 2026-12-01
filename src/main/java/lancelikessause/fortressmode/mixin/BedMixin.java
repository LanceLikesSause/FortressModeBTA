package lancelikessause.fortressmode.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import lancelikessause.fortressmode.ModConfig;
import net.minecraft.core.block.BlockLogicBed;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.sound.SoundCategory;
import net.minecraft.core.util.helper.Side;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePosc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockLogicBed.class)
public abstract class BedMixin {

	@Inject(method = "onInteracted", at = @At("TAIL"))
	private void breakBedSometimes(World world, TilePosc pos, Player player, Side side, double xHit, double yHit, CallbackInfoReturnable<Boolean> cir) {
		if (!world.isClientSide
			&& cir.getReturnValue()
			&& player.isPlayerSleeping()
			&& ModConfig.bedBreakChance > 0
			&& world.rand.nextInt(ModConfig.bedBreakChance) == 0)
		{
			world.dropItem(pos, new ItemStack(Blocks.PLANKS_OAK, 3));
			world.playSoundEffectAtTile(null,
				SoundCategory.WORLD_SOUNDS, pos, Blocks.BED.getSound().getBreakSoundName(), Blocks.BED.getSound().getVolume(), Blocks.BED.getSound().getPitch());
			world.setBlockTypeNotify(pos, Blocks.AIR);
		}
	}

	@ModifyReturnValue(method = "getBreakResult", at = @At(value = "RETURN"))
	public ItemStack[] dropPlanks(ItemStack[] original) {
		return new ItemStack[]{new ItemStack(Blocks.PLANKS_OAK, 3)};
	}
}
