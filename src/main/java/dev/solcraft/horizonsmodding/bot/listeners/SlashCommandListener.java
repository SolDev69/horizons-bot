package dev.solcraft.horizonsmodding.bot.listeners;

import dev.solcraft.horizonsmodding.bot.commands.utilities.CommandHolder;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class SlashCommandListener extends ListenerAdapter {
    /**
     * Slash command helper, implments slash command api
     * @param event slash command interaction event to pass to the command
     * @author SolDev
     */
    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        CommandHolder.getFor(event.getName()).execute(event);
    }
}