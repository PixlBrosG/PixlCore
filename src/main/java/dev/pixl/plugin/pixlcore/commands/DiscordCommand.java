package dev.pixl.plugin.pixlcore.commands;

import com.mojang.brigadier.context.CommandContext;
import dev.pixl.plugin.pixlcore.core.EntryPoint;
import dev.pixl.plugin.pixlcore.core.Permissions;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.minimessage.MiniMessage;

import java.util.Collections;

public class DiscordCommand
{
	public void register(Commands commands)
	{
		commands.register(
				Commands.literal("discord")
						.requires(src -> src.getSender().hasPermission(Permissions.DISCORD))
						.executes(ctx -> executeDiscord(ctx))
						.build(),
				"Join our discord!",
				Collections.emptyList()
		);
	}

	private int executeDiscord(CommandContext<CommandSourceStack> ctx)
	{
		String url = "https://discord.gg/" + EntryPoint.get().config.discordInvite;

		Component msg = MiniMessage.miniMessage().deserialize(
				"<green>Join our discord!"
		).clickEvent(ClickEvent.openUrl(url));

		ctx.getSource().getSender().sendMessage(msg);
		return 1;
	}
}
