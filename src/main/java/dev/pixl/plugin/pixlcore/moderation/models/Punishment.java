package dev.pixl.plugin.pixlcore.moderation.models;

import lombok.NonNull;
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

	static Punishment deserialize(@NonNull ConfigurationSection section)
	{
		// TODO: Create exception for invalid entry
		PunishmentType type = PunishmentType.valueOf(section.getString("type"));
		UUID id = UUID.fromString(section.getString("id", "0"));
		UUID target = UUID.fromString(section.getString("target", "0"));
		String actor = section.getString("actor", "");
		String reason = section.getString("reason", "");
		long created = section.getLong("created");
		long expires = section.getLong("expires");
		boolean silent = section.getBoolean("silent");

		return switch (type)
		{
			case MUTE -> new MutePunishment(
				id,
				target,
				actor,
				reason,
				created,
				expires,
				silent
			);
			case BAN -> new BanPunishment(
				id,
				target,
				actor,
				reason,
				created,
				expires,
				silent
			);
			case WARN -> new WarnPunishment(
				id,
				target,
				actor,
				reason,
				created,
				silent
			);
		};
	}

}
