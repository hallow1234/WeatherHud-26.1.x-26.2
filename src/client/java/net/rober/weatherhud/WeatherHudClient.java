package net.rober.weatherhud;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.resources.Identifier;
import net.rober.weatherhud.client.WeatherHudOverlay;
import net.rober.weatherhud.event.KeyInputHandler;
import net.rober.weatherhud.networking.ModMessages;

public class WeatherHudClient implements ClientModInitializer {
	public static boolean rendering = true;

	@Override
	public void onInitializeClient() {
		ModMessages.registerS2CPackets();

		HudElementRegistry.attachElementBefore(
				VanillaHudElements.CHAT,
				Identifier.fromNamespaceAndPath(WeatherHud.MOD_ID, "weather_hud"),
				new WeatherHudOverlay()
		);

		KeyInputHandler.register();
	}
}
