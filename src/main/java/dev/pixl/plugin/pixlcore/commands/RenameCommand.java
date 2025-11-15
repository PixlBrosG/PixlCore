package dev.pixl.plugin.pixlcore.commands;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import dev.pixl.plugin.pixlcore.core.Permissions;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Collections;

public class RenameCommand
{
	public void register(Commands commands)
	{
		commands.register(
				Commands.literal("rename")
						.requires(src -> src.getSender().hasPermission(Permissions.Rename.ROOT))
						.then(
								Commands.argument("name", StringArgumentType.greedyString())
										.executes(this::executeRename)
						)
						.build(),
				"Rename the item in your hand",
				Collections.emptyList()
		);

	}

	private int executeRename(CommandContext<CommandSourceStack> ctx)
	{
		Player player = (Player) ctx.getSource().getSender();
		ItemStack item = player.getInventory().getItemInMainHand();

		if (item == null || item.getType().isAir())
		{
			player.sendMessage(Component.text("You're not holding anything."));
			return 0;
		}

		String input = ctx.getArgument("name", String.class);
		boolean canFormat = player.hasPermission(Permissions.Rename.FORMATTED);

		Component name;

		if (canFormat)
		{
			// Full formatting allowed
			if (input.contains("&"))
				name = LegacyComponentSerializer.legacyAmpersand().deserialize(input);
			else
				name = MiniMessage.miniMessage().deserialize(input);
		}
		else
		{
			// Strip any potential formatting
			String stripped = PlainTextComponentSerializer.plainText().serialize(
					LegacyComponentSerializer.legacyAmpersand().deserialize(input)
			);
			name = Component.text(stripped);
		}

		ItemMeta meta = item.getItemMeta();
		meta.displayName(name);
		item.setItemMeta(meta);

		player.sendMessage(Component.text("Renamed!"));
		return 1;
	}

}
