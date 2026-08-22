package dev.solcraft.horizonsmodding.bot.commands.utilities;

import dev.solcraft.horizonsmodding.bot.commands.commands.*;

import java.util.HashMap;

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

    /** Ping command */
    public static final PingCommand PING_COMMAND = new PingCommand();

    /** Info command */
    public static final InfoCommand INFO_COMMAND = new InfoCommand();

    /** HashMap of all commands */
    public static final HashMap<String, Command> ALL_COMMANDS = new HashMap<>();

    /** Avatar get command */
    public static final AvatarGetCommand AVATAR_GET_COMMAND = new AvatarGetCommand();

    /** Barusu command */
    public static final BarusuCommand BARUSU_COMMAND = new BarusuCommand();

    /** Frgun command */
    public static final FrgunCommand FRGUN_COMMAND = new FrgunCommand();


    /** Version command */
    public static final VersionCommand VERSION_COMMAND = new VersionCommand();

    /** Someone command */
    public static final SomeoneCommand SOMEONE_COMMAND = new SomeoneCommand();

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
            ALL_COMMANDS.put(PING_COMMAND.getData().getName(), PING_COMMAND);
            ALL_COMMANDS.put(INFO_COMMAND.getData().getName(), INFO_COMMAND);
            ALL_COMMANDS.put(AVATAR_GET_COMMAND.getData().getName(), AVATAR_GET_COMMAND);
            ALL_COMMANDS.put(BARUSU_COMMAND.getData().getName(), BARUSU_COMMAND);
            ALL_COMMANDS.put(FRGUN_COMMAND.getData().getName(), FRGUN_COMMAND);
            ALL_COMMANDS.put(VERSION_COMMAND.getData().getName(), VERSION_COMMAND);
            ALL_COMMANDS.put(SOMEONE_COMMAND.getData().getName(), SOMEONE_COMMAND);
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
