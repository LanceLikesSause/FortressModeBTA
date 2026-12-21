package lancelikessause.tougher.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.particle.Particle;
import net.minecraft.client.render.texture.stitcher.TextureRegistry;
import net.minecraft.core.world.World;

import static lancelikessause.tougher.TougherMod.MOD_ID;

@Environment(EnvType.CLIENT)
public class ParticleBlood extends Particle {
	public ParticleBlood(World world, double x, double y, double z, double xd, double yd, double zd) {
		super(world, x, y, z, xd, yd, zd);
		this.tex = TextureRegistry.getTexture(MOD_ID + ":particle/blood");
		this.size = 1.0f;
		this.lifetime = 8;
		this.gravity = 1f;
	}
}
