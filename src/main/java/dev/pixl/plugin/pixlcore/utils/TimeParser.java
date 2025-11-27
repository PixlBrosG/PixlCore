package dev.pixl.plugin.pixlcore.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TimeParser
{
	// Matches segments like "1h", "30m", "20s", "2d" etc.
	private static final Pattern TIME_PATTERN =
		Pattern.compile("(\\d+)\\s*(y|yr|year|mo|mth|mon|d|day|h|hr|m|min|s|sec|w|wk)", Pattern.CASE_INSENSITIVE);

	/**
	 * Parses a duration string like:
	 *  10m, 1h30m, 2d, 1w2d5h, perm, permanent, forever
	 *
	 * @return seconds
	 *         -1 = permanent
	 *         -2 = invalid
	 */
	public static long parse(String input)
	{
		if (input == null || input.isBlank())
			return -2;

		input = input.trim().toLowerCase();

		// Permanent keywords
		if (input.equals("perm") ||
			input.equals("permanent") ||
			input.equals("forever") ||
			input.equals("infinite") ||
			input.equals("inf"))
			return -1;

		long totalSeconds = 0;
		Matcher matcher = TIME_PATTERN.matcher(input);

		boolean foundAny = false;

		while (matcher.find())
		{
			foundAny = true;

			long value = Long.parseLong(matcher.group(1));
			String unit = matcher.group(2).toLowerCase();

			switch (unit)
			{
				case "y", "yr", "year" -> totalSeconds += value * 31557600L; // 365.25 days
				case "mo", "mth", "mon" -> totalSeconds += value * 2592000L; // 30 days
				case "w", "wk" -> totalSeconds += value * 604800L;
				case "d", "day" -> totalSeconds += value * 86400L;
				case "h", "hr" -> totalSeconds += value * 3600L;
				case "m", "min" -> totalSeconds += value * 60L;
				case "s", "sec" -> totalSeconds += value;
			}
		}

		return foundAny ? totalSeconds : -2;
	}
}
