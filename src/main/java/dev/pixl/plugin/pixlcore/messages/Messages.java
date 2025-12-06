package dev.pixl.plugin.pixlcore.messages;

import lombok.experimental.UtilityClass;
import net.kyori.adventure.text.Component;

@UtilityClass
public final class Messages
{
	public static final Component MUTED = Txt.red("You have been muted!");
	public static final Component YOU_ARE_MUTED = Txt.red("You are muted!");
	public static final Component UNMUTED = Txt.green("You have been unmuted!");
	public static final Component MUTE_EXPIRED = Txt.green("Your mute has expired!");

	public static final Component INVALID_DURATION = Txt.red("Invalid duration.");

	// TODO: Add URL as parameter for builder
	public static final Component DISCORD = Txt.green("Join our Discord!");

	public static final Component NO_HELD_ITEM = Txt.red("You're not holding anything.");
	public static final Component ITEM_RENAMED = Txt.green("Item renamed!");

	public static final Component NO_RULES = Txt.red("There are currently no defined rules on this server");

	public static final Component DURATION_PERMANENT = Txt.gray("Duration: ").append(Txt.red("Permanent"));
}
