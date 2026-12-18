package net.mokus.glint_mayhem.mixin;

//? if <26.2 {



import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.mokus.glint_mayhem.mixin.accessor.BufferSourceAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiBufferSource.BufferSource.class)
public class BufferSourceMixin {
    @Inject(method = "getBuffer", at = @At("HEAD"))
    private void sanctuary$registerSheen(RenderType renderType, CallbackInfoReturnable<VertexConsumer> cir) {
        if (!renderType.toString().contains("sheen")) return;
        ((BufferSourceAccessor) (Object) this).glintmayhem$getFixedBuffers().computeIfAbsent(renderType, key -> new ByteBufferBuilder(1536));
    }
}
//?} else {
/*import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ItemFeatureRenderer.class)
public class BufferSourceMixin {
}
*///?}