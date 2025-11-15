package dev.pixl.plugin.pixlcore.core;

import org.bukkit.plugin.java.JavaPlugin;

public class Config
{
    private final JavaPlugin plugin;

    // Configs
    public String discordInvite;

    public Config(JavaPlugin plugin)
    {
        this.plugin = plugin;
    }

    public void load()
    {
        plugin.reloadConfig();
        discordInvite = plugin.getConfig().getString("discord", "defaultInvite");
    }
}
