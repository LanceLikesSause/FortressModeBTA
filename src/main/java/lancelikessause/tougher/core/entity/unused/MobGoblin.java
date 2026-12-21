/*
package lancelikessause.tougher.core.entity.unused;

import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.EntityItem;
import net.minecraft.core.entity.IItemHolding;
import net.minecraft.core.block.entity.TileEntityChest;
import net.minecraft.core.entity.monster.MobMonster;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.player.inventory.container.ContainerInventory;
import net.minecraft.core.util.helper.DamageType;
import net.minecraft.core.util.helper.MathHelper;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.primitives.AABBd;
import org.joml.Vector3d;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static lancelikessause.tougher.TougherMod.MOD_ID;

public class MobGoblin extends MobMonster implements IItemHolding {
	private static final int HELD_ITEM_DATA_ID = 15;
	private static boolean isFleeing = false;
	private final Set<TilePos> checkedChests = new HashSet<>();

	public MobGoblin(World world) {
		super(world);
		this.setTextureIdentifier(MOD_ID, "goblin");
		this.moveSpeed = 3;
	}

	@Override
	protected void defineSynchedData() {
		super.defineSynchedData();
		this.entityData.define(HELD_ITEM_DATA_ID, null, ItemStack.class);
	}

	//main goblin loop
	@Override
	protected void updateAI() {
		if (this.world.rand.nextInt(1000) == 0) {
			isFleeing = false;
		}
		if (this.getHeldItem() == null) {
			if (!findChestToLoot()) {
				stealItemsFromGround();
			}
		}
		super.updateAI();
	}

	@Override
	protected Entity findPlayerToAttack() {
		return isFleeing ? null : super.findPlayerToAttack();
	}

	@Override
	protected void attackEntity(@NotNull Entity entity, float distance) {
		if (this.attackTime <= 0 && distance < 2.0F && entity.bb.maxY > this.bb.minY && entity.bb.minY < this.bb.maxY) {
			this.attackTime = 20;

			ItemStack weapon = this.getHeldItem();
			int damage = this.attackStrength;
			if (weapon != null) {
				damage += weapon.getDamageVsEntity(entity);
			}
			entity.hurt(this, damage, DamageType.COMBAT);
			if (entity instanceof Player && this.getHeldItem() == null) {
				if (stealHotbarItems((Player) entity)) {
					fleeFromPlayer();
				}
			}
		}
	}

	private void fleeFromPlayer() {
		setTarget(null);
		isFleeing = true;
		Entity targetPlayer = this.world.getClosestPlayerToEntity(this, 16.0F);
		if (targetPlayer == null) {return;}
		Vector3d awayFromPlayer = new Vector3d(
			this.x - targetPlayer.x,
			0.0,
			this.z - targetPlayer.z
		).normalize().mul(10.0).add(this.x, this.y, this.z);
		this.pathToEntity = this.world.getEntityPathToTilePos(this, new TilePos(awayFromPlayer), 32);
	}

	//goblin removes an item from the player's hotbar and adds that item to it's hand
	private boolean stealHotbarItems(Player player) {
		int hotbarOffset = player.inventory.getHotbarOffset();
		int firstSlot = this.random.nextInt(ContainerInventory.HOTBAR_SIZE);
		for (int i = 0; i < ContainerInventory.HOTBAR_SIZE; i++) {
			int slot = hotbarOffset + (firstSlot + i) % ContainerInventory.HOTBAR_SIZE;
			if (player.inventory.getItem(slot) == null) {
				continue;
			}
			ItemStack stolenItem = player.inventory.removeItem(slot, 1);
			player.inventory.setChanged();
			this.setHeldItem(stolenItem);
			return true;
		}
		return false;
	}

	private boolean findChestToLoot() {
		//create a bounding box around the goblin to search for nearby chests
		AABBd searchBounds = new AABBd(this.x-16, this.y-4, this.z-16, this.x+16, this.y+4, this.z+16);
		//search all loaded tile entities
		for (Object tileEntity : this.world.tileEntityList) {
			//only look for chest tile entities
			if (!(tileEntity instanceof TileEntityChest chest) || chest.isInvalid()) {
				continue;
			}
			//only look for chest that intersect within the goblin's searchBounds
			TilePos pos = new TilePos(chest.tilePos);
			AABBd chestBounds = new AABBd(pos.x, pos.y, pos.z, pos.x + 1.0, pos.y + 1.0, pos.z + 1.0);
			if (!searchBounds.intersectsAABB(chestBounds)) {
				continue;
			}
			//only look for chest that haven't been opened yet
			if (checkedChests.contains(pos)) {
				continue;
			}
			//set goblin's path to a chest that intersects with goblin's searchBounds and hasn't already been opened
			this.pathToEntity = this.world.getEntityPathToTilePos(this, pos, 16);
			//if the chest is close enough to touch then start taking from it
			if (pos.distance(this) < 2.0) {
				lootFromFoundChest(chest);
				checkedChests.add(pos);
				return true;
			}
		}
		return false;
	}

	private void lootFromFoundChest(TileEntityChest chest) {
		int chestSize = chest.getContainerSize();
		if (chestSize <= 0) {
			return;
		}

		int firstSlot = this.random.nextInt(chestSize);
		ItemStack stolenItem = null;
		for (int i = 0; i < chestSize; i++) {
			int slot = (firstSlot + i) % chestSize;
			ItemStack stack = chest.getItem(slot);
			if (stack == null || (stolenItem != null && !stack.canStackWith(stolenItem))) {
				continue;
			}

			int amount = stolenItem == null ? Math.min(256, stack.stackSize) : Math.min(256 - stolenItem.stackSize, stack.stackSize);
			ItemStack removed = chest.removeItem(slot, amount);
			if (removed == null) {
				continue;
			}
			if (stolenItem == null) {
				stolenItem = removed;
			} else {
				stolenItem.stackSize += removed.stackSize;
			}
			if (stolenItem.stackSize >= 256) {
				break;
			}
		}

		if (stolenItem != null) {
			this.setHeldItem(stolenItem);
		}
	}

	private void stealItemsFromGround() {
		AABBd checkBB = new AABBd(this.x, this.y, this.z, this.x + 1.0, this.y + 1.0, this.z + 1.0);
		MathHelper.aabbGrow(checkBB, 16.0, 4.0, 16.0, checkBB);
		List<EntityItem> nearbyItems = this.world.getEntitiesWithinAABB(EntityItem.class, checkBB);
		if (nearbyItems.isEmpty()) {
			return;
		}

		int firstItem = this.random.nextInt(nearbyItems.size());
		for (int i = 0; i < nearbyItems.size(); i++) {
			EntityItem item = nearbyItems.get((firstItem + i) % nearbyItems.size());
			if (!item.isInWater() && !item.isInLava() && !item.isInWall() && item.onGround
				&& !item.isRemoved() && item.item != null && item.item.stackSize > 0) {
				this.setTarget(item);
				return;
			}
		}
	}

	@Override
	public void tick() {
		super.tick();
		pickUpItem();
	}

	//Goblin pick up item off the floor
	private void pickUpItem(){
		List<Entity> entitiesNearGoblin = this.world.getEntitiesWithinAABBExcludingEntity(this, this.bb);
		if (!entitiesNearGoblin.isEmpty() && this.isAlive()) {
			for(Entity entity : entitiesNearGoblin) {
				if (entity instanceof EntityItem) {
					EntityItem entityItem = (EntityItem)entity;
					if (this.getHeldItem() == null && entityItem.item != null && entityItem.item.stackSize > 0 && entityItem.pickupDelay == 0) {
						this.setHeldItem(entityItem.item.copy());
						entityItem.item.stackSize = 0;
						entity.outOfWorld();
						return;
					}
				}
			}
		}
	}

	@Override
	protected void dropDeathItems() {
		super.dropDeathItems();
		ItemStack item = this.getHeldItem();
		if (item != null) {
			this.dropItem(item, 0.3F);
			this.setHeldItem(null);
		}
	}

	@Override
	public @Nullable ItemStack getHeldItem() {
		return this.entityData.getItemStack(HELD_ITEM_DATA_ID);
	}

	@Override
	public void setHeldItem(@Nullable ItemStack itemStack) {
		this.entityData.set(HELD_ITEM_DATA_ID, itemStack);
	}

	@Override
	public boolean isLeftHanded() {
		return false;
	}

	public String getLivingSound() {return "tougher:mob.goblin.moan";}
	protected String getHurtSound() {return "tougher:mob.goblin.hurt";}
	protected String getDeathSound() {return "tougher:mob.goblin.death";}
}

 */
