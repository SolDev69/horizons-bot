package dev.solcraft.horizonsmodding.bot.commands.commands;

import dev.solcraft.horizonsmodding.bot.HorizonsMember;
import dev.solcraft.horizonsmodding.bot.Main;
import dev.solcraft.horizonsmodding.bot.commands.utilities.Command;
import kotlin.contracts.HoldsIn;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;

public class StopCommand extends Command {
    public StopCommand() {
        super(slash("stop", "Shuts the bot down"));
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        try (HorizonsMember member = new HorizonsMember(event.getMember())) {
            var memberPerms = member.member().hasPermission(Permission.ADMINISTRATOR);
            assert Main.getApplication() != null;
            boolean isDebug = Main.getApplication().getDebug();
            if (isDebug & memberPerms) {
                event.reply("Stopping the bot...").queue(success -> System.exit(0));
            }
            else {
                StringBuilder builder = new StringBuilder();
                builder.append("Command failed");
                event.reply(builder.toString()).queue(m -> {
                    if (!isDebug)
                        builder.append(" Bot not in debug mode!");
                    if (!memberPerms)
                        builder.append(" You do not have permissions to run this command!");
                    m.editOriginal(builder.toString()).queue();
                });
            }
        } catch (Exception e) {
            event.reply(e.getMessage()).queue();
        }
    }
}
