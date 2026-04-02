package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.commands.utilities.Command;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;

public class PingCommand extends Command {
    public PingCommand() {
        super(slash("ping", "Pings the bot"));
    }

    public String pingBot(long current) {
        return "Pong! " + (System.currentTimeMillis() - current) + "ms.";
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        long current = System.currentTimeMillis();
        long gateway = event.getJDA().getGatewayPing();
        long responses = event.getJDA().getResponseTotal();
        event.reply("Pinging...").queue(result -> {
            String responseString = pingBot(current) + "\nGateway ping: " + gateway + "\nResponse: " + responses;
            result.editOriginal(responseString).queue();
        });
    }
}
