package net.mokus.glint_mayhem.mixin.accessor;

import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;

//? if >= 26.2 {
/*import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(RenderTypeFeatureRenderer.class)
public interface RenderTypeFeatureRendererAccessor {
    @Invoker("getVertexBuilder")
    VertexConsumer glintmayhem$getVertexBuilder(RenderType renderType);
}
*///?} else {
@Mixin(Item.class)
public interface RenderTypeFeatureRendererAccessor {
}
//?}