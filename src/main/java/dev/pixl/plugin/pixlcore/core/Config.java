package dev.pixl.plugin.pixlcore.core;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class Config
{
	private final JavaPlugin plugin;

	// Configs
	public String discordInviteId;
	public String discordInviteUrl;
	public List<String> rules;

	public Config(JavaPlugin plugin)
	{
		this.plugin = plugin;
	}

	public void load()
	{
		plugin.reloadConfig();

		discordInviteId = plugin.getConfig().getString("discord", "defaultInvite");
		discordInviteUrl = "https://discord.gg/" + discordInviteId;
		rules = plugin.getConfig().getStringList("rules");
	}
}
