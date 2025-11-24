package dev.pixl.plugin.pixlcore.moderation.scheduler;

import dev.pixl.plugin.pixlcore.core.EntryPoint;
import dev.pixl.plugin.pixlcore.moderation.ModerationService;
import dev.pixl.plugin.pixlcore.moderation.models.Punishment;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.List;

public class ExpiryScheduler
{
	private final ModerationService service;
	private BukkitTask task;

	// Run every 5 seconds (TODO: make configurable)
	private final long intervalTicks = 20L * 5;

	public ExpiryScheduler(ModerationService service)
	{
		this.service = service;
	}

	public void start()
	{
		if (task != null) return;

		task = new BukkitRunnable()
		{
			@Override
			public void run()
			{
				checkExpirations();
			}
		}.runTaskTimerAsynchronously(
			EntryPoint.get(),
			intervalTicks,
			intervalTicks
		);
	}

	public void stop()
	{
		if (task != null)
		{
			task.cancel();
			task = null;
		}
	}

	private void checkExpirations()
	{
		long now = System.currentTimeMillis();

		// TODO: Maybe not reload them every 5 seconds
		List<Punishment> all = service.storage().loadPunishments();

		for (Punishment p : all)
		{
			if (p.expiresAt() == -1) continue; // Permanent
			if (p.expiresAt() <= now)
			{
				service.expirePunishment(p);
			}
		}
	}
}
