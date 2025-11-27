package dev.pixl.plugin.pixlcore.moderation.models;

import org.bukkit.configuration.ConfigurationSection;

import java.util.UUID;

public record MutePunishment(
	UUID id,
	UUID target,
	String actor,
	String reason,
	long createdAt,
	long expiresAt,
	boolean silent
) implements Punishment
{
	@Override
	public PunishmentType type()
	{
		return PunishmentType.MUTE;
	}

	public static MutePunishment create(
		UUID target,
		String actor,
		String reason,
		long createdAt,
		long expiresAt,
		boolean silent
	)
	{
		return new MutePunishment(
			UUID.randomUUID(), target, actor, reason, createdAt, expiresAt, silent
		);
	}

	@Override
	public void serialize(ConfigurationSection section)
	{
		section.set("id", id.toString());
		section.set("type", "MUTE");
		section.set("target", target.toString());
		section.set("actor", actor);
		section.set("reason", reason);
		section.set("created", createdAt);
		section.set("expires", expiresAt);
		section.set("silent", silent);
	}
}
