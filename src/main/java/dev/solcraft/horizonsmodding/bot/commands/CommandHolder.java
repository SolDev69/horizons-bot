package dev.solcraft.horizonsmodding.bot.commands;

import dev.solcraft.horizonsmodding.bot.commands.commands.*;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;

import java.util.HashMap;
import java.util.Objects;
import java.util.function.Consumer;

import static net.dv8tion.jda.api.interactions.commands.build.Commands.slash;

/**
 * Command handler class.
 * @author SolDev
 */
public class CommandHolder {

    /** Say command */
    public static final SayCommand SAY_COMMAND = new SayCommand();
    /** Leave command */
    public static final LeaveCommand LEAVE_COMMAND = new LeaveCommand();
    /** Stop command */
    public static final StopCommand STOP_COMMAND = new StopCommand();
    /** Uptime command */
    public static final UptimeCommand UPTIME_COMMAND = new UptimeCommand();

    /** HashMap of all commands */
    public static final HashMap<String, Command> ALL_COMMANDS = new HashMap<>();


    static {
        initializeCommands();
    }

    /**
     * Initialize `CommandHolder.ALL_COMMANDS`, needs to be called to avoid crash
     */
    public static void initializeCommands() {
        if (ALL_COMMANDS.isEmpty()) {
            ALL_COMMANDS.put(SAY_COMMAND.getData().getName(), SAY_COMMAND);
            ALL_COMMANDS.put(LEAVE_COMMAND.getData().getName(), LEAVE_COMMAND);
            ALL_COMMANDS.put(STOP_COMMAND.getData().getName(), STOP_COMMAND);
            ALL_COMMANDS.put(UPTIME_COMMAND.getData().getName(), UPTIME_COMMAND);
        } else {
            throw new RuntimeException("CommandHolder already initialized!");
        }
    }

    /**
     * Gets a command Consumer object for passed in command name
     * @param commandName name of command
     * @return command to run
     */
    public static Command getFor(String commandName) {
        return ALL_COMMANDS.getOrDefault(commandName, new UnknownCommand(commandName));
    }

}
