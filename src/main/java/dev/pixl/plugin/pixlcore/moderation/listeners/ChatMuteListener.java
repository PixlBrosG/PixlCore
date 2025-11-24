package dev.pixl.plugin.pixlcore.moderation.listeners;

import dev.pixl.plugin.pixlcore.moderation.ModerationService;
import dev.pixl.plugin.pixlcore.moderation.handlers.MuteHandler;
import dev.pixl.plugin.pixlcore.moderation.models.Punishment;
import dev.pixl.plugin.pixlcore.utils.TimeUtils;
import io.papermc.paper.event.player.AsyncChatEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.UUID;

public class ChatMuteListener implements Listener
{
	@EventHandler(ignoreCancelled = true)
	public void onChat(AsyncChatEvent e)
	{
		UUID uuid = e.getPlayer().getUniqueId();

		MuteHandler muteHandler = ModerationService.get().mutes();

		if (!muteHandler.isMuted(uuid))
			return;

		Punishment p = muteHandler.getMute(uuid);

		// Block the message
		e.setCancelled(true);

		// Notify player
		e.getPlayer().sendMessage("§cYou are muted.");
		e.getPlayer().sendMessage("§7Reason: §f" + p.reason());

		if (p.expiresAt() != -1) {
			String duration = TimeUtils.formatUntil(p.expiresAt());
			e.getPlayer().sendMessage("§7Expires in §f" + duration);
		} else {
			e.getPlayer().sendMessage("§7Duration: §cPermanent");
		}
	}
}
