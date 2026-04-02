package dev.solcraft.horizonsmodding.bot.commands.utilities;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;

import java.util.function.Consumer;

public abstract class Command {
    private final SlashCommandData data;

    public Command(SlashCommandData slashCommandData) {
        this.data = slashCommandData;
    }

    public abstract void execute(SlashCommandInteractionEvent event);

    public SlashCommandData getData() {
        return this.data;
    }
}
