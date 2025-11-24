package dev.pixl.plugin.pixlcore.utils;

public class TimeUtils
{
	/**
	 * Format a duration in milliseconds into a readable string.
	 * <p>
	 * Examples:
	 *  - 3723000 ms -> "1h 2m 3s"
	 *  - 90000 ms   -> "1m 30s"
	 *  - 1000 ms    -> "1s"
	 */
	public static String formatDuration(long millis)
	{
		if (millis <= 0)
			return "0s";

		long totalSeconds = millis / 1000;

		long days    = totalSeconds / 86400;
		long hours   = (totalSeconds % 86400) / 3600;
		long minutes = (totalSeconds % 3600) / 60;
		long seconds = totalSeconds % 60;

		StringBuilder sb = new StringBuilder();

		if (days > 0)    sb.append(days).append("d ");
		if (hours > 0)   sb.append(hours).append("h ");
		if (minutes > 0) sb.append(minutes).append("m ");
		if (seconds > 0 && days == 0) sb.append(seconds).append("s ");

		String result = sb.toString().trim();
		return result.isEmpty() ? "0s" : result;
	}

	/**
	 * Format duration between now and a future timestamp.
	 */
	public static String formatUntil(long futureTimestamp)
	{
		long now = System.currentTimeMillis();
		long diff = futureTimestamp - now;

		if (futureTimestamp < 0)
			return "Permanent";

		if (diff <= 0)
			return "0s";

		return formatDuration(diff);
	}
}
