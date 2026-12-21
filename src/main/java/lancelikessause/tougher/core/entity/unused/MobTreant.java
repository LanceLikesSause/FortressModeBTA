/*package lancelikessause.tougher.core.entity.unused;

import net.minecraft.core.WeightedRandomLootObject;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.monster.MobMonster;
import net.minecraft.core.world.World;
import org.joml.primitives.AABBd;
import java.util.List;

public class MobTreant extends MobMonster {

	public MobTreant(World world) {
		super(world);
		this.setTextureIdentifier("tougher", "treant");
		this.mobDrops.add(new WeightedRandomLootObject(Blocks.SAPLING_OAK.getDefaultStack(), 1, 4));
	}

	protected void updateAI() {
		super.updateAI();
		//chase after nearby monsters to attack
		if (this.random.nextInt(2) == 0 && !this.hasPath()) {
			this.findNearbyMonsters();
		}
	}

	private void findNearbyMonsters() {
		AABBd searchArea = new AABBd(this.x, this.y, this.z, this.x + 16, this.y + 16, this.z + 16);
		List<MobMonster> nearbyMonsters = this.world.getEntitiesWithinAABB(MobMonster.class, searchArea);
		MobMonster selectedMob = nearbyMonsters.get(this.random.nextInt(nearbyMonsters.size()));
		if (!(selectedMob instanceof MobTreant)) {this.setTarget(selectedMob);}
	}

	@Override
	protected Entity findPlayerToAttack() { return null; }

}
 */
