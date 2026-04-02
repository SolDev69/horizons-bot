package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.Application;
import dev.solcraft.horizonsmodding.bot.Main;
import dev.solcraft.horizonsmodding.bot.commands.utilities.Command;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

import java.sql.Date;
import java.sql.Time;
import java.text.DateFormat;
import java.time.Instant;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;

public class InfoCommand extends Command {
    public InfoCommand() {
        super(slash("info", "Returns bot info"));
    }

    public String getInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Horizons Modding Bot");
        sb.append("Uptime:").append(Date.from(Instant.ofEpochMilli(Application.getUpTime())));
        return sb.toString();
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        event.reply(getInfo()).queue();
    }
}
