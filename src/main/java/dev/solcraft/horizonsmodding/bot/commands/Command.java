package dev.solcraft.horizonsmodding.bot.commands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;

import java.util.function.Consumer;

public abstract class Command implements Consumer<SlashCommandInteractionEvent> {
    private final SlashCommandData data;

    public Command(SlashCommandData slashCommandData) {
        this.data = slashCommandData;
    }

    public abstract void execute(SlashCommandInteractionEvent event);

    @Override
    public void accept(SlashCommandInteractionEvent event) {
        execute(event);
    }

    public SlashCommandData getData() {
        return this.data;
    }
}
