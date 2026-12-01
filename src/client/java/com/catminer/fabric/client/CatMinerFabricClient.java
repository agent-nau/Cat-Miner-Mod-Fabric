package com.catminer.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;

import com.catminer.fabric.MiningStatePayload;

import java.util.Set;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@SuppressWarnings("null")
public class CatMinerFabricClient implements ClientModInitializer {
	private static final Set<UUID> MINING_PLAYERS = ConcurrentHashMap.newKeySet();
	private static final Map<UUID, Long> MINING_STARTED_AT = new ConcurrentHashMap<>();
	private static UUID lastPlayerId;
	private static boolean lastMiningState;

	@Override
	public void onInitializeClient() {
		ClientPlayNetworking.registerGlobalReceiver(MiningStatePayload.TYPE, (payload, context) ->
				context.client().execute(() -> setMiningState(payload.playerId(), payload.mining())));
		ClientTickEvents.END_CLIENT_TICK.register(CatMinerFabricClient::updateMiningState);
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
			MINING_PLAYERS.clear();
			MINING_STARTED_AT.clear();
			lastPlayerId = null;
			lastMiningState = false;
		});
	}

	public static boolean isMining(UUID playerId) {
		return MINING_PLAYERS.contains(playerId);
	}

	public static long miningElapsedMillis(UUID playerId) {
		Long startedAt = MINING_STARTED_AT.get(playerId);
		return startedAt == null ? 0L : System.currentTimeMillis() - startedAt;
	}

	private static void setMiningState(UUID playerId, boolean mining) {
		if (mining) {
			if (MINING_PLAYERS.add(playerId)) {
				MINING_STARTED_AT.put(playerId, System.currentTimeMillis());
			}
		} else {
			MINING_PLAYERS.remove(playerId);
			MINING_STARTED_AT.remove(playerId);
		}
	}

	private static void updateMiningState(Minecraft client) {
		if (client.player == null || client.level == null) {
			lastPlayerId = null;
			lastMiningState = false;
			return;
		}
		UUID playerId = client.player.getUUID();
		boolean mining = client.mouseHandler.isMouseGrabbed() && client.options.keyAttack.isDown()
				&& client.hitResult instanceof BlockHitResult;
		if ((!playerId.equals(lastPlayerId) || mining != lastMiningState)
				&& ClientPlayNetworking.canSend(MiningStatePayload.TYPE)) {
			ClientPlayNetworking.send(new MiningStatePayload(playerId, mining));
			lastPlayerId = playerId;
			lastMiningState = mining;
		}
	}
}