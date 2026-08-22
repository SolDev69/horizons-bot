package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.Application;
import dev.solcraft.horizonsmodding.bot.commands.utilities.Command;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public class VersionCommand extends Command {
    public VersionCommand() {
        super("version", "View bot current version");
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
//        var lol = System.getProperty("bot.version") == null ? System.setProperty("bot.version") : System.getProperty("bot.version");
        String lol = switch (System.getProperty("bot.version")) {
            case null -> {
                System.setProperty("bot.version", Application.VERSION);
                yield Application.VERSION;
            }
            default -> System.getProperty("bot.version");
        };
        event.reply("Current bot version: " + lol).queue();
    }
}
