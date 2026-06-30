package net.rober.weatherhud.networking.packets;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.rober.weatherhud.WeatherHud;

public record WeatherDataS2CPacket(int rainCounter, int thunderCounter, boolean raining, boolean thundering) implements CustomPacketPayload {

	public static final Identifier WEATHER_DATA_ID = Identifier.fromNamespaceAndPath(WeatherHud.MOD_ID, "weather_data");

	public static final CustomPacketPayload.Type<WeatherDataS2CPacket> TYPE = new CustomPacketPayload.Type<>(WEATHER_DATA_ID);

	public static final StreamCodec<RegistryFriendlyByteBuf, WeatherDataS2CPacket> CODEC = StreamCodec.composite(
			ByteBufCodecs.INT, WeatherDataS2CPacket::rainCounter,
			ByteBufCodecs.INT, WeatherDataS2CPacket::thunderCounter,
			ByteBufCodecs.BOOL, WeatherDataS2CPacket::raining,
			ByteBufCodecs.BOOL, WeatherDataS2CPacket::thundering,
			WeatherDataS2CPacket::new
	);

	public static int SrainCounter;
	public static int SthunderCounter;
	public static boolean Sraining;
	public static boolean Sthundering;

	public static void receive(WeatherDataS2CPacket payload) {
		SrainCounter = payload.rainCounter();
		SthunderCounter = payload.thunderCounter();
		Sraining = payload.raining();
		Sthundering = payload.thundering();
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
