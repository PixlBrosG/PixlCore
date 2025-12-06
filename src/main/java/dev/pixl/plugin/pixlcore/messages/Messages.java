package dev.pixl.plugin.pixlcore.messages;

import dev.pixl.plugin.pixlcore.utils.TimeUtils;
import lombok.NonNull;
import lombok.experimental.UtilityClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;

@UtilityClass
public final class Messages
{
	@FunctionalInterface
	public interface MsgBuilder1<A> { Component build(@NonNull A input); }

	@FunctionalInterface
	public interface MsgBuilder2<A, B> { Component build(@NonNull A input1, @NonNull B input2); }

	@FunctionalInterface
	public interface MsgBuilder3<A, B, C> { Component build(@NonNull A input1, @NonNull B input2, @NonNull C input3); }

	@FunctionalInterface
	public interface MsgBuilder4<A, B, C, D> { Component build(@NonNull A input1, @NonNull B input2, @NonNull C input3, @NonNull D input4); }

	public static final MsgBuilder2<String, Long> YOU_HAVE_BEEN_MUTED = (reason, expiresAt) ->
	{
		if (expiresAt == -1)
			return Txt.red("You have been permanently muted for ").append(Txt.white(reason));

		String duration = TimeUtils.formatDuration(expiresAt - System.currentTimeMillis());

		return Txt.red("You have been temporarily muted for ").append(Txt.white(reason)).appendNewline()
			.append(Txt.gray("Duration: ")).append(Txt.white(duration));
	};

	public static final MsgBuilder2<String, Long> YOU_ARE_MUTED = (reason, expiresAt) ->
	{
		if (expiresAt == -1)
			return Txt.red("You are permanently muted for ").append(Txt.white(reason));

		String duration = TimeUtils.formatUntil(expiresAt);

		return Txt.red("You are temporarily muted for ").append(Txt.white(reason)).appendNewline()
			.append(Txt.gray("Expires in: ")).append(Txt.white(duration));
	};

	public static final MsgBuilder1<String> MUTED_PLAYER = playerName -> Txt.green("Muted ")
		.append(Txt.yellow(playerName)).append(Txt.green("."));

	public static final MsgBuilder1<String> PLAYER_MUTED = playerName -> Txt.yellow(playerName).append(Txt.red(" has been muted."));

	public static final MsgBuilder1<String> PLAYER_NO_LONGER_MUTED = playerName -> Txt.yellow(playerName).append(Txt.green(" is no longer muted."));

	public static final Component UNMUTED = Txt.green("You have been unmuted!");

	public static final Component MUTE_EXPIRED = Txt.green("Your mute has expired!");

	public static final MsgBuilder1<String> UNMUTED_PLAYER = playerName -> Txt.green("Unmuted ")
		.append(Txt.yellow(playerName)).append(Txt.green("."));

	public static final Component INVALID_DURATION = Txt.red("Invalid duration.");

	public static final MsgBuilder1<String> DISCORD = url -> Txt.green("Join our Discord!")
		.clickEvent(ClickEvent.openUrl(url));

	public static final Component NO_HELD_ITEM = Txt.red("You're not holding anything.");

	public static final Component ITEM_RENAMED = Txt.green("Item renamed!");

	public static final Component NO_RULES = Txt.red("There are currently no defined rules on this server");

	public static final Component DURATION_PERMANENT = Txt.gray("Duration: ").append(Txt.red("Permanent"));
}
