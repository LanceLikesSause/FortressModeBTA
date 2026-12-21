package lancelikessause.tougher;

//import lancelikessause.tougher.core.entity.*;
import io.github.prospector.modmenu.api.ModMenuApi;
//import lancelikessause.tougher.client.screen.ModConfigScreen;
import lancelikessause.tougher.client.renderer.ModRenderers;
//import lancelikessause.tougher.client.particle.ParticleBlood;
//import lancelikessause.tougher.core.entity.unused.*;
import net.fabricmc.api.ClientModInitializer;
//import net.minecraft.client.gui.guidebook.mobs.MobInfoRegistry;
//import net.minecraft.client.gui.Screen;
//import net.minecraft.client.gui.guidebook.mobs.MobInfoRegistry;
//import net.minecraft.client.render.particle.ParticleDispatcher;
import net.minecraft.client.sound.SoundRepository;
import net.minecraft.core.sound.SoundTypes;
import turniplabs.halplibe.event.defs.ClientEvents;
import turniplabs.halplibe.util.dependency.Key;

import static lancelikessause.tougher.TougherMod.MOD_ID;

//import java.util.function.Function;


public class TougherClient implements ClientModInitializer, ModMenuApi {
	//public static final String BLOOD_PARTICLE_ID = MOD_ID + ":meaty_blood";

	@Override
	public void onInitializeClient() {
		ClientEvents.BEFORE_CLIENT_START.listen(Key.of(MOD_ID), this::beforeClientStart);
		ClientEvents.AFTER_CLIENT_START.listen(Key.of(MOD_ID), this::afterClientStart);
		ClientEvents.ENTITY_RENDERER_RELOAD.listen(Key.of(MOD_ID), new ModRenderers()::initEntityModels);
		ClientEvents.ITEM_MODEL_RELOAD.listen(Key.of(MOD_ID), new ModRenderers()::initItemModels);
		ClientEvents.BLOCK_MODEL_RELOAD.listen(Key.of(MOD_ID), new ModRenderers()::initBlockModels);
	}

	public void beforeClientStart() {
		SoundRepository.namespaceAdded(MOD_ID);
		SoundTypes.loadSoundsJson(MOD_ID);
	}

	public void afterClientStart() {
		/*
		ParticleDispatcher.getInstance().addDispatch(BLOOD_PARTICLE_ID,
			(world, x, y, z, xd, yd, zd, data) -> new ParticleBlood(world, x, y, z, xd, yd, zd));

		MobInfoRegistry.register(MobAutomaton.class,
		 "tougher.automaton.name", "tougher.automoton.desc", 20, 1, null);
		MobInfoRegistry.register(MobTroll.class,
		 "tougher.troll.name", "tougher.troll.desc", 100, 1, null);
		MobInfoRegistry.register(MobWraith.class,
		 "tougher.wraith.name", "tougher.wraith.desc", 20, 1, null);
		MobInfoRegistry.register(MobMeaty.class,
		 "tougher.meaty.name", "tougher.meaty.desc", 20, 1, null);
		MobInfoRegistry.register(MobLich.class,
		 "tougher.lich.name", "tougher.lich.desc", 20, 1, null);
		MobInfoRegistry.register(MobGoblin.class,
		 "tougher.goblin.name", "tougher.goblin.desc", 20, 1, null);
		MobInfoRegistry.register(MobTreant.class,
			"tougher.treant.name", "tougher.treant.desc", 20, 1, null);
		 */
	}

	@Override
	public String getModId() {
		return MOD_ID;
	}

	//@Override
	//public Function<Screen, ? extends Screen> getConfigScreenFactory() {
	//	return ModConfigScreen::new;
	//}
}
