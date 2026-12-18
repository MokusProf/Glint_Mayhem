package net.mokus.glint_mayhem.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
//? if <26.1 {
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
        //?} else {
/*import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
 *///?}
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.world.level.block.Block;
import net.mokus.glint_mayhem.block.GlintMayhemBlocks;

import java.util.function.Function;

import static net.minecraft.client.data.models.model.TextureMapping.getBlockTexture;

public class GlintMayhemModelProvider extends FabricModelProvider {
    public GlintMayhemModelProvider(
            //? if <26.1 {
            FabricDataOutput
                    //?} else {
                    /*FabricPackOutput
                     *///?}
                    output) {
        super(output);
    }


    public static TextureMapping glint_table(Block block) {
        return new TextureMapping()
                .put(TextureSlot.PARTICLE, getBlockTexture(block, "_top"))
                .put(TextureSlot.DOWN, getBlockTexture(block, "_bottom"))
                .put(TextureSlot.UP, getBlockTexture(block, "_top"))
                .put(TextureSlot.NORTH, getBlockTexture(block, "_side"))
                .put(TextureSlot.SOUTH, getBlockTexture(block, "_side"))
                .put(TextureSlot.EAST, getBlockTexture(block, "_side"))
                .put(TextureSlot.WEST, getBlockTexture(block, "_side"));
    }

    public final void createGlintTable(Block block, Function<Block, TextureMapping> function, BlockModelGenerators generators) {
        TextureMapping textureMapping = function.apply(block);
        generators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, BlockModelGenerators.plainVariant(ModelTemplates.CUBE.create(block, textureMapping, generators.modelOutput))));
    }



    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
       createGlintTable(GlintMayhemBlocks.GLINT_TABLE, GlintMayhemModelProvider::glint_table, blockStateModelGenerator);
    }



    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
    }
}
