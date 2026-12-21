package lancelikessause.tougher;

import turniplabs.halplibe.util.TomlConfigHandler;
import turniplabs.halplibe.util.toml.Toml;

import java.io.IOException;
import java.nio.file.Files;

public class TougherConfig {
	public static TomlConfigHandler CFG;

	public static void load() {
		Toml t = new Toml("Fortress Mode's TOML Config");

		t.addCategory("Fortress Mode settings")
			.addEntry("animalChanges", "makes vanilla and BTA! monsters more difficult.", true)
			.addEntry("foodChanges", "makes vanilla and BTA! food more difficult.", true)
			.addEntry("bedChanges", "makes beds more difficult.", true)
		    .addEntry("newMonsters", "adds new monsters", true);


		CFG = new TomlConfigHandler(TougherMod.MOD_ID, t);

	}

	public static boolean animalChanges;
	public static boolean foodChanges;
	public static boolean bedChanges;
	public static boolean newMonsters;

	public static void initialize() {
		animalChanges = CFG.getBoolean("Fortress Mode settings.animalChanges");
		foodChanges = CFG.getBoolean("Fortress Mode settings.foodChanges");
		bedChanges = CFG.getBoolean("Fortress Mode settings.bedChanges");
		newMonsters = CFG.getBoolean("Fortress Mode settings.newMonsters");
	}

	public static void setSetting(String key, Object value) {
		Toml rawConfig = CFG.getRawParsed();
		rawConfig.addEntry("Fortress Mode settings." + key, value);
		try {
			Files.writeString(CFG.getConfigFile().toPath(), rawConfig.toString());
		} catch (IOException e) {
			throw new IllegalStateException("Could not save Fortress Mode setting: " + key, e);
		}
		CFG.loadConfig();
		initialize();
	}
}
