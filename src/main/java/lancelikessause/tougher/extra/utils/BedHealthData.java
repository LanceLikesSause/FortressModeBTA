package lancelikessause.tougher.extra.utils;

import com.mojang.nbt.tags.CompoundTag;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePosc;
import net.minecraft.core.world.saveddata.SavedData;

public class BedHealthData extends SavedData {
	private static final String DATA_ID = "tougher_bed_uses";
	private static final String USES_TAG = "bed_uses";

	private CompoundTag bedUses = new CompoundTag();

	public BedHealthData(String id) {
		super(id);
	}

	public static BedHealthData get(World world) {
		BedHealthData data = (BedHealthData) world.getSavedData(BedHealthData.class, DATA_ID);
		if (data == null) {
			data = new BedHealthData(DATA_ID);
			world.setSavedData(DATA_ID, data);
		}
		return data;
	}

	public int recordUse(int dimensionId, TilePosc pos) {
		String key = key(dimensionId, pos);
		int uses = this.bedUses.getInteger(key) + 1;
		this.bedUses.putInt(key, uses);
		this.setDirty();
		return uses;
	}

	public void forget(int dimensionId, TilePosc pos) {
		if (this.bedUses.getValue().remove(key(dimensionId, pos)) != null) {
			this.setDirty();
		}
	}

	@Override
	public void load(CompoundTag tag) {
		this.bedUses = tag.getCompoundOrDefault(USES_TAG, new CompoundTag());
	}

	@Override
	public void save(CompoundTag tag) {
		tag.putCompound(USES_TAG, this.bedUses);
	}

	private static String key(int dimensionId, TilePosc pos) {
		return dimensionId + ":" + pos.x() + ":" + pos.y() + ":" + pos.z();
	}
}
