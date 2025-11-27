package dev.pixl.plugin.pixlcore.moderation.handlers;

import dev.pixl.plugin.pixlcore.core.Permissions;
import dev.pixl.plugin.pixlcore.messages.Messages;
import dev.pixl.plugin.pixlcore.moderation.ModerationService;
import dev.pixl.plugin.pixlcore.moderation.models.MutePunishment;
import dev.pixl.plugin.pixlcore.moderation.models.Punishment;
import dev.pixl.plugin.pixlcore.utils.TimeUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class MuteHandler
{
	private final ModerationService service;
	private final Map<UUID, Punishment> activeMutes = new HashMap<>();

	public MuteHandler(ModerationService service, List<Punishment> initialMutes)
	{
		this.service = service;

		// Restore active mutes
		for (Punishment p : initialMutes)
			activeMutes.put(p.target(), p);
	}

	public Punishment mute(UUID target, String actor, String reason,
						   long durationSeconds, boolean silent)
	{
		long now = System.currentTimeMillis();
		long expires = durationSeconds < 0 ? -1 : now + durationSeconds * 1000;

		// Overwrite existing mute
		if (activeMutes.containsKey(target))
			unmute(target, "override");

		Punishment p = MutePunishment.create(
			target,
			actor,
			reason,
			now,
			expires,
			silent
		);

		activeMutes.put(target, p);
		service.storage().savePunishment(p);

		notifyMuted(target, p);

		return p;
	}

	public void unmute(UUID target, String actor)
	{
		Punishment old = activeMutes.remove(target);

		if (old == null) return;

		service.storage().removePunishment(old);

		notifyUnmuted(target, actor);
	}

	public void expire(Punishment p)
	{
		UUID target = p.target();

		if (!activeMutes.containsKey(target)) return;

		activeMutes.remove(target);
		service.storage().removePunishment(p);

		notifyExpire(target);
	}

	public boolean isMuted(UUID uuid)
	{
		return activeMutes.containsKey(uuid);
	}

	public Punishment getMute(UUID uuid)
	{
		return activeMutes.get(uuid);
	}

	private void notifyMuted(UUID target, Punishment p)
	{
		Player player = Bukkit.getPlayer(target);

		String timeLeft = (p.expiresAt() == -1)
			? "<red>Permanent"
			: "<yellow>" + TimeUtils.formatDuration(p.expiresAt() - System.currentTimeMillis());

		if (player != null)
		{
			Component message = Messages.MUTED
				.append(Component.newline())
				.append(Component.text("Reason: ", NamedTextColor.GRAY))
				.append(Component.text(p.reason(), NamedTextColor.WHITE))
				.append(Component.newline())
				.append(Component.text("Duration: ", NamedTextColor.GRAY))
				.append(Component.text(timeLeft, NamedTextColor.WHITE));

			player.sendMessage(message);
		}

		if (!p.silent())
		{
			Component message = MiniMessage.miniMessage().deserialize("<yellow>" + getName(target) + " <red>has been muted.");
			Bukkit.broadcast(message, Permissions.STAFF);
		}
	}

	private void notifyUnmuted(UUID target, String actor)
	{
		Player player = Bukkit.getPlayer(target);
		if (player != null)
			player.sendMessage(Messages.UNMUTED);

		Bukkit.broadcast(MiniMessage.miniMessage().deserialize( "<yellow>" + getName(target) + " <green>is no longer muted."), Permissions.STAFF);
	}

	private void notifyExpire(UUID target)
	{
		Player player = Bukkit.getPlayer(target);
		if (player != null)
			player.sendMessage(Messages.MUTE_EXPIRED);
	}

	private String getName(UUID uuid)
	{
		Player p = Bukkit.getPlayer(uuid);
		return p != null ? p.getName() : uuid.toString();
	}
}
