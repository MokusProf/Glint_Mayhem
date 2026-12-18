package net.mokus.glint_mayhem;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.mokus.glint_mayhem.glint.GlintMayhemGlint;
import net.mokus.glint_mayhem.menu.GlintMayhemMenus;
import net.mokus.glint_mayhem.menu.GlintTableScreen;

public class GlintMayhemClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		GlintMayhemGlint.init();
		MenuScreens.register(GlintMayhemMenus.GLINT_TABLE, GlintTableScreen::new);
	}
}
