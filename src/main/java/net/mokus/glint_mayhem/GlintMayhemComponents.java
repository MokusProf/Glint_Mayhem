package net.mokus.glint_mayhem;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.mokus.glint_mayhem.glint.GlintData;

public class GlintMayhemComponents {

    public static final DataComponentType<GlintData> GLINT_COLOR = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(GlintMayhem.MOD_ID, "glint_color"),
            DataComponentType.<GlintData>builder()
                    .persistent(GlintData.CODEC)
                    .networkSynchronized(GlintData.STREAM_CODEC)
                    .build());

    public static void init() {
    }
}
