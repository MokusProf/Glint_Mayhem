package net.mokus.glint_mayhem.mixin.rendering.glint;

import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.mokus.glint_mayhem.glint.GlintData;
import net.mokus.glint_mayhem.mixin.accessor.ItemStackRenderStateAccessor;
import net.mokus.glint_mayhem.mixin.accessor.LayerRenderStateAccessor;
import net.mokus.glint_mayhem.GlintMayhemComponents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Arrays;

@Mixin(ItemModelResolver.class)
public class ItemModelResolverMixin {
    @Inject(method = "updateForTopItem", at = @At("TAIL"))
    private void glintmayhem$glintColor(ItemStackRenderState itemStackRenderState, ItemStack itemStack,
                                        ItemDisplayContext itemDisplayContext, Level level, ItemOwner itemOwner,
                                        int i, CallbackInfo ci) {
        GlintData data = itemStack.get(GlintMayhemComponents.GLINT_COLOR);
        if (data == null) return;

        int tint = ((1 + data.type()) << 24) | (data.rgb() & 0xFFFFFF);

        //? if <26.1 {
        LayerRenderStateAccessor layer = (LayerRenderStateAccessor) ((ItemStackRenderStateAccessor) itemStackRenderState).glintmayhem$firstLayer();
        int[] old = layer.glintmayhem$getTintLayers();
        int[] tints = Arrays.copyOf(old, old.length + 1);
        tints[old.length] = tint;
        layer.glintmayhem$setTintLayers(tints);
        //?} else {
        /*((ItemStackRenderState.LayerRenderState) ((ItemStackRenderStateAccessor) itemStackRenderState).glintmayhem$firstLayer()).tintLayers().add(tint);
         *///?}

        itemStackRenderState.appendModelIdentityElement(data);
        itemStackRenderState.setAnimated();
    }
}