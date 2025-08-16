package config;

import java.util.logging.*;

public class LoggerConfig {
    public static Logger getLogger(String name) {
        Logger logger = Logger.getLogger(name);
        logger.setUseParentHandlers(false);

        if(logger.getHandlers().length == 0) {
            ConsoleHandler handler = new ConsoleHandler();
            handler.setFormatter(new Formatter() {
                @Override
                public String format(LogRecord record) {
                    String color = switch (record.getLevel().getName()) {
                        case "INFO" -> "\u001B[36m";   // Teal
                        case "WARNING" -> "\u001B[91m"; // Light Red / Orange
                        case "SEVERE" -> "\u001B[95m";  // Bright Magenta / Red
                        default -> "\u001B[37m";        // Soft Gray
                    };
                    return color + record.getMessage() + "\u001B[0m\n";
                }
            });

            logger.addHandler(handler);
        }

        return logger;
    }
}
