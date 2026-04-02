package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.Main;
import dev.solcraft.horizonsmodding.bot.commands.Command;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;

public class UptimeCommand extends Command {
    public UptimeCommand() {
        super(slash("uptime", "View bot uptime in ms"));
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        long uptime_milis = Main.getUpTime();
        event.reply("Uptime = " + uptime_milis + "ms.").queue();
    }
}
