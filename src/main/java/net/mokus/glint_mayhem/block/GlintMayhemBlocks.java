package net.mokus.glint_mayhem.block;

//? if <26.1 {
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
//?} else {
/*import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
 *///?}
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.mokus.glint_mayhem.GlintMayhem;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

public class GlintMayhemBlocks {

    public static final Block GLINT_TABLE = registerBlock("glint_table",
            GlintTableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ENCHANTING_TABLE),true, CreativeModeTabs.FUNCTIONAL_BLOCKS);

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties settings, boolean hasBlockItem, @Nullable ResourceKey<CreativeModeTab> group) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(GlintMayhem.MOD_ID, name));
        Block block = factory.apply(settings.setId(key));
        if (hasBlockItem){
            registerBlockItem(name, block);
        }
        Block registeredBlock = Registry.register(BuiltInRegistries.BLOCK, key, block);
        if (!(group == null)){
            //? if <26.1 {
            ItemGroupEvents.modifyEntriesEvent(group).register(entries -> entries.accept(registeredBlock));
            //?} else {
            /*CreativeModeTabEvents.modifyOutputEvent(group).register(output -> output.accept(registeredBlock));
             *///?}
        }
        return registeredBlock;
    }

    private static void registerBlockItem(String name, Block block) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GlintMayhem.MOD_ID, name));
        Registry.register(BuiltInRegistries.ITEM, key, new BlockItem(block, new Item.Properties().setId(key)));
    }

    public static void init(){
    }
}
