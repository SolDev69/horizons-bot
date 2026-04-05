package dev.solcraft.horizonsmodding.bot;

import dev.solcraft.horizonsmodding.bot.commands.utilities.CommandHolder;
import dev.solcraft.horizonsmodding.bot.listeners.SlashCommandListener;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.OnlineStatus;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.requests.restaction.CommandListUpdateAction;
import org.apache.commons.collections4.iterators.ArrayListIterator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application {

    public static class Permissions {
        public static final DefaultMemberPermissions ADMIN_ONLY = DefaultMemberPermissions.enabledFor(Permission.ADMINISTRATOR);
    }

    /**
     * Get bot uptime
     * @return uptime
     */
    public static long getUpTime() {
        return System.currentTimeMillis() - Main.application.getStartTime();
    }

    /** Start time */
    private final long startTime;

    private JDA jda;

    public JDA getJda() {
        return jda;
    }

    /**
     * Main singleton constructor.
     * Called once.
     */
    public Application(String[] args) throws InterruptedException {
        String arg = "";
        if (args.length > 0)
            arg = args[0];
        this.startTime = System.currentTimeMillis();
        this.debug = arg.equalsIgnoreCase("true") || arg.equalsIgnoreCase("debug");
        this.jda = JDABuilder.createDefault(getToken()) // enable all default intents
                .addEventListeners(new SlashCommandListener())
                .setStatus(debug ? OnlineStatus.DO_NOT_DISTURB : OnlineStatus.ONLINE)
                .setActivity(debug ? Activity.customStatus("IN DEMO MODE") : null)
                .build();
        jda.awaitReady();
    }

    /**
     * Gets start time of bot
     * @return start time in unix milis
     */
    public long getStartTime() {
        return this.startTime;
    }

    /**
     * Get token of bot from System env.
     * Note: Set the environment variable `DISCORD_TOKEN` before running
     * @return bot token
     */
    public String getToken() {
        return System.getenv("DISCORD_TOKEN");
    }

    private final boolean debug;

    public final boolean getDebug() {
        return debug;
    }

    public CommandListUpdateAction getCommands() {
        CommandListUpdateAction commands;
        if (debug) {
            var guild = jda.getGuildById(System.getenv("GUILD_ID"));
            assert guild != null;
            commands = guild.updateCommands();
        }
        else {
            commands = jda.updateCommands();
        }
        return commands;
    }

    public void run() {
        CommandListUpdateAction commands = getCommands();
        // Register your commands to make them visible globally on Discord:
        //        for (var key : keySet) {
//            var result = CommandHolder.ALL_COMMANDS.get(key);
//            getCommands().addCommands(result.getData());
//        }

        CommandHolder.ALL_COMMANDS.values().forEach(command -> commands.addCommands(command.getData()));
        // Then finally send your commands to discord using the API
        commands.queue();
    }
}
