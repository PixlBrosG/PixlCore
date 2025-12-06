package dev.pixl.plugin.pixlcore.moderation.listeners;

import dev.pixl.plugin.pixlcore.core.EntryPoint;
import dev.pixl.plugin.pixlcore.messages.Messages;
import dev.pixl.plugin.pixlcore.messages.Txt;
import dev.pixl.plugin.pixlcore.moderation.ModerationService;
import dev.pixl.plugin.pixlcore.moderation.models.Punishment;
import dev.pixl.plugin.pixlcore.utils.CommandUtils;
import dev.pixl.plugin.pixlcore.utils.TimeUtils;
import io.papermc.paper.event.player.AsyncChatEvent;
import lombok.NonNull;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import java.util.UUID;

public class ChatMuteListener implements Listener
{
	@EventHandler(ignoreCancelled = true)
	public void onChat(AsyncChatEvent e)
	{
		UUID uuid = e.getPlayer().getUniqueId();

		Punishment p = ModerationService.get().mutes().getMute(uuid);
		if (p == null) return;

		e.setCancelled(true);
		sendMutedMessage(e.getPlayer(), p);
	}

	@EventHandler(ignoreCancelled = true)
	public void onCommandPreprocess(PlayerCommandPreprocessEvent e)
	{
		UUID uuid = e.getPlayer().getUniqueId();

		Punishment p = ModerationService.get().mutes().getMute(uuid);
		if (p == null) return;

		String cmd = CommandUtils.extractBaseCommand(e.getMessage());

		if (EntryPoint.get().config.getBlockedMutedCommands().contains(cmd))
		{
			e.setCancelled(true);
			sendMutedMessage(e.getPlayer(), p);
		}
	}

	private void sendMutedMessage(@NonNull Player player, @NonNull Punishment punishment)
	{
		// TODO: make it e.g. "You are permanently muted for ..." or "You are temporarily muted for ...\nExpires in: ..."

		Component durationComponent = Messages.DURATION_PERMANENT;
		if (punishment.expiresAt() != -1)
		{
			String duration = TimeUtils.formatUntil(punishment.expiresAt());
			durationComponent = Txt.gray("Expires in: ").append(Txt.white(duration));
		}

		player.sendMessage(Messages.YOU_ARE_MUTED.appendNewline()
			.append(Txt.gray("Reason: ")).append(Txt.white(punishment.reason()))
			.appendNewline().append(durationComponent));

	}

}
