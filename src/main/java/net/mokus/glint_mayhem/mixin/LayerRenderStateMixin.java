package net.mokus.glint_mayhem.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.mokus.glint_mayhem.glint.GlintMayhemGlint;
import net.mokus.glint_mayhem.mixin.accessor.LayerRenderStateAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStackRenderState.LayerRenderState.class)
public abstract class LayerRenderStateMixin {
    @Inject(method = "submit", at = @At("HEAD"))
    private void glintMayhem$begin(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int i, int j, int k, CallbackInfo ci) {
        var tints = ((LayerRenderStateAccessor) (Object) this).glintmayhem$getTintLayers();
        //? if <26.1 {
        GlintMayhemGlint.marker = tints.length > 0 ? tints[tints.length - 1] : 0;
        //?} else {
        /*GlintMayhemGlint.marker = tints != null && !tints.isEmpty() ? tints.getInt(tints.size() - 1) : 0;
         *///?}
    }

    @Inject(method = "submit", at = @At("RETURN"))
    private void glintMayhem$end(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int i, int j, int k, CallbackInfo ci) {
        GlintMayhemGlint.marker = 0;
    }
}