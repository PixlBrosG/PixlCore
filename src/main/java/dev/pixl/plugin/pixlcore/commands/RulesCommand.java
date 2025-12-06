package dev.pixl.plugin.pixlcore.commands;

import com.mojang.brigadier.context.CommandContext;
import dev.pixl.plugin.pixlcore.core.EntryPoint;
import dev.pixl.plugin.pixlcore.core.Permissions;
import dev.pixl.plugin.pixlcore.messages.Messages;
import dev.pixl.plugin.pixlcore.messages.Txt;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

import java.util.Collections;
import java.util.List;

public class RulesCommand
{
	public static void register(Commands commands)
	{
		commands.register(
			Commands.literal("rules")
				.requires(src -> src.getSender().hasPermission(Permissions.RULES))
				.executes(RulesCommand::executeRules)
				.build(),
			"Server rules",
			Collections.emptyList()
		);
	}

	private static int executeRules(CommandContext<CommandSourceStack> ctx)
	{
		List<String> rulesList = EntryPoint.get().config.getRules();

		if (rulesList.isEmpty())
		{
			ctx.getSource().getSender().sendMessage(Messages.NO_RULES);
			return 1;
		}

		// Start with the header
		Component rules = Component.text("Server Rules:", NamedTextColor.GOLD, TextDecoration.BOLD)
			.appendNewline();

		// Add each rule with numbering and color
		for (int i = 0; i < rulesList.size(); i++)
		{
			if (i != 0) rules = rules.appendNewline();
			String line = (i + 1) + ". " + rulesList.get(i);
			rules = rules.append(Txt.gray(line));
		}

		ctx.getSource().getSender().sendMessage(rules);
		return 1;
	}
}
