package dev.pixl.plugin.pixlcore.core;

import dev.pixl.plugin.pixlcore.commands.DiscordCommand;
import dev.pixl.plugin.pixlcore.commands.RenameCommand;
import dev.pixl.plugin.pixlcore.commands.RulesCommand;
import dev.pixl.plugin.pixlcore.commands.moderation.MuteCommand;
import dev.pixl.plugin.pixlcore.commands.moderation.UnmuteCommand;
import dev.pixl.plugin.pixlcore.moderation.ModerationService;
import dev.pixl.plugin.pixlcore.moderation.listeners.ChatMuteListener;
import dev.pixl.plugin.pixlcore.persistence.StorageProvider;
import dev.pixl.plugin.pixlcore.persistence.YamlStorageProvider;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public final class EntryPoint extends JavaPlugin {

	private static EntryPoint instance;

	public Config config;
	private StorageProvider storage;
	private ModerationService moderationService;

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

					// General
					DiscordCommand.register(registrar);
					RenameCommand.register(registrar);
					RulesCommand.register(registrar);

					// Moderation
					MuteCommand.register(registrar);
					UnmuteCommand.register(registrar);
				}
		);

		// TODO: Add more providers
		storage = new YamlStorageProvider(getDataFolder());
		storage.initialize();

		moderationService = new ModerationService(storage);

		// Register event listeners
		getServer().getPluginManager().registerEvents(new ChatMuteListener(), this);
	}

	@Override
	public void onDisable()
	{
		storage.shutdown();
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
