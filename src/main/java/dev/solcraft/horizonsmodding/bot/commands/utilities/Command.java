package dev.solcraft.horizonsmodding.bot.commands.utilities;

import dev.solcraft.horizonsmodding.bot.HorizonsMember;
import dev.solcraft.horizonsmodding.bot.Main;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;

public abstract class Command {
    private final SlashCommandData data;

    public Command(String name, String description) {
        this.data = Commands.slash(name, description);
    }

    public Command(SlashCommandData data) {
        this.data = data;
    }

    public abstract void execute(SlashCommandInteractionEvent event);

    public SlashCommandData getData() {
        return this.data;
    }

    public void setPerms(SlashCommandInteractionEvent event, Runnable pass, Runnable fail) {
        try (HorizonsMember member = new HorizonsMember(event.getMember())) {
            var memberPerms = member.member().hasPermission(Permission.ADMINISTRATOR);
            assert Main.getApplication() != null;
            boolean isDebug = Main.getApplication().getDebug();
            if (isDebug & memberPerms) {
                pass.run();
            } else {
                fail.run();
            }
        } catch (Exception e) {
            event.reply(e.getMessage()).queue();
        }
    }
}
