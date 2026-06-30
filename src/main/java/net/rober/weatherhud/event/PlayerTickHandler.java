package net.rober.weatherhud.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.saveddata.WeatherData;
import net.rober.weatherhud.WeatherHud;
import net.rober.weatherhud.networking.packets.WeatherDataS2CPacket;

public class PlayerTickHandler implements ServerTickEvents.StartTick {
	@Override
	public void onStartTick(MinecraftServer server) {
		WeatherHud.timer--;
		if (WeatherHud.timer <= 0) {
			ServerLevel overworld = server.overworld();
			WeatherData weatherData = overworld.getWeatherData();

			WeatherDataS2CPacket payload = new WeatherDataS2CPacket(
					weatherData.getRainTime(),
					weatherData.getThunderTime(),
					weatherData.isRaining(),
					weatherData.isThundering()
			);

			for (ServerPlayer player : PlayerLookup.level(overworld)) {
				ServerPlayNetworking.send(player, payload);
			}

			WeatherHud.timer = 20;
		}
	}
}
