package dev.pixl.plugin.pixlcore.moderation;

import dev.pixl.plugin.pixlcore.moderation.handlers.MuteHandler;
import dev.pixl.plugin.pixlcore.moderation.models.Punishment;
import dev.pixl.plugin.pixlcore.moderation.models.PunishmentType;
import dev.pixl.plugin.pixlcore.moderation.scheduler.ExpiryScheduler;
import dev.pixl.plugin.pixlcore.persistence.StorageProvider;

import java.util.List;

public class ModerationService
{
	private final StorageProvider storage;

	private final MuteHandler muteHandler;
	// TODO: banHandler, warnHandler, noteHandler

	private final ExpiryScheduler scheduler;

	private static ModerationService instance;

	public static ModerationService get() { return instance; }

	public ModerationService(StorageProvider storage)
	{
		instance = this;
		this.storage = storage;

		// Load punishments
		List<Punishment> all = storage.loadPunishments();

		// Instantiate handlers
		muteHandler = new MuteHandler(this, filter(all, PunishmentType.MUTE));
		// TODO: banHandler, warnHandler, noteHandler

		// Start scheduler
		scheduler = new ExpiryScheduler(this);
		scheduler.start();
	}

	// Utility filter for punishment type
	private List<Punishment> filter(List<Punishment> list, PunishmentType type)
	{
		return list.stream()
			.filter(p -> p.type() == type)
			.toList();
	}

	public void shutdown()
	{
		scheduler.stop();
	}

	// =======================================
	// ACCESSORS
	// =======================================

	public StorageProvider storage()
	{
		return storage;
	}

	public MuteHandler mutes()
	{
		return muteHandler;
	}

	// TODO: banHandler, warnHandler, noteHandler

	// =======================================
	// EXPIRATION API (called by scheduler)
	// =======================================

	public void expirePunishment(Punishment punishment)
	{
		switch (punishment.type())
		{
			case MUTE -> muteHandler.expire(punishment);
			// TODO: banHandler, warnHandler, noteHandler
		}
	}
}
