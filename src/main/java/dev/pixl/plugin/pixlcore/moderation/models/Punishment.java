package dev.pixl.plugin.pixlcore.moderation.models;

import org.bukkit.configuration.ConfigurationSection;
import java.util.UUID;

public sealed interface Punishment
	permits MutePunishment, BanPunishment, WarnPunishment
{

	UUID id();
	UUID target();
	String actor();
	String reason();
	long createdAt();
	long expiresAt();
	boolean silent();

	PunishmentType type();

	void serialize(ConfigurationSection section);

	static Punishment deserialize(ConfigurationSection section)
	{
		PunishmentType type = PunishmentType.valueOf(section.getString("type"));

		return switch (type)
		{
			case MUTE -> new MutePunishment(
				UUID.fromString(section.getString("id")),
				UUID.fromString(section.getString("target")),
				section.getString("actor"),
				section.getString("reason"),
				section.getLong("created"),
				section.getLong("expires"),
				section.getBoolean("silent")
			);
			case BAN -> new BanPunishment(
				UUID.fromString(section.getString("id")),
				UUID.fromString(section.getString("target")),
				section.getString("actor"),
				section.getString("reason"),
				section.getLong("created"),
				section.getLong("expires"),
				section.getBoolean("silent")
			);
			case WARN -> new WarnPunishment(
				UUID.fromString(section.getString("id")),
				UUID.fromString(section.getString("target")),
				section.getString("actor"),
				section.getString("reason"),
				section.getLong("created"),
				section.getBoolean("silent")
			);
		};
	}

}
