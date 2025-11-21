package dev.pixl.plugin.pixlcore.core;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class Config
{
	private final JavaPlugin plugin;

	// Configs
	public String discordInvite;
	public List<String> rules;

	public Config(JavaPlugin plugin)
	{
		this.plugin = plugin;
	}

	public void load()
	{
		plugin.reloadConfig();

		discordInvite = plugin.getConfig().getString("discord", "defaultInvite");
		rules = plugin.getConfig().getStringList("rules");
	}
}
