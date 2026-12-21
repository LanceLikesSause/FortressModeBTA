package lancelikessause.tougher.client.screen;

import lancelikessause.tougher.TougherConfig;
import net.minecraft.client.gui.ButtonElement;
import net.minecraft.client.gui.Screen;

import java.util.List;

public class ModConfigScreen extends Screen {
	private static final int DONE_BUTTON = -1;
	private static final List<Setting> SETTINGS = List.of(
		new Setting("animalChanges", "Animal changes"),
		new Setting("foodChanges", "Food changes"),
		new Setting("bedChanges", "Bed changes"),
	    new Setting("newMonsters", "New monsters")

	);

	public ModConfigScreen(Screen parent) {
		super(parent);
	}

	@Override
	public void init() {
		buttons.clear();
		int centerX = width / 2;
		for (int index = 0; index < SETTINGS.size(); index++) {
			Setting setting = SETTINGS.get(index);
			add(new ButtonElement(index, centerX + 30, 50 + index * 30, 120, 20, setting.buttonText()));
		}
		add(new ButtonElement(DONE_BUTTON, centerX - 30, height - 32, 60, 20, "Done"));
	}

	@Override
	public void render(int mouseX, int mouseY, float partialTick) {
		renderBackground();
		fontRenderer.renderCentered("Fortress Mode Settings", width / 2, 24).setShadow().call();
		for (int index = 0; index < SETTINGS.size(); index++) {
			fontRenderer.render(SETTINGS.get(index).label, width / 2 - 150, 54 + index * 30).setShadow().call();
		}
		super.render(mouseX, mouseY, partialTick);
	}

	@Override
	protected void buttonClicked(ButtonElement button) {
		if (button.id == DONE_BUTTON) {
			mc.displayScreen(parentScreen);
			return;
		}

		if (button.id >= 0 && button.id < SETTINGS.size()) {
			SETTINGS.get(button.id).toggle();
			init();
		}
	}

	private static final class Setting {
		private final String key;
		private final String label;

		private Setting(String key, String label) {
			this.key = key;
			this.label = label;
		}

		private boolean value() {
			return TougherConfig.CFG.getBoolean("Fortress Mode settings." + key);
		}

		private String buttonText() {
			return value() ? "ON" : "OFF";
		}

		private void toggle() {
			TougherConfig.setSetting(key, !value());
		}
	}
}
