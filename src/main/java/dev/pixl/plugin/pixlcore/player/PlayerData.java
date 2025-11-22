package dev.pixl.plugin.pixlcore.player;

import org.bukkit.configuration.ConfigurationSection;

import java.util.UUID;

public record PlayerData(
	UUID uuid
)
{
	public void serialize(ConfigurationSection section)
	{
		// TODO
	}

	public static PlayerData deserialize(ConfigurationSection section)
	{
		// TODO
		return new PlayerData(null);
	}
}
