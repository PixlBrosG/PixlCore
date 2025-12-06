package dev.pixl.plugin.pixlcore.core;

import dev.pixl.plugin.pixlcore.utils.CommandUtils;
import lombok.Getter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class Config
{
	private final JavaPlugin plugin;

	// Configs
	@Getter
	private String discordInviteId;

	@Getter
	private String discordInviteUrl;

	@Getter
	private List<String> rules = List.of();

	@Getter
	private final Set<String> blockedMutedCommands = new HashSet<>();

	public Config(JavaPlugin plugin)
	{
		this.plugin = plugin;
	}

	public void load()
	{
		plugin.reloadConfig();

		FileConfiguration config = plugin.getConfig();

		discordInviteId = config.getString("discord", "defaultInvite");
		discordInviteUrl = "https://discord.gg/" + discordInviteId;
		rules = config.getStringList("rules");

		// Load blocked commands when muted
		blockedMutedCommands.clear();
		List<String> list = config.getStringList("blocked-commands-when-muted");
		for (String cmd : list)
			blockedMutedCommands.add(CommandUtils.extractBaseCommand(cmd));
	}
}
