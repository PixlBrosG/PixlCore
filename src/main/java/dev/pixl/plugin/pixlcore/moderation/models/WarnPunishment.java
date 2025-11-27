package dev.pixl.plugin.pixlcore.moderation.models;

import org.bukkit.configuration.ConfigurationSection;

import java.util.UUID;

public record WarnPunishment(
	UUID id,
	UUID target,
	String actor,
	String reason,
	long createdAt,
	boolean silent
) implements Punishment
{

	@Override
	public long expiresAt()
	{
		return -1; // warnings never expire
	}

	@Override
	public PunishmentType type() {
		return PunishmentType.WARN;
	}

	public static WarnPunishment create(
		UUID target,
		String actor,
		String reason,
		long createdAt,
		boolean silent
	)
	{
		return new WarnPunishment(
			UUID.randomUUID(), target, actor, reason, createdAt, silent
		);
	}

	@Override
	public void serialize(ConfigurationSection section)
	{
		section.set("id", id.toString());
		section.set("type", "WARN");
		section.set("target", target.toString());
		section.set("actor", actor);
		section.set("reason", reason);
		section.set("created", createdAt);
		section.set("silent", silent);
	}
}
