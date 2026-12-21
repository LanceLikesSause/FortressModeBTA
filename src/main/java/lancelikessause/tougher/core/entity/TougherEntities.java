package lancelikessause.tougher.core.entity;

import lancelikessause.tougher.core.entity.projectiles.ProjectileSpiderweb;
//import lancelikessause.tougher.core.entity.unused.*;
import net.minecraft.core.entity.EntityDispatcher;
import net.minecraft.core.util.collection.NamespaceID;

import static lancelikessause.tougher.TougherMod.MOD_ID;

public class TougherEntities {
	public static void initializeEntities() {
		/*
		EntityDispatcher.getInstance().addMapping(MobAutomaton.class, NamespaceID.fromPool(MOD_ID, "automaton"), MobAutomaton::new);
		EntityDispatcher.getInstance().addMapping(MobTroll.class, NamespaceID.fromPool(MOD_ID, "troll"), MobTroll::new);
		EntityDispatcher.getInstance().addMapping(MobWraith.class, NamespaceID.fromPool(MOD_ID, "wraith"), MobWraith::new);
		EntityDispatcher.getInstance().addMapping(MobMeaty.class, NamespaceID.fromPool(MOD_ID, "meaty"), MobMeaty::new);
		EntityDispatcher.getInstance().addMapping(MobLich.class, NamespaceID.fromPool(MOD_ID, "lich"), MobLich::new);
		EntityDispatcher.getInstance().addMapping(MobGoblin.class, NamespaceID.fromPool(MOD_ID, "goblin"), MobGoblin::new);
		EntityDispatcher.getInstance().addMapping(MobTreant.class, NamespaceID.fromPool(MOD_ID, "treant"), MobTreant::new);
    	*/
		EntityDispatcher.getInstance().addMapping(ProjectileSpiderweb.class, NamespaceID.fromPool(MOD_ID, "spiderweb"), ProjectileSpiderweb::new);

	}
}
