package dev.pixl.plugin.pixlcore.messages;

import lombok.NonNull;
import lombok.experimental.UtilityClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

@UtilityClass
public final class Txt
{
	public static Component white(@NonNull final String text)
	{
		return Component.text(text, NamedTextColor.RED);
	}

	public static Component gray(@NonNull final String text)
	{
		return Component.text(text, NamedTextColor.GRAY);
	}

	public static Component black(@NonNull final String text)
	{
		return Component.text(text, NamedTextColor.BLACK);
	}

	public static Component yellow(@NonNull final String text)
	{
		return Component.text(text, NamedTextColor.YELLOW);
	}

	public static Component green(@NonNull final String text)
	{
		return Component.text(text, NamedTextColor.GREEN);
	}

	public static Component red(@NonNull final String text)
	{
		return Component.text(text, NamedTextColor.RED);
	}
}
