package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.commands.utilities.Command;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;

public class StopCommand extends Command {
    public StopCommand() {
        super(slash("stop", "Shuts the bot down")
                .setDefaultPermissions(DefaultMemberPermissions.DISABLED));
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        event.reply("Stopping the bot...").queue(success -> System.exit(JDA.Status.SHUTTING_DOWN.ordinal()));
    }
}
