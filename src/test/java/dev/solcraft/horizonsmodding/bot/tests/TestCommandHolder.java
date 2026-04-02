package dev.solcraft.horizonsmodding.bot.tests;

import dev.solcraft.horizonsmodding.bot.commands.CommandHolder;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestCommandHolder {
    @Test
    public void testInitializeCommands() {
        assertThrows(RuntimeException.class, CommandHolder::initializeCommands);
    }

    @Test
    public void testGetFor() {
//        CommandHolder.getFor("").accept(new SlashCommandInteractionEvent(/* something here */));
    }

}
