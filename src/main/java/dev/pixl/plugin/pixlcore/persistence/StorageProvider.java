package dev.pixl.plugin.pixlcore.persistence;

import dev.pixl.plugin.pixlcore.moderation.models.Punishment;
import dev.pixl.plugin.pixlcore.moderation.models.PunishmentType;
import dev.pixl.plugin.pixlcore.player.PlayerData;
import org.bukkit.configuration.ConfigurationSection;

import java.util.List;
import java.util.UUID;

public interface StorageProvider
{
	void initialize();

	// Punishments
	List<Punishment> loadPunishments();
	void savePunishment(Punishment p);
	void removePunishment(Punishment p);
	void removePunishmentsOfType(UUID uuid, PunishmentType type);

	// Player data
	PlayerData loadPlayerData(UUID uuid);
	void savePlayerData(PlayerData data);

	// Generic sections for misc systems
	ConfigurationSection getSection(String key);
	void saveSection(String key, ConfigurationSection section);

	void shutdown();
}
