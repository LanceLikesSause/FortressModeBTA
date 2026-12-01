/*
package lancelikessause.fortressmode.entity;

import net.minecraft.client.render.particle.ParticleDispatcher;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.entity.monster.MobMonster;
import net.minecraft.core.item.Items;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePos;
import org.spongepowered.asm.mixin.injection.Inject;

public class MobGhost extends MobMonster {
	private static final int torchSearchDistance = 16;
	private static final int torchSearchWait = 20;
	private static final double distanceToBreakTorch = 2.25;

	private TilePos torchTarget;
	private int torchSearchTimer;

	public MobGhost(World world) {
		super(world);
		this.setTextureIdentifier("fortressmode", "ghost");
		this.attackStrength = 4;
	}

	*/
/**disable the ghosts stepping sounds**//*

	public void move(double xd, double yd, double zd) {
		this.muteStepSounds = true;
		super.move(xd, yd, zd);
	}

	@Override
	public void updateAI(){
		super.updateAI();
		if (!this.world.isClientSide) {
			findAndBreakTorches();
		}
	}

	private void findAndBreakTorches() {
		if (torchTarget != null) {
			if (!(this.world.getBlockType(torchTarget) == Blocks.TORCH_COAL)) {
				torchTarget = null;
				this.pathToEntity = null;
			} else {
				double dx = this.x - (torchTarget.x + 0.5);
				double dy = this.y - (torchTarget.y + 0.5);
				double dz = this.z - (torchTarget.z + 0.5);
				if (dx * dx + dy * dy + dz * dz <= distanceToBreakTorch) {
					this.world.setBlockTypeNotify(torchTarget, Blocks.AIR);
					torchTarget = null;
					this.pathToEntity = null;
					torchSearchTimer = torchSearchWait;
					return;
				}
				if (!this.hasPath()) {
					this.pathToEntity = this.world.getEntityPathToTilePos(this, torchTarget, 16.0F);
					if (this.pathToEntity == null) {
						torchTarget = null;
						torchSearchTimer = torchSearchWait;
					}
				}
				return;
			}
		}

		if (this.hasPath()) {
			return;
		}
		if (torchSearchTimer > 0) {
			torchSearchTimer--;
			return;
		}

		TilePos torch = findTorch();
		torchSearchTimer = torchSearchWait;
		if (torch != null) {
			torchTarget = torch;
			this.pathToEntity = this.world.getEntityPathToTilePos(this, torchTarget, 16.0F);
			if (this.pathToEntity == null) {
				torchTarget = null;
			}
		}
	}

	private TilePos findTorch() {
		int minX = (int) Math.floor(this.x) - torchSearchDistance / 2;
		int minY = (int) Math.floor(this.y) - torchSearchDistance / 2;
		int minZ = (int) Math.floor(this.z) - torchSearchDistance / 2;

		for (int x = minX; x < minX + torchSearchDistance; x++) {
			for (int y = minY; y < minY + torchSearchDistance; y++) {
				for (int z = minZ; z < minZ + torchSearchDistance; z++) {
					TilePos pos = new TilePos(x, y, z);
					if (this.world.getBlockType(pos) == Blocks.TORCH_COAL) {
						return pos;
					}
				}
			}
		}
		return null;
	}

	public int getAmbientSoundInterval() {
		return 1000;
	}

	public String getLivingSound() {return "random.breath";}
	protected String getHurtSound() {return "random.fizz";}
	protected String getDeathSound() {return "random.fizz";}


}
*/
