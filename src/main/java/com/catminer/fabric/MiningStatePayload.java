package com.catminer.fabric;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import java.util.UUID;

@SuppressWarnings("null")
public record MiningStatePayload(UUID playerId, boolean mining) implements CustomPacketPayload {
	public static final Type<MiningStatePayload> TYPE = new Type<>(CatMinerFabric.id("mining_state"));
	public static final StreamCodec<RegistryFriendlyByteBuf, MiningStatePayload> STREAM_CODEC = StreamCodec.of(
			(buffer, payload) -> {
				buffer.writeUUID(payload.playerId());
				buffer.writeBoolean(payload.mining());
			},
			buffer -> new MiningStatePayload(buffer.readUUID(), buffer.readBoolean())
	);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}