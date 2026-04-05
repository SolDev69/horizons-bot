package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.Application;
import dev.solcraft.horizonsmodding.bot.commands.utilities.Command;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;
import net.dv8tion.jda.api.modals.Modal;

import java.util.Objects;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;

public class AvatarGetCommand extends Command {
    public AvatarGetCommand() {
        super(slash(
                "avatarget",
                "get avatar of user"
        ).addOption(OptionType.USER, "user", "user to get avatar of"));
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        User pic = event.getOption("user", event.getUser(), OptionMapping::getAsUser);
        event.reply(Objects.requireNonNull(pic.getAvatarUrl())).queue();
    }
}
