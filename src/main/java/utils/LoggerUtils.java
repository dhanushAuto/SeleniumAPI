package utils;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for logging operations
 */
public class LoggerUtils {

    private static final Logger logger = Logger.getLogger(LoggerUtils.class.getName());
    private static final String LOGS_DIR = "logs/";

    static {
        setupLogger();
    }

    private static void setupLogger() {
        try {
            java.io.File logsDirectory = new java.io.File(LOGS_DIR);
            if (!logsDirectory.exists()) {
                logsDirectory.mkdirs();
            }

            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            FileHandler fileHandler = new FileHandler(LOGS_DIR + "test_" + timestamp + ".log");
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void info(String message) {
        logger.info(message);
        System.out.println("[INFO] " + message);
    }

    public static void warning(String message) {
        logger.warning(message);
        System.out.println("[WARNING] " + message);
    }

    public static void error(String message) {
        logger.severe(message);
        System.err.println("[ERROR] " + message);
    }

    public static void debug(String message) {
        logger.fine(message);
        System.out.println("[DEBUG] " + message);
    }

    public static void info(String message, Exception exception) {
        logger.info(message);
        exception.printStackTrace();
    }

    public static void error(String message, Exception exception) {
        logger.severe(message);
        exception.printStackTrace();
    }
}

