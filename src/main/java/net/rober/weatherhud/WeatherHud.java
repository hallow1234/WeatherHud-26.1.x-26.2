package net.rober.weatherhud;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.rober.weatherhud.event.PlayerTickHandler;
import net.rober.weatherhud.networking.packets.WeatherDataS2CPacket;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WeatherHud implements ModInitializer {
	public static int timer = 20;
	public static final String MOD_ID = "weatherhud";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ServerTickEvents.START_SERVER_TICK.register(new PlayerTickHandler());
		PayloadTypeRegistry.clientboundPlay().register(WeatherDataS2CPacket.TYPE, WeatherDataS2CPacket.CODEC);
	}
}
