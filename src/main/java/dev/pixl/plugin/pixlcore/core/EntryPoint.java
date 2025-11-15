package dev.pixl.plugin.pixlcore.core;

import dev.pixl.plugin.pixlcore.commands.DiscordCommand;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public final class EntryPoint extends JavaPlugin {

    private static EntryPoint instance;

    public Config config;

    @Override
    public void onEnable()
    {
        instance = this;

        saveDefaultConfig();

        config = new Config(this);
        config.load();

        getLifecycleManager().registerEventHandler(
                LifecycleEvents.COMMANDS,
                event -> {
                    Commands registrar = event.registrar();

                    new DiscordCommand().Register(registrar);
                }
        );
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public void loadConfig()
    {
        FileConfiguration config = getConfig();
        config.options().copyDefaults(true);
        saveConfig();
    }

    public static EntryPoint get()
    {
        return instance;
    }
}
