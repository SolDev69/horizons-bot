package dev.solcraft.horizonsmodding.bot;

import dev.solcraft.horizonsmodding.bot.commands.utilities.CommandHolder;
import dev.solcraft.horizonsmodding.bot.listeners.SlashCommandListener;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.OnlineStatus;
import net.dv8tion.jda.api.entities.Activity;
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

    static Application application;

    /**
     * Main method
     * @param args args to pass in to main
     */
    public static void main(String[] args) throws InterruptedException {
        application = new Application(args);
        application.run();
    }
}