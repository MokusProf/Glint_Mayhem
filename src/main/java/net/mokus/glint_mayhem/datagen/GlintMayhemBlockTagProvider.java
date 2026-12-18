package net.mokus.glint_mayhem.datagen;

//? if <26.1 {
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
//? } else {
/*import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
*///? }
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.mokus.glint_mayhem.block.GlintMayhemBlocks;



import java.util.concurrent.CompletableFuture;


//? if <26.1 {
public class GlintMayhemBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public GlintMayhemBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
//?} else {
/*public class GlintMayhemBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
public GlintMayhemBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
*///?}

        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tagPort(BlockTags.MINEABLE_WITH_PICKAXE, GlintMayhemBlocks.GLINT_TABLE);
    }

    /**
     * @Author Searchies
     * lowkey joinked the code however it did stated i could check how you ported it across different versions
     */
    public void tagPort(TagKey<Block> tag, Block block) {
        //? if <26.2 {
        valueLookupBuilder(tag).add(block);
        //?} else {
        /*tag(tag).add(block.properties().blockIdOrThrow());
         *///?}
    }
}
