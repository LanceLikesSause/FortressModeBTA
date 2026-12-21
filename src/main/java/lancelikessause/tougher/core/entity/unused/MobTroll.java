/*package lancelikessause.tougher.core.entity.unused;

import net.minecraft.core.block.Block;
import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.monster.MobMonster;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePos;
import org.jetbrains.annotations.NotNull;

import static lancelikessause.tougher.TougherMod.MOD_ID;

public class MobTroll extends MobMonster {
	private static final float EXPLODE_POWER = 0.7f;
	private static final int ARM_SWING_LENGTH = 12;
	private int armSwingTimer;
	private TilePos nearestBedPos;

	public MobTroll(World world) {
		super(world);
		this.jumpHeight *= 1.5f;
		this.setTextureIdentifier(MOD_ID, "troll");
		this.setSize(1f,2.5f);
		this.setBounds();
		this.attackStrength = 8;
		this.moveSpeed = 0.7f;
	}

	public int getMaxHealth() {return 50;}

	public float getSwing(float partialTick) {
		if (armSwingTimer == 0) {
			return 0.0F;
		}
		return Math.min(1.0F, (ARM_SWING_LENGTH - armSwingTimer + partialTick) / ARM_SWING_LENGTH);
	}


	//instead of randomly roaming the troll makes its way towards the player's bed/spawn
	@Override
	protected void roamRandomPath() {
		this.nearestBedPos = getNearestBed();
		if (nearestBedPos != null && this.target == null) {
			this.pathToEntity = this.world.getEntityPathToTilePos(this, nearestBedPos, 70f);
		}
		else {
			super.roamRandomPath();
		}
	}

	@Override
	public void updateAI(){
		super.updateAI();
		if (armSwingTimer > 0) { armSwingTimer--; }

		//this mob is wandering towards the bed/player spawn point
		if (this.nearestBedPos != null && this.target == null) {
			if (Math.floor(this.y) == nearestBedPos.y) {
				lookAtTilePos(nearestBedPos);
				this.moveForward = this.moveSpeed;
				if (isPathBlocked(nearestBedPos)) {
					swingExplosion();
				}
			}
		}
		//this mob is chasing the player or target
		else if (this.target != null) {
			TilePos targetPos = new TilePos(target);
			if (Math.floor(this.y) == target.y && isPathBlocked(targetPos) && distanceTo(this.target) < 8) {
				swingExplosion();
			}
		}
	}

	private TilePos getNearestBed() {
		Player player = this.world.getClosestPlayerToEntity(this, 200f);
		return player == null ? null : player.getPlayerSpawnPoint();
	}

	private boolean isPathBlocked(TilePos target) {
		double dx = target.x + 0.5 - this.x;
		double dz = target.z + 0.5 - this.z;
		int xDirection = Integer.compare((int) Math.signum(dx), 0);
		int zDirection = Integer.compare((int) Math.signum(dz), 0);
		int x = (int) Math.floor(this.x);
		int y = (int) Math.floor(this.y);
		int z = (int) Math.floor(this.z);

		if (Math.abs(dx) >= Math.abs(dz)) {
			zDirection = 0;
		} else {
			xDirection = 0;
		}

		return isBlockSoild(x + xDirection, y, z + zDirection)
			|| isBlockSoild(x + xDirection, y + 1, z + zDirection)
			|| isBlockSoild(x + xDirection, y + 2, z + zDirection);
	}

	private boolean isBlockSoild(int x, int y, int z) {
		Block<?> block = world.getBlockType(new TilePos(x,y,z));
		return block.getLogic().getCollisionAABB(world, new TilePos(x,y, z)) != null;
	}

	private void swingExplosion() {
		double yawRadians = Math.toRadians(this.yRot);
		double forwardOffset = this.bbWidth / 2.0 + 0.5;
		double explosionX = this.x - Math.sin(yawRadians) * forwardOffset;
		double explosionZ = this.z + Math.cos(yawRadians) * forwardOffset;
		this.world.createExplosion(this, explosionX, this.y + (this.bbHeight / 1.4F), explosionZ,
			EXPLODE_POWER + this.random.nextFloat(0.8f));
		armSwingTimer = ARM_SWING_LENGTH;
	}

	@Override
	protected void attackEntity(@NotNull Entity entity, float distance) {
		int previousAttackTime = this.attackTime;
		super.attackEntity(entity, distance);
		if (previousAttackTime == 0 && this.attackTime > 0) {
			armSwingTimer = ARM_SWING_LENGTH;
		}
	}

	public String getLivingSound() {return "tougher:mob.troll.moan";}
	protected String getHurtSound() {return "tougher:mob.troll.hurt";}
	protected String getDeathSound() {return "tougher.mob.troll.death";}

	private void lookAtTilePos(TilePos pos) {
		double dx = pos.x + 0.5D - this.x;
		double dz = pos.z + 0.5D - this.z;
		float targetYaw = (float) (Math.atan2(dz, dx) * 180.0D / Math.PI) - 90.0F;
		this.yRot = this.rotationLerp(this.yRot, targetYaw, 30.0F);
	}
}
 */
