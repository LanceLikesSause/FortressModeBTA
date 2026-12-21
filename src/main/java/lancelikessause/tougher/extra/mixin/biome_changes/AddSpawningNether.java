package lancelikessause.tougher.extra.mixin.biome_changes;

//import lancelikessause.tougher.core.entity.unused.MobWraith;
//import lancelikessause.tougher.core.entity.unused.MobMeaty;
//import net.minecraft.core.entity.SpawnListEntry;
//import net.minecraft.core.enums.MobCategory;
//import net.minecraft.core.world.biome.Biome;
import net.minecraft.core.world.biome.nether.BiomeNether;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = BiomeNether.class, remap = false)
public abstract class AddSpawningNether {

	@Inject(method = "<init>", remap = false, at = @At("TAIL"))
	private void addMobs(String key, CallbackInfo ci) {
		//Biome biome = (Biome) (Object) this;
		//biome.getSpawnableList(MobCategory.MONSTER).add(new SpawnListEntry(MobWraith.class, 0));
		//biome.getSpawnableList(MobCategory.MONSTER).add(new SpawnListEntry(MobMeaty.class, 0));
	}
}
