package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.commands.utilities.Command;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

import java.util.List;

public class SomeoneCommand extends Command {
    private List<Member> members;
    public SomeoneCommand() {
        super("someone", "Pings someone random from the server");
    }


    @Override
    public void execute(SlashCommandInteractionEvent event) {
        Runnable pingSomeone = () -> {
            var randomMember = members.get((int) (Math.random() * members.size()));
            event.reply(randomMember.getAsMention()).queue();
        };
        if (members == null) {
            event.getGuild().loadMembers().onSuccess(members -> {
                this.members = members;
                pingSomeone.run();
            });
        } else {
            pingSomeone.run();
        }
    }
}
