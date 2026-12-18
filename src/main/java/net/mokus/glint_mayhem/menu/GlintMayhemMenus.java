package net.mokus.glint_mayhem.menu;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.mokus.glint_mayhem.GlintMayhem;

public class GlintMayhemMenus {

    public static final MenuType<GlintTableMenu> GLINT_TABLE = Registry.register(
            BuiltInRegistries.MENU,
            Identifier.fromNamespaceAndPath(GlintMayhem.MOD_ID, "glint_table"),
            new MenuType<>(GlintTableMenu::new, FeatureFlags.VANILLA_SET));

    public static void init() {
    }
}
