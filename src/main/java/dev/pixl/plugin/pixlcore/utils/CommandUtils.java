package dev.pixl.plugin.pixlcore.utils;

import lombok.NonNull;

import java.util.Locale;

public final class CommandUtils
{
	/**
	 * Removes slash and namespace if present, along with parameters,
	 * then converts to lower case.
	 *
	 * @param message Command, e.g. "/minecraft:TP ~ ~1 ~"
	 * @return Extracted base command
	 */
	@NonNull
	public static String extractBaseCommand(@NonNull String message)
	{
		if (message.isEmpty())
			return "";

		message = message.trim();
		int len = message.length();

		// Remove leading slash if present
		if (len > 0 && message.charAt(0) == '/')
			message = message.substring(1);

		// Determine the end of the command (first space)
		int firstSpace = message.indexOf(' ');
		String cmd = (firstSpace == -1)
			? message
			: message.substring(0, firstSpace);

		// Strip namespace
		int colon = cmd.indexOf(':');
		if (colon != -1)
			cmd = cmd.substring(colon + 1);

		return cmd.toLowerCase(Locale.ROOT);
	}
}
