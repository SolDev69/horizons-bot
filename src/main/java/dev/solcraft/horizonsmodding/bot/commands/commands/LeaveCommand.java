package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.HorizonsMember;
import dev.solcraft.horizonsmodding.bot.Main;
import dev.solcraft.horizonsmodding.bot.commands.utilities.Command;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;

public class LeaveCommand extends Command {
    public LeaveCommand() {
        super(slash("leave", "Makes the bot leave the server")
                .setContexts(InteractionContextType.GUILD)); // this doesn't make sense in DMs}
    }
    @Override
    public void execute(SlashCommandInteractionEvent event) {
        super.setPerms(event, () -> {
            event.reply("Leaving the server")
                    .flatMap(m -> event.getGuild().leave()) // append a follow-up action using flatMap
                    .queue(); // enqueue both actions to run in sequence (send message -> leave guild)
        }, () -> {
            event.reply("Nice try I will not be leaving this server")
                    .queue(); // enqueue both actions to run in sequence (send message -> leave guild)
        });

    }
}
