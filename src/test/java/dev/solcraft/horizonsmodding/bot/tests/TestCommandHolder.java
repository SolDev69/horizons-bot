package dev.solcraft.horizonsmodding.bot.tests;

import dev.solcraft.horizonsmodding.bot.commands.utilities.CommandHolder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestCommandHolder {


    @Test
    public void testInitializeCommands() {
        assertThrows(RuntimeException.class, CommandHolder::initializeCommands);
    }

    @Test
    public void testGetFor() {
        assertThrows(IllegalArgumentException.class, () -> CommandHolder.getFor("").execute(null));
        assertThrows(IllegalArgumentException.class, () -> CommandHolder.getFor(" ").execute(null));
        assertThrows(NullPointerException.class, () -> CommandHolder.getFor("foo").execute(null));

    }

    @Test
    public void testSay() {
       assertThrows(NullPointerException.class, ()-> CommandHolder.SAY_COMMAND.execute(null));
    }


}
