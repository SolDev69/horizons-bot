package dev.solcraft.horizonsmodding.bot;

import dev.solcraft.horizonsmodding.bot.commands.CommandHolder;
import dev.solcraft.horizonsmodding.bot.listeners.SlashCommandListener;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.restaction.CommandListUpdateAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/**
 * Main singleton
 * @author SolDev
 */
public class Main {

    /** Logger */
    public static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    /**
     * Get bot uptime
     * @return uptime
     */
    public static long getUpTime() {
        return System.currentTimeMillis() - Main.getInstance().getStartTime();
    }

    /** Start time */
    private final long startTime;

    /** Instance of Main singleton */
    private static final Main instance = new Main();

    /**
     * Gets instance of Main singleton
     * @return instance of Main
     */
    public static Main getInstance() {
        return instance;
    }

    /**
     * Main singleton constructor.
     * Called once.
     */
    private Main() {
        this.startTime = System.currentTimeMillis();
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
    public static String getToken() {
        return System.getenv("DISCORD_TOKEN");
    }

    /**
     * Main method
     * @param args args to pass in to main
     */
    public static void main(String[] args) {
        String token = getToken();
        JDA jda = JDABuilder.createDefault(token) // enable all default intents
                .addEventListeners(new SlashCommandListener())
                .build();

        // Register your commands to make them visible globally on Discord:

        CommandListUpdateAction commands = jda.updateCommands();

        var keySet = CommandHolder.ALL_COMMANDS.keySet();
        for (var key : keySet) {
            var result = CommandHolder.ALL_COMMANDS.get(key);
            commands.addCommands(result.getData());
        }

        // Then finally send your commands to discord using the API
        commands.queue();
    }
}