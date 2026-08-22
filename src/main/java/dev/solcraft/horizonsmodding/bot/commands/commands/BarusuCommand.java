package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.commands.utilities.Command;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.interactions.commands.OptionType;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;

public class BarusuCommand extends Command {
    public BarusuCommand() {
        super(slash("barusu", "🅱️arusu a user")
                .addOption(OptionType.USER, "user", "user to 🅱️arusu")
                .setDefaultPermissions(DefaultMemberPermissions.ENABLED));
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        User user = event.getOption("user", event.getUser(), OptionMapping::getAsUser);
        event.reply(user.getAsMention() + " 🅱️arusu").queue();
    }
}
