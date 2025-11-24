package dev.pixl.plugin.pixlcore.moderation.models;

import org.bukkit.configuration.ConfigurationSection;

import java.util.UUID;

public record Punishment(
	UUID id,
	PunishmentType type,
	UUID target,
	String actor,
	String reason,
	long createdAt,
	long expiresAt,
	boolean silent
)
{
	public static Punishment create(PunishmentType type, UUID target, String actor,
							 String reason, long createdAt, long expiresAt, boolean silent)
	{
		return new Punishment(UUID.randomUUID(), type, target, actor,
			reason, createdAt, expiresAt, silent);
	}

	public void serialize(ConfigurationSection section)
	{
		section.set("id", id.toString());
		section.set("type", type.toString());
		section.set("target", target.toString());
		section.set("actor", actor);
		section.set("reason", reason);
		section.set("created", createdAt);
		section.set("expires", expiresAt);
		section.set("silent", silent);
	}

	public static Punishment deserialize(ConfigurationSection section)
	{
		return new Punishment(
			UUID.fromString(section.getString("id")),
			PunishmentType.valueOf(section.getString("type")),
			UUID.fromString(section.getString("target")),
			section.getString("actor"),
			section.getString("reason"),
			section.getLong("created"),
			section.getLong("expires"),
			section.getBoolean("silent")
		);
	}
}
