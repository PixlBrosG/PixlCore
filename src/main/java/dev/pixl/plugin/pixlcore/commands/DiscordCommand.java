package dev.pixl.plugin.pixlcore.commands;

import com.mojang.brigadier.context.CommandContext;
import dev.pixl.plugin.pixlcore.core.EntryPoint;
import dev.pixl.plugin.pixlcore.core.Permissions;
import dev.pixl.plugin.pixlcore.messages.Messages;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;

import java.util.Collections;

public class DiscordCommand
{
	public static void register(Commands commands)
	{
		commands.register(
				Commands.literal("discord")
						.requires(src -> src.getSender().hasPermission(Permissions.DISCORD))
						.executes(DiscordCommand::executeDiscord)
						.build(),
				"Join our discord!",
				Collections.emptyList()
		);
	}

	private static int executeDiscord(CommandContext<CommandSourceStack> ctx)
	{
		Component msg = Messages.DISCORD.clickEvent(ClickEvent.openUrl(EntryPoint.get().config.getDiscordInviteUrl()));
		ctx.getSource().getSender().sendMessage(msg);
		return 1;
	}
}
