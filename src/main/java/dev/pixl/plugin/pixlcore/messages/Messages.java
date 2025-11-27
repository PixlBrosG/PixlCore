package dev.pixl.plugin.pixlcore.messages;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

public final class Messages
{
	private static final MiniMessage mm = MiniMessage.miniMessage();

	public static final Component MUTED = mm.deserialize("<red>You have been muted!");
	public static final Component UNMUTED = mm.deserialize("<green>You have been unmuted!");
	public static final Component MUTE_EXPIRED = mm.deserialize("<green>Your mute has expired.");
	public static final Component YOU_ARE_MUTED = mm.deserialize("<red>You are muted.");

	public static final Component INVALID_DURATION = mm.deserialize("<red>Invalid duration.");

	// TODO: Add URL as parameter for builder
	public static final Component DISCORD = mm.deserialize("<green>Join our Discord!");

	public static final Component NO_HELD_ITEM = mm.deserialize("<red>You're not holding anything.");
	public static final Component ITEM_RENAMED = mm.deserialize("<green>Item renamed!");

	public static final Component NO_RULES = mm.deserialize("<red>There are currently no defined rules on this server");

	public static final Component DURATION_PERMANENT = mm.deserialize("<gray>Duration: <red>Permanent");

	private Messages() {}
}
