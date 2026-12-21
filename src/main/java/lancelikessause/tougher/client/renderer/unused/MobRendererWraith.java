/*
package lancelikessause.tougher.client.renderer.unused;

import lancelikessause.tougher.core.entity.unused.MobWraith;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.renderer.GLRenderer;
import net.minecraft.client.render.renderer.State;
import net.minecraft.client.render.entity.MobRenderer;
import net.minecraft.client.render.tessellator.TessellatorGeneral;
import net.minecraft.core.util.helper.Color;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.useless.dragonfly.models.entity.StaticEntityModel;

@Environment(EnvType.CLIENT)
public class MobRendererWraith extends MobRenderer<MobWraith> {

	public MobRendererWraith() {
		super(0.0F);
		this.setModel("main", "geometry.wraith", 0.0);
	}

	@Override
	protected @Nullable StaticEntityModel getAndSetupModelForLayer(@NotNull MobWraith mobWraith, float v, float partialTick, int layer) {
		return this.getModel("main");
	}

	protected int getOverlayColor(@NotNull MobWraith mobWraith, float partialTick) {
		return Color.intToIntARGB(255, 0, 0, 0);
	}

	@Override
	protected void renderAdditional(@NotNull TessellatorGeneral tessellator, MobWraith mobWraith, float partialTick) {
		if (mobWraith.getStalking() == 1) {
			this.bindTexture("/assets/tougher/textures/entity/wraith/eyes/" + mobWraith.getTextureReference() + ".png");
			GLRenderer.setLightmapCoord2i(15, 15);
			GLRenderer.setColor4f(1.0F, 1.0F, 1.0F, 1.0F);
			GLRenderer.enableState(State.CULL_FACE);
			this.getModel("main").render();
			GLRenderer.disableState(State.CULL_FACE);
		}
	}
}

 */
