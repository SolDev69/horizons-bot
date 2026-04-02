package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.commands.Command;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;


public class UnknownCommand extends Command {
    public UnknownCommand(String name) {
        super(slash(name, name + " description (unused, if you see this something went wrong)"));
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        event.reply("Unknown command! " + this.getData().getName() + " is an invalid command!").queue();
    }
}
