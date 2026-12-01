package com.catminer.fabric;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@SuppressWarnings("null")
public class CatMinerFabric implements ModInitializer {
	public static final String MOD_ID = "cat-miner-fabric";
	private static final Set<UUID> MINING_PLAYERS = ConcurrentHashMap.newKeySet();

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		PayloadTypeRegistry.serverboundPlay().register(MiningStatePayload.TYPE, MiningStatePayload.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(MiningStatePayload.TYPE, MiningStatePayload.STREAM_CODEC);
		ServerPlayNetworking.registerGlobalReceiver(MiningStatePayload.TYPE, (payload, context) -> {
			ServerPlayer player = context.player();
			MinecraftServer server = context.server();
			if (payload.playerId().equals(player.getUUID())) {
				server.execute(() -> setMiningState(player, payload.mining(), server));
			}
		});
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			for (UUID playerId : MINING_PLAYERS) {
				if (ServerPlayNetworking.canSend(handler.player, MiningStatePayload.TYPE)) {
					ServerPlayNetworking.send(handler.player, new MiningStatePayload(playerId, true));
				}
			}
		});
		ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
			UUID playerId = handler.player.getUUID();
			if (MINING_PLAYERS.remove(playerId)) {
				broadcast(server.getPlayerList().getPlayers(), new MiningStatePayload(playerId, false));
			}
		});
	}

	private static void setMiningState(ServerPlayer player, boolean mining, MinecraftServer server) {
		boolean changed = mining ? MINING_PLAYERS.add(player.getUUID()) : MINING_PLAYERS.remove(player.getUUID());
		if (changed) {
			broadcast(server.getPlayerList().getPlayers(), new MiningStatePayload(player.getUUID(), mining));
		}
	}

	private static void broadcast(Iterable<ServerPlayer> players, MiningStatePayload payload) {
		for (ServerPlayer player : players) {
			if (ServerPlayNetworking.canSend(player, MiningStatePayload.TYPE)) {
				ServerPlayNetworking.send(player, payload);
			}
		}
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
