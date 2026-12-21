package lancelikessause.tougher.core.item;

import net.minecraft.core.entity.Entity;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.item.Item;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.world.World;
import org.jetbrains.annotations.NotNull;

public class ItemLanternLit extends Item {
	public int tickDamageChance;

	public ItemLanternLit(String name, String namespaceId, int id, int tickDamageChance) {
		super(name, namespaceId, id);
		this.setMaxDamage(100);
		this.setMaxStackSize(1);
		this.tickDamageChance = tickDamageChance;
	}

	public void inventoryTick(@NotNull ItemStack selfStack, @NotNull World world, @NotNull Entity entity, int slotId, boolean isHeld) {
		if (!world.isClientSide && entity instanceof Player player && isHeld) {
			if (itemRand.nextInt(tickDamageChance) == 0) {
				selfStack.damageItem(1, entity);
				if (selfStack.stackSize == 0) {
					player.inventory.mainInventory[slotId] = new ItemStack(TougherItems.ITEM_LANTERN_UNLIT);
				}
			}
		}
	}
}
