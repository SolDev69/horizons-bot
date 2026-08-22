package dev.solcraft.horizonsmodding.bot;

import org.jetbrains.annotations.Nullable;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/**
 * Main singleton
 * @author SolDev
 */
public class Main {

    /** Logger */
    public static final Logger LOGGER = Logger.getGlobal();

    static Application application;

    /**
     * Gets application if initialized
     * @return application OR null if not initialized
     */
    @Nullable
    public static Application getApplication() {
        return application;
    }

    /**
     * Main method
     * @param args args to pass in to main
     */
    public static void main(String[] args) throws InterruptedException {
        application = new Application(args);
        LOGGER.info("Initializing");
        application.run();
    }
}