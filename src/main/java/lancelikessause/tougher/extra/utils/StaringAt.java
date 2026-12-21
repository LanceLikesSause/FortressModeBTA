package lancelikessause.tougher.extra.utils;

import net.minecraft.core.entity.Mob;
import net.minecraft.core.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;

public class StaringAt {
	private static final double STARE_ALIGNMENT_THRESHOLD = .94;

	public static boolean isStaredAt(@NotNull Mob mob, @NotNull Player player) {
		Vector3d playerLookDirection = new Vector3d(player.getViewVector(1.0f));
		Vector3d entityToPlayerDirection = new Vector3d(mob.x - player.x, mob.bb.minY + mob.bbHeight * 0.5 - (player.y + player.bbHeight), mob.z - player.z);
		double entityToPlayerDistance = entityToPlayerDirection.length();
		if (entityToPlayerDistance == 0.0) {
			return false;
		}

		playerLookDirection.normalize();
		entityToPlayerDirection.div(entityToPlayerDistance);
		return playerLookDirection.dot(entityToPlayerDirection) >= STARE_ALIGNMENT_THRESHOLD
			&& player.canEntityBeSeen(mob);
	}
}
