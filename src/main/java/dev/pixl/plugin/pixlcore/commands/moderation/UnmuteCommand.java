package dev.pixl.plugin.pixlcore.commands.moderation;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.pixl.plugin.pixlcore.core.Permissions;
import dev.pixl.plugin.pixlcore.moderation.ModerationService;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.argument.ArgumentTypes;
import io.papermc.paper.command.brigadier.argument.resolvers.selector.PlayerSelectorArgumentResolver;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Collections;

public class UnmuteCommand
{
	public static void register(Commands commands)
	{
		commands.register(
			Commands.literal("unmute")
				.requires(src -> src.getSender().hasPermission(Permissions.Moderation.UNMUTE))
				.then(Commands.argument("player", ArgumentTypes.player())
					.executes(UnmuteCommand::executeUnmute)
				).build(),
			"Unmute player",
			Collections.emptyList()
		);
	}

	private static int executeUnmute(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException
	{
		final PlayerSelectorArgumentResolver targetResolver = ctx.getArgument("player", PlayerSelectorArgumentResolver.class);
		final Player target = targetResolver.resolve(ctx.getSource()).getFirst();

		final CommandSender sender = ctx.getSource().getSender();

		ModerationService.get().mutes().unmute(target.getUniqueId(), sender.getName());

		sender.sendMessage(MiniMessage.miniMessage().deserialize("<green>Unmuted <yellow>" + target.getName() + "<green>."));
		return 1;
	}
}
