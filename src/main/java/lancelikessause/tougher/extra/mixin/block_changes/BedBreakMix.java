package lancelikessause.tougher.extra.mixin.block_changes;

import lancelikessause.tougher.TougherConfig;
import lancelikessause.tougher.extra.utils.BedHealthData;
import net.minecraft.core.block.BlockLogicBed;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.sound.SoundCategory;
import net.minecraft.core.util.helper.Side;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePos;
import net.minecraft.core.world.pos.TilePosc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockLogicBed.class)
public abstract class BedBreakMix {

	private static final int BED_USES_BEFORE_BREAK = 3;

	@Inject(method = "onInteracted", at = @At("TAIL"))
	private void breakBedAfterUse(World world, TilePosc pos, Player player, Side side, double xHit, double yHit, CallbackInfoReturnable<Boolean> cir) {
		if (!TougherConfig.bedChanges || world.isClientSide || !cir.getReturnValue() || !player.isPlayerSleeping() || player.bedTilePos == null) {
			return;
		}

		BedHealthData uses = BedHealthData.get(world);
		if (uses.recordUse(world.dimension.id, player.bedTilePos) < BED_USES_BEFORE_BREAK) {
			return;
		}

		world.dropItem(pos, new ItemStack(Blocks.PLANKS_OAK, 3));
		world.playSoundEffectAtTile(null,
			SoundCategory.WORLD_SOUNDS, pos, Blocks.BED.getSound().getBreakSoundName(), Blocks.BED.getSound().getVolume(), Blocks.BED.getSound().getPitch());
		world.setBlockTypeNotify(pos, Blocks.AIR);
	}

	@Inject(method = "onRemoved", at = @At("HEAD"))
	private void forgetBedUses(World world, TilePosc pos, int data, CallbackInfo ci) {
		if (world.isClientSide) {
			return;
		}

		TilePos headPos = BlockLogicBed.IS_HEAD.bool(data)
			? new TilePos(pos)
			: pos.add(BlockLogicBed.footToHeadMap[BlockLogicBed.DIRECTION.get(data)].direction(), new TilePos());
		BedHealthData.get(world).forget(world.dimension.id, headPos);
	}
}
