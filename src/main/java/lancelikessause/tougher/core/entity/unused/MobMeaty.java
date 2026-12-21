/*
package lancelikessause.tougher.core.entity.unused;

import lancelikessause.tougher.TougherClient;
import lancelikessause.tougher.core.item.TougherItems;
import net.minecraft.core.WeightedRandomLootObject;
import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.monster.MobMonster;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.util.helper.DamageType;
import net.minecraft.core.world.World;
import org.jetbrains.annotations.NotNull;
import org.joml.primitives.AABBd;
import java.util.List;

import static lancelikessause.tougher.TougherMod.MOD_ID;

public class MobMeaty extends MobMonster {

	private static final int HEAL_AMOUNT = 1; //how much HP to restore
	private static final int HEAL_WAIT = 100; //time between restoring HP
	private int healTimer = HEAL_WAIT;
	private static final int DOWNED_HEALTH = 10; //health at which to become downed
	private static float NORMAL_MOVE_SPEED;
	private static double NORMAL_JUMP_HEIGHT;

	public MobMeaty(World world){
		super(world);
		this.setTextureIdentifier(MOD_ID, "meaty");
		NORMAL_MOVE_SPEED = this.moveSpeed;
		NORMAL_JUMP_HEIGHT = this.jumpHeight;
		fireImmune = true;
		this.mobDrops.add(new WeightedRandomLootObject(TougherItems.ITEM_FLESH.getDefaultStack(), 1, 4));
	}

	public int getMaxHealth() {return 20;}

	protected void defineSynchedData() {
		super.defineSynchedData();
		this.entityData.define(8, (byte) 0, Byte.class);
	}

	public boolean isDowned() {
		return this.entityData.getByte(8) != 0;
	}

	public void setDowned(boolean newState) {
		this.entityData.set(8, (byte) (newState ? 1 : 0));
	}

	@Override
	public boolean hurt(Entity attacker, int amount, DamageType damageType) {
		spawnBloodParticles(this,50);
		//if this mob is not downed and has taken enough damage to kill it
		if (!this.isDowned() && amount >= this.getHealth()) {
			//become downed and set HP to one and ignore the normal hurt function
			this.setDowned(true); this.setHealthRaw(1); this.playHurtSound(); spawnBloodParticles(this, 200);
			return false;
		}
		//if this mob is downed do normal damage
		return super.hurt(attacker, amount, damageType);
	}

	@Override
	protected void attackEntity(@NotNull Entity entity, float distance) {
		//this mob is close enough to reach it's target
		if (distance < 2.0F && entity.bb.maxY > this.bb.minY && entity.bb.minY < this.bb.maxY) {
			//is targeting monsters that aren't its own type or itself
			if (entity instanceof MobMonster mobMonster && !(entity instanceof MobMeaty)) {
				if (healTimer == 0) {
					healMonster(mobMonster);
					healTimer = HEAL_WAIT;
				}
			}
			//is targeting the player then attack it
			else if (entity instanceof Player) {
				if (attackTime == 0) {
					entity.hurt(this, this.attackStrength, DamageType.COMBAT);
					attackTime = 30;
				}
			}
		}
	}

	protected void updateAI() {
		super.updateAI();
		//tick down heal timer
		if (this.healTimer > 0) {
			--this.healTimer;
		}
		//chase after nearby monsters to heal
		if (this.random.nextInt(50) == 0 && !this.hasPath()) {
			this.findNearbyMonsters();
		}
		//become downed only if hp is less than 10
		this.setDowned((this.getHealth() < DOWNED_HEALTH));
		//if mob is downed than don't move
		this.moveSpeed = this.isDowned() ? 0.0F : NORMAL_MOVE_SPEED;
		//if mob is downed can't jump
		this.jumpHeight = this.isDowned() ? 0.0F : NORMAL_JUMP_HEIGHT;
		//randomly heal this mob
		if (random.nextInt(20) == 0) { healMyself(); }
	}

	private void healMonster(MobMonster monster) {
		monster.heal(HEAL_AMOUNT);
		this.world.playSoundAtEntity((Entity)null, this, "tougher:mob/meaty/hurt", 1.0F, 1.0F);
		spawnBloodParticles(monster,10);
	}

	private void healMyself() {
		if (getHealth() + 1 == 10) {
			spawnBloodParticles(this,100);
		}
		this.heal(1);
	}

	private void findNearbyMonsters() {
		AABBd searchArea = new AABBd(this.x, this.y, this.z, this.x + 16, this.y + 16, this.z + 16);
		List<MobMonster> nearbyMonsters = this.world.getEntitiesWithinAABB(MobMonster.class, searchArea);
		MobMonster selectedMob = nearbyMonsters.get(this.random.nextInt(nearbyMonsters.size()));
		if (!(selectedMob instanceof MobMeaty)) {this.setTarget(selectedMob);}
	}

	private void spawnBloodParticles(MobMonster monster, int amount) {
		for (int i = 0; i < amount; i++) {
			double spawnX = monster.x + (this.random.nextDouble() - 0.5) * this.bbWidth;
			double spawnY = monster.y + this.random.nextDouble() * this.bbHeight;
			double spawnZ = monster.z + (this.random.nextDouble() - 0.5) * this.bbWidth;
			this.world.spawnParticle(TougherClient.BLOOD_PARTICLE_ID,
				spawnX, spawnY, spawnZ,
				(this.random.nextDouble() - 0.5) * 0.4, this.random.nextDouble() * 0.3,
				(this.random.nextDouble() - 0.5) * 0.4, 0, true);
		}
	}

	public String getLivingSound() { return "tougher:mob.meaty.moan"; }
	protected String getHurtSound() { return "tougher:mob.meaty.hurt"; }
	protected String getDeathSound() {return "tougher:mob.meaty.death";}
}

 */
