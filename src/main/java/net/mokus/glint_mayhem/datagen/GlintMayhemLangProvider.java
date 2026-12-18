package net.mokus.glint_mayhem.datagen;

//? if <26.1 {
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
//? } else {
/*import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
 *///? }
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.mokus.glint_mayhem.block.GlintMayhemBlocks;

import java.util.concurrent.CompletableFuture;

public class GlintMayhemLangProvider extends FabricLanguageProvider {
    //? if <26.1 {
    public GlintMayhemLangProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        //? } else {
        /*public GlintMayhemLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
         *///? }
        super(dataOutput, "en_us", registryLookup);
    }


    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {

        translationBuilder.add(GlintMayhemBlocks.GLINT_TABLE.asItem(),"Glint Table");
        translationBuilder.add("container.glintmayhem.glint_table","Glint Table");
    }
}
