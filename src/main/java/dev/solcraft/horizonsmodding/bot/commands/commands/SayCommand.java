package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.commands.utilities.Command;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.interactions.commands.OptionType;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;

public class SayCommand extends Command {
    public SayCommand() {
        super(slash("say", "Makes the bot say what you tell it to").addOption(OptionType.STRING, "content", "What the bot should say", true));
    }

    public String getContent(SlashCommandInteractionEvent event) {
        String content = "";
        try {
           content = event.getOption("content", OptionMapping::getAsString);
        } catch (NullPointerException e) {
           e.printStackTrace();
        }
        return content;
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        event.reply(getContent(event)).queue();
    }
}
