package lancelikessause.tougher.extra.utils;

import net.minecraft.core.util.helper.LightIndexHelper;
import net.minecraft.core.util.helper.MathHelper;
import net.minecraft.core.world.pos.TilePosc;

import java.util.List;

public final class DynamicLighting {
	public static final int LIGHT_LEVEL = 12;
	public static final int LIGHT_RADIUS = LIGHT_LEVEL;

	private static volatile List<TilePosc> lightSources = List.of();

	private DynamicLighting() {
	}

	public static void setLightSources(List<TilePosc> sources) {
		lightSources = List.copyOf(sources);
	}

	public static byte addLight(byte lightIndex, TilePosc position) {
		return addLight(lightIndex, position.x(), position.y(), position.z());
	}

	public static byte addLight(byte lightIndex, double x, double y, double z) {
		return addLight(lightIndex, MathHelper.floor(x), MathHelper.floor(y), MathHelper.floor(z));
	}

	private static byte addLight(byte lightIndex, int x, int y, int z) {
		int blockLight = LightIndexHelper.blockLightFromIndex(lightIndex);
		if (blockLight >= LIGHT_LEVEL) return lightIndex;
		int dynamicLight = dynamicBlockLight(x, y, z);
		return dynamicLight > blockLight
			? LightIndexHelper.setBlockLight(lightIndex, dynamicLight)
			: lightIndex;
	}

	public static int dynamicBlockLight(double x, double y, double z) {
		return dynamicBlockLight(MathHelper.floor(x), MathHelper.floor(y), MathHelper.floor(z));
	}

	private static int dynamicBlockLight(int blockX, int blockY, int blockZ) {
		List<TilePosc> sources = lightSources;
		if (sources.isEmpty()) return 0;
		int blockLight = 0;
		for (TilePosc source : sources) {
			int distance = Math.abs(blockX - source.x())
				+ Math.abs(blockY - source.y())
				+ Math.abs(blockZ - source.z());
			int sourceLight = LIGHT_LEVEL - distance;
			if (sourceLight > blockLight) {
				blockLight = sourceLight;
				if (blockLight == LIGHT_LEVEL) return blockLight;
			}
		}
		return blockLight;
	}
}
