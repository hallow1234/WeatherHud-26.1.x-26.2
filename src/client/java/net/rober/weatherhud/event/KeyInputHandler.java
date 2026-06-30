package net.rober.weatherhud.event;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.resources.Identifier;
import net.rober.weatherhud.WeatherHud;
import net.rober.weatherhud.WeatherHudClient;
import org.lwjgl.glfw.GLFW;

public class KeyInputHandler {
	public static final String WEATHERHUD_KEYMAP_TOGGLE = "Toggle render";
	public static final KeyMapping.Category KEY_CATEGORY_WEATHER_HUD =
			KeyMapping.Category.register(Identifier.fromNamespaceAndPath(WeatherHud.MOD_ID, "weather_hud"));

	public static KeyMapping toggleKey;

	public static void registerKeyInputs() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (toggleKey.consumeClick()) {
				WeatherHudClient.rendering = !WeatherHudClient.rendering;
			}
		});
	}

	public static void register() {
		toggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				WEATHERHUD_KEYMAP_TOGGLE,
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_O,
				KEY_CATEGORY_WEATHER_HUD
		));
		registerKeyInputs();
	}
}
