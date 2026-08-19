package com.example.gravityminigame;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v1.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

/**
 * Ajoute par-dessus GravityChanger (Gaider10) un changement de gravite
 * automatique, a intervalle regulier, pour en faire un minijeu.
 *
 * Commandes ajoutees :
 *   /gravitygame start            -> demarre avec l'intervalle courant (60s par defaut)
 *   /gravitygame start <secondes> -> demarre avec un intervalle personnalise
 *   /gravitygame stop             -> arrete la partie
 *
 * NOTE: les signatures exactes de certaines classes de l'API Fabric/Minecraft
 * (par ex. CommandRegistrationCallback, PlayerManager#broadcast) varient
 * legerement d'une version de Minecraft/mappings a l'autre. Ce fichier n'a
 * pas pu etre compile dans l'environnement ou il a ete genere (pas d'acces
 * reseau aux depots Minecraft/Fabric). Si IntelliJ signale une erreur sur
 * un import ou un appel, utilisez l'auto-completion / "Quick Fix" d'IntelliJ
 * pour retrouver la bonne methode dans votre version des mappings Yarn.
 */
public class GravityMinigameMod implements ModInitializer {
	private static boolean running = false;
	private static int intervalTicks = 20 * 60; // 60 secondes par defaut
	private static int timer = 0;

	@Override
	public void onInitialize() {
		CommandRegistrationCallback.EVENT.register((dispatcher, dedicated) -> dispatcher.register(
			CommandManager.literal("gravitygame")
				.then(CommandManager.literal("start")
					.executes(ctx -> {
						start(ctx.getSource().getServer(), intervalTicks / 20);
						return 1;
					})
					.then(CommandManager.argument("secondes", IntegerArgumentType.integer(1))
						.executes(ctx -> {
							int secondes = IntegerArgumentType.getInteger(ctx, "secondes");
							start(ctx.getSource().getServer(), secondes);
							return 1;
						})))
				.then(CommandManager.literal("stop")
					.executes(ctx -> {
						stop(ctx.getSource().getServer());
						return 1;
					}))
		));

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			if (!running) {
				return;
			}
			timer--;
			if (timer <= 0) {
				changeGravity(server);
				timer = intervalTicks;
			}
		});
	}

	private static void start(MinecraftServer server, int secondes) {
		intervalTicks = secondes * 20;
		timer = intervalTicks;
		running = true;
		broadcast(server, "[GravityGame] La partie commence ! Changement toutes les "
			+ secondes + " secondes.", Formatting.GOLD);
	}

	private static void stop(MinecraftServer server) {
		running = false;
		broadcast(server, "[GravityGame] Partie arretee.", Formatting.RED);
	}

	private static void changeGravity(MinecraftServer server) {
		// Reutilise la commande "gravity randomise" deja fournie par GravityChanger
		// plutot que d'appeler directement son API interne, pour rester compatible
		// meme si les signatures de l'API changent d'une version a l'autre.
		server.getCommandManager().executeWithPrefix(server.getCommandSource(), "gravity randomise @a");
		broadcast(server, "La gravite change !", Formatting.AQUA);
	}

	private static void broadcast(MinecraftServer server, String message, Formatting color) {
		server.getPlayerManager().broadcast(Text.literal(message).formatted(color), false);
	}
}
