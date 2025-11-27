package dev.pixl.plugin.pixlcore.commands.moderation;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.pixl.plugin.pixlcore.core.Permissions;
import dev.pixl.plugin.pixlcore.messages.Messages;
import dev.pixl.plugin.pixlcore.moderation.ModerationService;
import dev.pixl.plugin.pixlcore.utils.TimeParser;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.argument.ArgumentTypes;
import io.papermc.paper.command.brigadier.argument.resolvers.selector.PlayerSelectorArgumentResolver;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Collections;

public class MuteCommand
{
	public static void register(Commands commands)
	{
		commands.register(
			Commands.literal("mute")
				.requires(src -> src.getSender().hasPermission(Permissions.Moderation.MUTE))
				.then(Commands.argument("player", ArgumentTypes.player())
					.then(Commands.argument("duration", StringArgumentType.string())
						.then(Commands.argument("reason", StringArgumentType.greedyString())
							.executes(MuteCommand::executeMute)
						)
					)
				).build(),
			"Mute player",
			Collections.emptyList()
		);
	}

	private static int executeMute(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException
	{
		final PlayerSelectorArgumentResolver targetResolver = ctx.getArgument("player", PlayerSelectorArgumentResolver.class);
		final Player target = targetResolver.resolve(ctx.getSource()).getFirst();

		final String durationStr = ctx.getArgument("duration", String.class);
		final String reason = ctx.getArgument("reason", String.class);
		final CommandSender sender = ctx.getSource().getSender();

		long durationSeconds = TimeParser.parse(durationStr);
		if (durationSeconds == -2) {
			sender.sendMessage(Messages.INVALID_DURATION);
			return 0;
		}

		ModerationService.get().mutes().mute(
			target.getUniqueId(),
			sender.getName(),
			reason,
			durationSeconds,
			false
		);

		sender.sendMessage(MiniMessage.miniMessage().deserialize("<green>Muted <yellow>" + target.getName() + "<green>."));
		return 1;
	}
}
