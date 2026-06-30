package net.rober.weatherhud.networking;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.rober.weatherhud.networking.packets.WeatherDataS2CPacket;

public class ModMessages {
	public static void registerS2CPackets() {
		ClientPlayNetworking.registerGlobalReceiver(WeatherDataS2CPacket.TYPE, (payload, context) -> {
			context.client().execute(() -> {
				WeatherDataS2CPacket.receive(payload);
			});
		});
	}
}
