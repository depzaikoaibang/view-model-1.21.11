package ru.harimasa.viewmodel;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import ru.harimasa.viewmodel.config.VMConfig;
import ru.harimasa.viewmodel.config.VMScreen;

public class ViewModel implements ClientModInitializer {
    public static final String MOD_ID = "viewmodel";
    public static VMConfig CONFIG;
    private static final KeyBinding.Category CATEGORY = KeyBinding.Category.create(Identifier.of(MOD_ID, "main"));
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        CONFIG = VMConfig.load();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.viewmodel.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.player != null) {
                    client.setScreen(new VMScreen(client.currentScreen));
                }
            }
        });
    }
}
