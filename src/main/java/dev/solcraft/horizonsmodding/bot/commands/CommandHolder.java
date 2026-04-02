package dev.solcraft.horizonsmodding.bot.commands;

import dev.solcraft.horizonsmodding.bot.Main;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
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
    public static final SlashCommandData SAY_COMMAND = slash("say", "Makes the bot say what you tell it to")
            .addOption(OptionType.STRING, "content", "What the bot should say", true);
    /** Leave command */
    public static final SlashCommandData LEAVE_COMMAND = slash("leave", "Makes the bot leave the server")
            .setContexts(InteractionContextType.GUILD) // this doesn't make sense in DMs
            .setDefaultPermissions(DefaultMemberPermissions.DISABLED);
    /** Stop command */
    public static final SlashCommandData STOP_COMMAND = slash("stop", "Shuts the bot down")
            .setDefaultPermissions(DefaultMemberPermissions.DISABLED);
    /** Uptime command */
    public static final SlashCommandData UPTIME_COMMAND = slash("uptime", "View bot uptime in ms");

    /** HashMap of all commands */
    public static final HashMap<SlashCommandData, Consumer<SlashCommandInteractionEvent>> ALL_COMMANDS = new HashMap<>();


    static {
        initializeCommands();
    }

    /**
     * Initialize `CommandHolder.ALL_COMMANDS`, needs to be called to avoid crash
     */
    public static void initializeCommands() {
        if (ALL_COMMANDS.isEmpty()) {
            ALL_COMMANDS.put(SAY_COMMAND, event -> {
                String content = event.getOption("content", OptionMapping::getAsString);
                event.reply(content).queue();
            });
            ALL_COMMANDS.put(LEAVE_COMMAND, event -> {
                event.reply("Nice try I will not be leaving this server")
                        .setEphemeral(true) // this message is only visible to the command user
//                        .flatMap(m -> event.getGuild().leave()) // append a follow-up action using flatMap
                        .queue(); // enqueue both actions to run in sequence (send message -> leave guild)
            });
            ALL_COMMANDS.put(STOP_COMMAND, event -> {
                event.reply("Stopping the bot...").queue(success -> {
                    System.exit(0);
                });
            });
            ALL_COMMANDS.put(UPTIME_COMMAND, event -> {
                long uptime_milis = Main.getUpTime();
                event.reply("Uptime = " + uptime_milis + "ms.").queue();
            });
        } else {
            throw new RuntimeException("CommandHolder already initialized!");
        }
    }

    /**
     * Gets a command Consumer object for passed in command name
     * @param commandName name of command
     * @return consumer to run
     */
    public static Consumer<SlashCommandInteractionEvent> getFor(String commandName) {
        HashMap<String, SlashCommandData> map = new HashMap<>();
        var keys = ALL_COMMANDS.keySet();
        for (var key : keys) {
            map.put(key.getName(), key);
        }
        var result = ALL_COMMANDS.get(map.get(commandName.toLowerCase()));
        return Objects.requireNonNullElseGet(result, () -> slashCommandInteractionEvent -> {});
    }

}
