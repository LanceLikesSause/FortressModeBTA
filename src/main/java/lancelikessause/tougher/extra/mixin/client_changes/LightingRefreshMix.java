package lancelikessause.tougher.extra.mixin.client_changes;

import lancelikessause.tougher.core.item.TougherItems;
import lancelikessause.tougher.extra.utils.DynamicLighting;
import net.minecraft.client.render.RenderGlobal;
import net.minecraft.client.world.WorldClient;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.world.pos.TilePos;
import net.minecraft.core.world.pos.TilePosc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Mixin(RenderGlobal.class)
public abstract class LightingRefreshMix {

	@Shadow
	private WorldClient world;

	@Shadow
	public abstract void setDirty(int minX, int minY, int minZ, int maxX, int maxY, int maxZ);

	@Unique
	private final Map<Player, TilePos> coalLantern$trackedSources = new IdentityHashMap<>();

	@Unique
	private WorldClient coalLantern$trackedWorld;

	@Unique
	private final ArrayDeque<TilePos> coalLantern$dirtyChunkQueue = new ArrayDeque<>();

	@Unique
	private final Set<TilePos> coalLantern$queuedDirtyChunks = new HashSet<>();

	@Inject(method = "tick", at = @At("TAIL"))
	private void updateCoalLanternSources(CallbackInfo ci) {
		boolean sourcesChanged = false;
		if (world != coalLantern$trackedWorld) {
			coalLantern$trackedSources.clear();
			coalLantern$dirtyChunkQueue.clear();
			coalLantern$queuedDirtyChunks.clear();
			coalLantern$trackedWorld = world;
			sourcesChanged = true;
		}
		if (world == null) {
			DynamicLighting.setLightSources(List.of());
			return;
		}

		List<TilePosc> lightSources = new ArrayList<>();
		Map<Player, TilePos> currentSources = new IdentityHashMap<>();
		for (Player player : world.players) {
			ItemStack heldItem = player.getHeldItem();
			if (heldItem == null || !heldItem.getItem().equals(TougherItems.ITEM_LANTERN_LIT)) continue;
			TilePos source = new TilePos(
				(int) Math.floor(player.x),
				(int) Math.floor(player.y + 1.0),
				(int) Math.floor(player.z)
			);
			lightSources.add(source);
			currentSources.put(player, source);
			TilePos previous = coalLantern$trackedSources.get(player);
			if (previous == null || !previous.equals(source)) {
				sourcesChanged = true;
				if (previous != null) {
					markLightAreaDirty(previous);
				}
				markLightAreaDirty(source);
			}
		}

		for (Map.Entry<Player, TilePos> entry : coalLantern$trackedSources.entrySet()) {
			if (!currentSources.containsKey(entry.getKey())) {
				sourcesChanged = true;
				markLightAreaDirty(entry.getValue());
			}
		}
		coalLantern$trackedSources.clear();
		coalLantern$trackedSources.putAll(currentSources);
		if (sourcesChanged) {
			DynamicLighting.setLightSources(lightSources);
		}
		refreshQueuedChunks();
	}

	@Unique
	private void markLightAreaDirty(TilePosc source) {
		int radius = DynamicLighting.LIGHT_RADIUS;
		int minChunkX = Math.floorDiv(source.x() - radius, 16);
		int maxChunkX = Math.floorDiv(source.x() + radius, 16);
		int minChunkY = Math.floorDiv(source.y() - radius, 16);
		int maxChunkY = Math.floorDiv(source.y() + radius, 16);
		int minChunkZ = Math.floorDiv(source.z() - radius, 16);
		int maxChunkZ = Math.floorDiv(source.z() + radius, 16);

		for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
			for (int chunkY = minChunkY; chunkY <= maxChunkY; chunkY++) {
				for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
					TilePos chunk = new TilePos(chunkX, chunkY, chunkZ);
					if (coalLantern$queuedDirtyChunks.add(chunk)) {
						coalLantern$dirtyChunkQueue.addLast(chunk);
					}
				}
			}
		}
	}

	@Unique
	private void refreshQueuedChunks() {
		for (int i = 0; i < 2 && !coalLantern$dirtyChunkQueue.isEmpty(); i++) {
			TilePos chunk = coalLantern$dirtyChunkQueue.removeFirst();
			coalLantern$queuedDirtyChunks.remove(chunk);
			setDirty(
				chunk.x * 16,
				chunk.y * 16,
				chunk.z * 16,
				chunk.x * 16 + 15,
				chunk.y * 16 + 15,
				chunk.z * 16 + 15
			);
		}
	}
}
