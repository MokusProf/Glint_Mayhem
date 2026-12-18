package net.mokus.glint_mayhem;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import net.mokus.glint_mayhem.block.GlintMayhemBlocks;
import net.mokus.glint_mayhem.menu.GlintMayhemMenus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GlintMayhem implements ModInitializer {
	public static final String MOD_ID = "glint_mayhem";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		GlintMayhemComponents.init();
		GlintMayhemBlocks.init();
		GlintMayhemMenus.init();

		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
