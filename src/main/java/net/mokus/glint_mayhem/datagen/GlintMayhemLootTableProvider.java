package net.mokus.glint_mayhem.datagen;

//? if <26.1 {
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
        //? } else {
/*import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
*///? }

//? if <26.2 {
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.advancements.criterion.StatePropertiesPredicate;
        //? } else {
/*import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
*///? }
//? if <26.3 {
import net.minecraft.world.level.storage.loot.IntRange;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
//?} else {
/*import net.minecraft.world.level.storage.loot.IntLimit;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
*///?}
import net.minecraft.core.HolderLookup;
import net.mokus.glint_mayhem.block.GlintMayhemBlocks;

import java.util.concurrent.CompletableFuture;

//? if <26.1 {
public class GlintMayhemLootTableProvider extends FabricBlockLootTableProvider {
    public GlintMayhemLootTableProvider(FabricDataOutput dataOutput,
                                //? } else {
/*public class GlintMayhemLootTableProvider extends FabricBlockLootSubProvider {
    public GlintMayhemLootTableProvider(FabricPackOutput dataOutput,
*///? }

                                           CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(GlintMayhemBlocks.GLINT_TABLE);
    }
}
