package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.Application;
import dev.solcraft.horizonsmodding.bot.Main;
import dev.solcraft.horizonsmodding.bot.commands.utilities.Command;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;

public class UptimeCommand extends Command {
    public UptimeCommand() {
        super(slash("uptime", "View bot uptime in ms"));
    }

    public static String getUptime() {
        long uptime_milis = Application.getUpTime();

        long days = uptime_milis / 86400000;
        uptime_milis %= 86400000;

        long hours = uptime_milis / 3600000;
        uptime_milis %= 3600000;

        long minutes = uptime_milis / 60000;
        uptime_milis %= 60000;

        long seconds = uptime_milis / 1000;
        uptime_milis %= 1000;

        long ms = uptime_milis;

        return "Uptime: " + days + " days " +
                hours + " hours " +
                minutes + " minutes " +
                seconds + " seconds " +
                ms + " ms";
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        event.reply(getUptime()).queue();
    }
}
