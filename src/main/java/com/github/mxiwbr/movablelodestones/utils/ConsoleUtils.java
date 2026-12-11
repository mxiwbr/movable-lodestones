package com.github.mxiwbr.movablelodestones.utils;

import com.github.mxiwbr.movablelodestones.MovableLodestones;

public class ConsoleUtils {

    /**
     * The types of console logging messages:
     * INFO, WARNING, SEVERE
     */
    public enum LogType {
        INFO,
        WARNING,
        SEVERE,
    }

    /**
     * Logs something in the console
     * @param message the message which should be logged in the server console
     * @param type the type of the log (INFO, WARNING, SEVERE)
     */
    public static void log(String message, LogType type) {

        switch (type) {

            case INFO:
                MovableLodestones.LOGGER.info(message);
                break;
            case WARNING:
                MovableLodestones.LOGGER.warning(message);
                break;
            case SEVERE:
                MovableLodestones.LOGGER.severe(message);
                break;

        }

    }

    /**
     * Sends the "If you think that this is a bug, please create an issue" message in the server console
     */
    public static void logCreateIssueMessage(LogType type) {

        log("If you think that this is a bug, please create a GitHub issue: https://github.com/mxiwbr/movable-lodestones/issues", type);

    }

}