package dev.pixl.plugin.pixlcore.moderation.listeners;

import dev.pixl.plugin.pixlcore.messages.Messages;
import dev.pixl.plugin.pixlcore.moderation.ModerationService;
import dev.pixl.plugin.pixlcore.moderation.handlers.MuteHandler;
import dev.pixl.plugin.pixlcore.moderation.models.Punishment;
import dev.pixl.plugin.pixlcore.utils.TimeUtils;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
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
		// TODO: make it e.g. "You are permanently muted for ..." or "You are temporarily muted for ...\nExpires in: ..."
		e.getPlayer().sendMessage(Messages.YOU_ARE_MUTED.append(Component.newline())
			.append(MiniMessage.miniMessage().deserialize("<gray>Reason: <white>" + p.reason())));

		if (p.expiresAt() != -1)
		{
			String duration = TimeUtils.formatUntil(p.expiresAt());
			e.getPlayer().sendMessage(MiniMessage.miniMessage().deserialize("<gray>Expires in <white>" + duration));
		}
		else
		{
			e.getPlayer().sendMessage(Messages.DURATION_PERMANENT);
		}
	}
}
