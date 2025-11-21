package dev.pixl.plugin.pixlcore.commands;

import com.mojang.brigadier.context.CommandContext;
import dev.pixl.plugin.pixlcore.core.EntryPoint;
import dev.pixl.plugin.pixlcore.core.Permissions;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

import java.util.Collections;
import java.util.List;

public class RulesCommand
{
	public void register(Commands commands)
	{
		commands.register(
			Commands.literal("rules")
				.requires(src -> src.getSender().hasPermission(Permissions.RULES))
				.executes(ctx -> executeRules(ctx))
				.build(),
			"Server rules",
			Collections.emptyList()
		);
	}

	private int executeRules(CommandContext<CommandSourceStack> ctx)
	{
		List<String> rulesList = EntryPoint.get().config.rules;

		if (rulesList.isEmpty())
		{
			Component msg = MiniMessage.miniMessage().deserialize("<red>There are currently no defined rules on this server");
			ctx.getSource().getSender().sendMessage(msg);
			return 1;
		}

		MiniMessage mm = MiniMessage.miniMessage();

		// Start with the header
		Component rules = mm.deserialize("<gold><bold>Server Rules:</bold></gold>")
			.append(Component.newline());

		// Add each rule with numbering and color
		for (int i = 0; i < rulesList.size(); i++)
		{
			String line = "<gray>" + (i + 1) + ". " + rulesList.get(i);
			rules = rules.append(mm.deserialize(line));
			if (i < rulesList.size() - 1)
				rules = rules.append(Component.newline());
		}

		ctx.getSource().getSender().sendMessage(rules);
		return 1;
	}
}
