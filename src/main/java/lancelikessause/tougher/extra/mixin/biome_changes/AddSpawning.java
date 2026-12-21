package lancelikessause.tougher.extra.mixin.biome_changes;

//import lancelikessause.tougher.core.entity.unused.MobWraith;
//import lancelikessause.tougher.core.entity.unused.MobGoblin;
//import lancelikessause.tougher.core.entity.unused.MobMeaty;
//import lancelikessause.tougher.core.entity.unused.MobTroll;
import net.minecraft.core.entity.SpawnListEntry;
import net.minecraft.core.world.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(value = Biome.class, remap = false)
public class AddSpawning {

	@Shadow protected List<SpawnListEntry> spawnableMonsterList;

	@Inject(method = "<init>", remap = false, at = @At("TAIL"))
	private void addMobs(String key, CallbackInfo ci) {
		//int trollSpawnRate = 0;
		//int wraithSpawnRate = 0;
		//int goblinSpawnRate = 0;
		//int meatySpawnRate = 0;
		//spawnableMonsterList.add(new SpawnListEntry(MobTroll.class, trollSpawnRate));
		//spawnableMonsterList.add(new SpawnListEntry(MobWraith.class, wraithSpawnRate));
		//spawnableMonsterList.add(new SpawnListEntry(MobGoblin.class, goblinSpawnRate));
		//spawnableMonsterList.add(new SpawnListEntry(MobMeaty.class, meatySpawnRate));
	}
}
