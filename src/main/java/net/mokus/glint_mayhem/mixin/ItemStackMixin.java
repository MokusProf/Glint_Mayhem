package net.mokus.glint_mayhem.mixin;

import net.minecraft.world.item.ItemStack;
import net.mokus.glint_mayhem.GlintMayhemComponents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {

    @Inject(method = "hasFoil", at = @At("RETURN"), cancellable = true)
    private void sanctuary$fuckVanillaGlint(CallbackInfoReturnable<Boolean> cir) {
        ItemStack self = (ItemStack) (Object) this;
        if (self.has(GlintMayhemComponents.GLINT_COLOR)) cir.setReturnValue(false);
    }
}
