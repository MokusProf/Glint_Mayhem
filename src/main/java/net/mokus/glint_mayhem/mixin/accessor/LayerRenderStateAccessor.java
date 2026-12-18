package net.mokus.glint_mayhem.mixin.accessor;

import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ItemStackRenderState.LayerRenderState.class)
public interface LayerRenderStateAccessor {
    //? if <26.1 {
    @Accessor("tintLayers")
    int[] glintmayhem$getTintLayers();

    @Accessor("tintLayers")
    void glintmayhem$setTintLayers(int[] tintLayers);
    //?} else {
    /*@Accessor("tintLayers")
    it.unimi.dsi.fastutil.ints.IntList glintmayhem$getTintLayers();

    @Accessor("tintLayers")
    void glintmayhem$setTintLayers(it.unimi.dsi.fastutil.ints.IntList tintLayers);
    *///?}
}