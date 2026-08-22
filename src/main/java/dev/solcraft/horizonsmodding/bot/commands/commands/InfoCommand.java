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
        super("info", "Returns bot info");
    }
    private final Application thisApplication = Main.getApplication();
    public String getInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Horizons Modding Bot v").append(Application.VERSION);
        if (thisApplication.getDebug())
            sb.append("-DEVEL");
        sb.append('\n');
        sb.append(UptimeCommand.getUptime()).append("\n");
        sb.append("Debug: ").append(thisApplication.getDebug()).append('\n');
        if (thisApplication.getDebug()) {
            sb.append("Debug string: ").append(thisApplication).append('\n');
        }
        return sb.toString();
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        event.reply(getInfo()).queue();
    }
}
