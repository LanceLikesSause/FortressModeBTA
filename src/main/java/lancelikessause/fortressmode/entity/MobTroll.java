/**instead of randomly roaming, walk to the spawn point (where the player's base likely is)*//*

	@Override
	protected void roamRandomPath() {
		Player player = this.world.getClosestPlayerToEntity(this, 200f);
		if (player == null) return;

		spawnPoint = player.getPlayerSpawnPoint();

		if (spawnPoint != null) {
			this.pathToEntity = this.world.getEntityPathToTilePos(this, spawnPoint, 70f);
		}
	}

	@Override
	public void updateAI(){
		super.updateAI();
		if (armSwingTimer > 0) { armSwingTimer--; }
		breakWalls();
	}

	@Override
	protected void attackEntity(@NotNull Entity entity, float distance) {
		int previousAttackTime = this.attackTime;
		super.attackEntity(entity, distance);
		if (previousAttackTime == 0 && this.attackTime > 0) {
			armSwingTimer = armSwingLength;
		}
	}

	*/
/**If a wall is beside the troll, break it by creating an explosion.*//*

	public void breakWalls() {
		int trollX = (int) Math.floor(this.x);
		int trollZ = (int) Math.floor(this.z);
		int wallY = (int) Math.floor(this.y);
		int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

		int wallX = 0;
		int wallZ = 0;
		boolean wallFound = false;
		for (int[] direction : directions) {
			int blockX = trollX + direction[0];
			int blockZ = trollZ + direction[1];
			for (int height = 0; height < 3; height++) {
				if (!this.world.isAirBlock(blockX, wallY + height, blockZ)) {
					wallX = blockX;
					wallZ = blockZ;
					wallFound = true;
					break;
				}
			}
			if (wallFound) {
				break;
			}
		}
		if (!wallFound || spawnPoint == null || target != null) {
			return;
		}

		if (smashTimer <= 0) {
			armSwingTimer = armSwingLength;
			smashTimer = smashWait;
			this.world.createExplosion(
				this,
				wallX + 0.5D,
				this.y + (this.bbHeight / 2.0F),
				wallZ + 0.5D,
				smashPower
			);
		} else {
			smashTimer--;
		}
	}

	@Override
	public ItemStack getHeldItem() {return heldItem;}

	@Override
	public void setHeldItem(ItemStack heldItem) {this.heldItem = heldItem;}

	@Override
	public boolean isLeftHanded() {return false;}

	public String getLivingSound() {
		return "fortressmode:mob.troll.moan";
	}
	protected String getHurtSound() {return "fortressmode:mob.troll.hurt";}
	protected String getDeathSound() {return "fortressmode.mob.troll.death";}
}
*/
