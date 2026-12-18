package net.mokus.glint_mayhem.mixin.rendering.glint;


import net.minecraft.client.renderer.rendertype.RenderType;
import net.mokus.glint_mayhem.glint.GlintMayhemGlint;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if < 26.1 {
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemDisplayContext;

import java.util.List;
//?} elif = 26.1 {
/*import com.mojang.blaze3d.vertex.QuadInstance;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.resources.model.geometry.BakedQuad;
*///?} else {
/*import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer;
import net.mokus.glint_mayhem.mixin.accessor.RenderTypeFeatureRendererAccessor;
*///?}

//? if < 26.1 {
@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {
    @Shadow
    private static void renderQuadList(PoseStack poseStack, VertexConsumer vertexConsumer, List<BakedQuad> list, int[] is, int i, int j) {
        throw new AssertionError();
    }

    @Inject(method = "getLayerColorSafe", at = @At("RETURN"), cancellable = true)
    private static void sanctuary$ignoreMarker(int[] is, int i, CallbackInfoReturnable<Integer> cir) {
        if (i >= 0 && i < is.length && (is[i] >>> 24) >= 1 && (is[i] >>> 24) <= 5) cir.setReturnValue(-1);
    }

    @Inject(method = "renderItem", at = @At("RETURN"))
    private static void sanctuary$sheen(ItemDisplayContext itemDisplayContext, PoseStack poseStack, MultiBufferSource multiBufferSource,
                                        int i, int j, int[] is, List<BakedQuad> list, RenderType renderType,
                                        ItemStackRenderState.FoilType foilType, CallbackInfo ci) {
        if (is.length == 0) return;
        int marker = is[is.length - 1];
        int alpha = marker >>> 24;
        if (alpha < 1 || alpha > 5) return;

        if (multiBufferSource instanceof OutlineBufferSource) return;

        if (multiBufferSource instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(renderType);
        }

        RenderType sheen = GlintMayhemGlint.get(alpha - 1);
        int argb = 0xFF000000 | (marker & 0xFFFFFF);
        renderQuadList(poseStack, new GlintMayhemGlint.Tint(multiBufferSource.getBuffer(sheen), argb), list, is, i, j);

        if (multiBufferSource instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(sheen);
        }
    }
}
//?} elif = 26.1 {
/*@Mixin(ItemFeatureRenderer.class)
public abstract class ItemRendererMixin {
    @Inject(method = "getLayerColorSafe([II)I", at = @At("RETURN"), cancellable = true)
    private static void sanctuary$ignoreMarker(int[] layers, int layer, CallbackInfoReturnable<Integer> cir) {
        if (layer >= 0 && layer < layers.length && (layers[layer] >>> 24) >= 1 && (layers[layer] >>> 24) <= 5) cir.setReturnValue(-1);
    }

    @Inject(method = "renderItem", at = @At("RETURN"))
    private void sanctuary$sheen(MultiBufferSource.BufferSource bufferSource, OutlineBufferSource outlineBufferSource,
                                 SubmitNodeStorage.ItemSubmit submit, CallbackInfo ci) {
        int[] tints = submit.tintLayers();
        if (tints.length == 0) return;
        int marker = tints[tints.length - 1];
        int alpha = marker >>> 24;
        if (alpha < 1 || alpha > 5) return;

        RenderType sheen = GlintMayhemGlint.get(alpha - 1);
        int argb = 0xFF000000 | (marker & 0xFFFFFF);

        QuadInstance instance = new QuadInstance();
        instance.setColor(-1);
        instance.setLightCoords(submit.lightCoords());
        instance.setOverlayCoords(submit.overlayCoords());

        for (BakedQuad quad : submit.quads()) {
            bufferSource.endBatch(quad.materialInfo().itemRenderType());
            new GlintMayhemGlint.Tint(bufferSource.getBuffer(sheen), argb).putBakedQuad(submit.pose(), quad, instance);
        }
        bufferSource.endBatch(sheen);
    }
}
*///?} else {
/*@Mixin(ItemFeatureRenderer.class)
public abstract class ItemRendererMixin {
    @Inject(method = "getLayerColorSafe([II)I", at = @At("RETURN"), cancellable = true)
    private static void sanctuary$ignoreMarker(int[] layers, int layer, CallbackInfoReturnable<Integer> cir) {
        if (layer >= 0 && layer < layers.length && (layers[layer] >>> 24) >= 1 && (layers[layer] >>> 24) <= 5) cir.setReturnValue(-1);
    }

    @Inject(method = "prepareMainSubmit", at = @At("RETURN"))
    private void sanctuary$sheen(ItemFeatureRenderer.Submit submit, CallbackInfo ci) {
        int[] tints = submit.tintLayers();
        if (tints.length == 0) return;
        int marker = tints[tints.length - 1];
        int alpha = marker >>> 24;
        if (alpha < 1 || alpha > 5) return;

        RenderType sheen = GlintMayhemGlint.get(alpha - 1);
        int argb = 0xFF000000 | (marker & 0xFFFFFF);

        QuadInstance instance = new QuadInstance();
        instance.setColor(-1);
        instance.setLightCoords(submit.lightCoords());
        instance.setOverlayCoords(submit.overlayCoords());

        for (BakedQuad quad : submit.quads()) {
            VertexConsumer buffer = ((RenderTypeFeatureRendererAccessor) (Object) this).glintmayhem$getVertexBuilder(sheen);
            new GlintMayhemGlint.Tint(buffer, argb).putBakedQuad(submit.pose(), quad, instance);
        }
    }
}
*///?}