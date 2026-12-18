package net.mokus.glint_mayhem.datagen;

//? if <26.1 {
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
        //?} else {
/*import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
 *///?}
//? if >= 26.3 {
/*import net.minecraft.advancements.Advancement;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Recipe;
*///?}
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.mokus.glint_mayhem.block.GlintMayhemBlocks;

import java.util.concurrent.CompletableFuture;

public class GlintMayhemRecipeProvider extends FabricRecipeProvider {
    public GlintMayhemRecipeProvider(
            //? if <26.1 {
            FabricDataOutput
                    //?} else {
                    /*FabricPackOutput
                     *///?}
                    output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries,
                                                  //? if <26.3 {
                                                  RecipeOutput exporter
                                                  //?} else {
            /*BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements
             *///?}
    ) {
        return new RecipeProvider(
                //? if <26.3 {
                registries, exporter
                //?} else {
                /*recipes, advancements
                 *///?}
        ) {
            @Override
            public void buildRecipes() {
                shaped(RecipeCategory.BUILDING_BLOCKS,GlintMayhemBlocks.GLINT_TABLE)
                        .define('X', Items.ENCHANTING_TABLE)
                        .define('#', Items.AMETHYST_SHARD)
                        .pattern(" # ")
                        .pattern("#X#")
                        .pattern(" # ")
                        .unlockedBy("has_enchanting_table", this.has(Items.ENCHANTING_TABLE))
                        .save(this.output);
            }
        };
    }

    @Override
    public String getName() {
        return "GlintMayhemRecipeProvider";
    }
}
