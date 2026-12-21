/*
package lancelikessause.tougher.core.entity.unused;

import net.minecraft.core.block.Blocks;
import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.monster.MobMonster;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.Items;
import net.minecraft.core.sound.SoundCategory;
import net.minecraft.core.util.helper.DamageType;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePos;

import static lancelikessause.tougher.TougherMod.MOD_ID;

public class MobWraith extends MobMonster {
	private static final int TORCH_SEARCH_RANGE = 32;
	private static final double BREAK_TORCH_RANGE = 1;
	private static final int TORCH_SEARCH_CHANCE = 15;
	private TilePos torchTarget;
	private int stalking_state = 2;

	public MobWraith(World world) {
		super(world);
		this.setTextureIdentifier(MOD_ID, "wraith");
		this.attackStrength = 2;
		this.fireImmune = true;
	}

	//disable the wraith's stepping sounds
	public void move(double xd, double yd, double zd) {
		this.muteStepSounds = true;
		super.move(xd, yd, zd);
	}

	//make wraith rarely make their living noise
	public int getAmbientSoundInterval() {
		return 1500;
	}

	@Override
	public void updateAI(){
		//random chance to try to find a torch
		if (random.nextInt(TORCH_SEARCH_CHANCE) == 0) {
			pathToTorch();
		}
		//wraith die in full brightness
		if (this.world.getBlockLightValue(new TilePos(this)) == 14) {
			this.hurt(this, 1, DamageType.GENERIC);
		}
		super.updateAI();
	}

	public int getStalking() {
		return stalking_state;
	}

	//the wraith will very rarely be hostile to players
	@Override
	protected Entity findPlayerToAttack() {
		return null;
	}

	private void pathToTorch() {
		TilePos torch = findTorchInRadius();

		if (torch != null) {
			torchTarget = torch;
			this.pathToEntity = this.world.getEntityPathToTilePos(this, torchTarget, 32);
			if (this.pathToEntity == null) {
				torchTarget = null;
			}
			else {
				breakTorchWhenNear();
			}
		}
	}

	private TilePos findTorchInRadius() {
		int minX = (int) Math.floor(this.x) - TORCH_SEARCH_RANGE / 2;
		int minY = (int) Math.floor(this.y) - TORCH_SEARCH_RANGE / 2;
		int minZ = (int) Math.floor(this.z) - TORCH_SEARCH_RANGE / 2;

		for (int x = minX; x < minX + TORCH_SEARCH_RANGE; x++) {
			for (int y = minY; y < minY + TORCH_SEARCH_RANGE; y++) {
				for (int z = minZ; z < minZ + TORCH_SEARCH_RANGE; z++) {
					TilePos pos = new TilePos(x, y, z);
					if (this.world.getBlockType(pos) == Blocks.TORCH_COAL) {
						return pos;
					}
				}
			}
		}
		return null;
	}

	private void breakTorchWhenNear() {
		double dx = this.x - (torchTarget.x + 0.5);
		double dy = this.y - (torchTarget.y + 0.5);
		double dz = this.z - (torchTarget.z + 0.5);
		if (dx * dx + dy * dy + dz * dz <= BREAK_TORCH_RANGE) {
			this.world.setBlockTypeNotify(torchTarget, Blocks.AIR);
			world.dropItem(torchTarget, new ItemStack(Items.STICK, 1));
			world.playSoundEffectAtTile(null, SoundCategory.WORLD_SOUNDS, torchTarget,
				"random.fizz", 1.0F, 1.0F);
			world.spawnParticle("smoke", torchTarget.x, torchTarget.y , torchTarget.z,
				0.0, 0.0, 0.0, 1, true);
		}
	}

	public String getLivingSound() {return "random.breath";}
	protected String getHurtSound() {return "tougher:mob.wraith.hurt";}
	protected String getDeathSound() {return "tougher:mob.wraith.death";}
}
 */
