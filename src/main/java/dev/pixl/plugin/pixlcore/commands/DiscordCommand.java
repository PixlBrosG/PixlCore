package dev.pixl.plugin.pixlcore.commands;

import com.mojang.brigadier.context.CommandContext;
import dev.pixl.plugin.pixlcore.core.EntryPoint;
import dev.pixl.plugin.pixlcore.core.Permissions;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.minimessage.MiniMessage;

public class DiscordCommand
{
    public void Register(Commands commands)
    {
        commands.register(
                Commands.literal("discord")
                        .requires(src -> src.getSender().hasPermission(Permissions.DISCORD))
                        .executes(ctx -> ExecuteDiscord(ctx))
                        .build()
        );
    }

    private int ExecuteDiscord(CommandContext<CommandSourceStack> ctx)
    {
        String url = "https://discord.gg/" + EntryPoint.get().config.discordInvite;

        Component msg = MiniMessage.miniMessage().deserialize(
                "<green>Join our discord!"
        ).clickEvent(ClickEvent.openUrl(url));

        ctx.getSource().getSender().sendMessage(msg);
        return 1;
    }
}
