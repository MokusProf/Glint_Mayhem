package net.mokus.glint_mayhem.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class GlintMayhemDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(GlintMayhemLangProvider::new);
		pack.addProvider(GlintMayhemModelProvider::new);
		pack.addProvider(GlintMayhemRecipeProvider::new);
		pack.addProvider(GlintMayhemLootTableProvider::new);
		pack.addProvider(GlintMayhemBlockTagProvider::new);
	}
}
