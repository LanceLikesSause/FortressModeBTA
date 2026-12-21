package lancelikessause.tougher;

import lancelikessause.tougher.core.blocks.TougherBlocks;
import lancelikessause.tougher.core.TougherRecipes;
import lancelikessause.tougher.core.item.TougherItems;
import lancelikessause.tougher.core.entity.*;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import turniplabs.halplibe.HalpLibe;
import turniplabs.halplibe.event.defs.CommonEvents;
import turniplabs.halplibe.util.dependency.Key;

import java.awt.*;

public class TougherMod implements ModInitializer {
	public static final String MOD_ID = HalpLibe.registerMod("tougher", true);
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		TougherConfig.load();
		CommonEvents.BEFORE_GAME_START.listen(Key.of(MOD_ID), this::beforeGameStart);
		CommonEvents.RECIPES_READY.listen(Key.of(MOD_ID), TougherRecipes::initalizeRecipes);
		CommonEvents.AFTER_GAME_START.listen(Key.of(MOD_ID), this::afterGameStart);
		LOGGER.info("Tougher Than Adventure initialized.");
	}

	public void beforeGameStart() {
		TougherConfig.initialize();
		TougherItems.initializeItems();
		TougherEntities.initializeEntities();
		TougherBlocks.initializeBlocks();
	}

	public void afterGameStart() {
	}

}
