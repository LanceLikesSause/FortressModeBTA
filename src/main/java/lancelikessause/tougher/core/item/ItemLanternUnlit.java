package lancelikessause.tougher.core.item;

import net.minecraft.core.entity.player.Player;
import net.minecraft.core.item.Item;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.Items;
import net.minecraft.core.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ItemLanternUnlit extends Item {

	public ItemLanternUnlit(String name, String namespaceId, int id) {
		super(name, namespaceId, id);
		this.setMaxStackSize(1);
	}

	public @Nullable ItemStack onUse(@NotNull ItemStack selfStack, @NotNull World world, @NotNull Player player) {
		if (player.inventory.consumeInventoryItem(Items.COAL.id)) {
			world.playSoundAtEntity(player, player, "fire.ignite", 1.0F, 1.9F / (itemRand.nextFloat() * 0.2F + 0.4F));
			return new ItemStack(TougherItems.ITEM_LANTERN_LIT, 1, selfStack.getMetadata(), selfStack.getData());
		}
		if (player.inventory.consumeInventoryItem(Items.STICK.id)) {
			world.playSoundAtEntity(player, player, "fire.ignite", 0.5F, 1.9F / (itemRand.nextFloat() * 0.2F + 0.4F));
			return new ItemStack(TougherItems.ITEM_LANTERN_LIT, 1, selfStack.getMetadata() / 3, selfStack.getData());
		}
		else {
			return selfStack;
		}
	}
}
