package dev.pixl.plugin.pixlcore.persistence;

import dev.pixl.plugin.pixlcore.moderation.models.Punishment;
import dev.pixl.plugin.pixlcore.moderation.models.PunishmentType;
import dev.pixl.plugin.pixlcore.player.PlayerData;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

public class YamlStorageProvider implements StorageProvider
{
	private final File dataFolder;

	// Files
	private File punishmentsFile;
	private File playersFile;
	private File miscFile;

	// Configs
	private YamlConfiguration punishmentsCfg;
	private YamlConfiguration playersCfg;
	private YamlConfiguration miscCfg;

	public YamlStorageProvider(File dataFolder)
	{
		this.dataFolder = new File(dataFolder, "data");
	}

	@Override
	public void initialize()
	{
		if (!dataFolder.exists())
			dataFolder.mkdirs();

		punishmentsFile = new File(dataFolder, "punishments.yml");
		playersFile     = new File(dataFolder, "players.yml");
		miscFile        = new File(dataFolder, "misc.yml");

		punishmentsCfg  = YamlConfiguration.loadConfiguration(punishmentsFile);
		playersCfg      = YamlConfiguration.loadConfiguration(playersFile);
		miscCfg         = YamlConfiguration.loadConfiguration(miscFile);
	}

	@Override
	public void shutdown()
	{
		saveYaml(punishmentsCfg, punishmentsFile);
		saveYaml(playersCfg, playersFile);
		saveYaml(miscCfg, miscFile);
	}

	private void saveYaml(YamlConfiguration cfg, File file)
	{
		try { cfg.save(file); }
		catch (IOException e) { e.printStackTrace(); }
	}

	// ======================================================
	//                      PUNISHMENTS
	// ======================================================

	@Override
	public List<Punishment> loadPunishments()
	{
		ConfigurationSection section = punishmentsCfg.getConfigurationSection("list");
		if (section == null) return new ArrayList<>();

		List<Punishment> list = new ArrayList<>();

		for (String key : section.getKeys(false))
		{
			ConfigurationSection pSection = section.getConfigurationSection(key);
			if (pSection == null) continue;

			Punishment p = Punishment.deserialize(pSection);
			if (p != null)
				list.add(p);
		}

		return list;
	}

	@Override
	public void savePunishment(Punishment punishment)
	{
		String key = punishment.id().toString();
		ConfigurationSection section = punishmentsCfg.createSection("list." + key);

		punishment.serialize(section);
		saveYaml(punishmentsCfg, punishmentsFile);
	}

	@Override
	public void removePunishment(Punishment punishment)
	{
		punishmentsCfg.set("list." + punishment.id().toString(), null);
		saveYaml(punishmentsCfg, punishmentsFile);
	}

	@Override
	public void removePunishmentsOfType(UUID uuid, PunishmentType type)
	{
		ConfigurationSection section = punishmentsCfg.getConfigurationSection("list");
		if (section == null) return;

		for (String key : new HashSet<>(section.getKeys(false)))
		{
			ConfigurationSection pSection = section.getConfigurationSection(key);
			if (pSection == null) continue;

			UUID target = UUID.fromString(pSection.getString("target"));
			PunishmentType t = PunishmentType.valueOf(pSection.getString("type"));

			if (target.equals(uuid) && t == type)
				section.set(key, null);
		}

		saveYaml(punishmentsCfg, punishmentsFile);
	}

	// ======================================================
	//                      PLAYER DATA
	// ======================================================

	@Override
	public PlayerData loadPlayerData(UUID uuid)
	{
		ConfigurationSection section = playersCfg.getConfigurationSection(uuid.toString());

		if (section == null)
			return new PlayerData(uuid); // New player

		return PlayerData.deserialize(section);
	}

	@Override
	public void savePlayerData(PlayerData data)
	{
		ConfigurationSection section = playersCfg.createSection(data.uuid().toString());

		data.serialize(section);
		saveYaml(playersCfg, playersFile);
	}

	// ======================================================
	//                      GENERIC SECTIONS
	// ======================================================

	@Override
	public ConfigurationSection getSection(String key)
	{
		ConfigurationSection section = miscCfg.getConfigurationSection(key);
		return section == null ? miscCfg.createSection(key) : section;
	}

	@Override
	public void saveSection(String key, ConfigurationSection section)
	{
		miscCfg.set(key, section);
		saveYaml(miscCfg, miscFile);
	}
}
