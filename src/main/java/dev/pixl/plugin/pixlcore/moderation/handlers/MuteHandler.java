package dev.pixl.plugin.pixlcore.moderation.handlers;

import dev.pixl.plugin.pixlcore.core.Permissions;
import dev.pixl.plugin.pixlcore.messages.Messages;
import dev.pixl.plugin.pixlcore.moderation.ModerationService;
import dev.pixl.plugin.pixlcore.moderation.models.MutePunishment;
import dev.pixl.plugin.pixlcore.moderation.models.Punishment;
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
		if (player != null)
			player.sendMessage(Messages.YOU_HAVE_BEEN_MUTED.build(p.reason(), p.expiresAt()));

		if (!p.silent())
			Bukkit.broadcast(Messages.PLAYER_MUTED.build(getName(target)), Permissions.STAFF);
	}

	private void notifyUnmuted(UUID target, String actor)
	{
		Player player = Bukkit.getPlayer(target);
		if (player != null)
			player.sendMessage(Messages.UNMUTED);

		Bukkit.broadcast(Messages.PLAYER_NO_LONGER_MUTED.build(getName(target)), Permissions.STAFF);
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
