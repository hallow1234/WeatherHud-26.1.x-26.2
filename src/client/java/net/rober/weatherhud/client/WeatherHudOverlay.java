package net.rober.weatherhud.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.rober.weatherhud.WeatherHudClient;
import net.rober.weatherhud.networking.packets.WeatherDataS2CPacket;

public class WeatherHudOverlay implements net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement {

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics, DeltaTracker tickCounter) {
		if (!WeatherHudClient.rendering) {
			return;
		}

		Minecraft client = Minecraft.getInstance();
		net.minecraft.client.gui.Font font = client.font;

		final int x = 1;
		final int y = 30;
		final int height = font.lineHeight;

		graphics.text(font, "Rain counter: " + WeatherDataS2CPacket.SrainCounter,
				x, y,
				WeatherDataS2CPacket.Sraining ? 0xFF55FF55 : 0xFFFF5555, false);

		graphics.text(font, "Thunder counter: " + WeatherDataS2CPacket.SthunderCounter,
				x, y + height,
				WeatherDataS2CPacket.Sthundering ? 0xFF55FF55 : 0xFFFF5555, false);
	}
}
