package com.github.mxiwbr.movablelodestones.commands;

import com.github.mxiwbr.movablelodestones.MovableLodestones;
import com.github.mxiwbr.movablelodestones.registries.CommandRegistry;
import com.github.mxiwbr.movablelodestones.services.UpdateService;
import com.github.mxiwbr.movablelodestones.utils.ConsoleUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.command.CommandSender;

import static com.github.mxiwbr.movablelodestones.utils.ConsoleUtils.log;

/**
 * The class where all logic of the plugin's commands are located
 */
public class CommandActions {

    /**
     * The plugin prefix in front of every message
     */
    private static Component prefix() {

        return Component.text("[" + MovableLodestones.pluginName + "] ", NamedTextColor.WHITE, TextDecoration.BOLD);

    }

    /**
     * A plugin message: prefix + text in the given color (the text itself is not bold)
     */
    public static Component message(String text, NamedTextColor color) {

        return prefix().append(Component.text(text, color).decorationIfAbsent(TextDecoration.BOLD, TextDecoration.State.FALSE));

    }

    /**
     * Actions of the help command
     * @param sender
     */
    public static void commandHelp(CommandSender sender) {

        sender.sendMessage(Component.text("=== " + MovableLodestones.pluginName + " Commands ===", NamedTextColor.WHITE, TextDecoration.BOLD));
        sender.sendMessage(Component.text(""));
        sender.sendMessage(Component.text("/" + CommandRegistry.rootCommandName + " help", NamedTextColor.GRAY)
                .append(Component.text(" - Writes this help page in the chat", NamedTextColor.WHITE)));
        sender.sendMessage(Component.text("/" + CommandRegistry.rootCommandName + " version", NamedTextColor.AQUA)
                .append(Component.text(" - Shows the current plugin version in the chat and checks for updates.", NamedTextColor.WHITE)));
        sender.sendMessage(Component.text("/" + CommandRegistry.rootCommandName + " update", NamedTextColor.LIGHT_PURPLE)
                .append(Component.text(" - Updates the plugin if a new version is available. The optional parameter 'restart' can be used to automatically restart the server afterwards.", NamedTextColor.WHITE)));

    }

    /**
     * Actions of the version command
     * @param sender
     */
    public static void commandVersion(CommandSender sender) {

        try {

            MovableLodestones.newVersionAvailable = UpdateService.checkForUpdates();

            sender.sendMessage(message("You are using version " + MovableLodestones.INSTANCE.getPluginMeta().getVersion() + " of this plugin. "
                    + (!MovableLodestones.newVersionAvailable
                    ? "You're up-to-date!"
                    : "There is a new version available: " + UpdateService.getLatestVersion().get("version_number").getAsString()), NamedTextColor.GRAY));

        } catch (Exception e) {

            sender.sendMessage(message("Something went wrong while executing the command ", NamedTextColor.RED)
                    .append(Component.text("/" + CommandRegistry.rootCommandName + " version", NamedTextColor.YELLOW))
                    .append(Component.text(". Please check the server logs for more detailed information.", NamedTextColor.RED)));

            log("Failed to execute /" + CommandRegistry.rootCommandName + " version for sender " + sender.getName() + ": " + e.getMessage(), ConsoleUtils.LogType.SEVERE);

        }

    }

    /**
     * Actions of the update command
     * @param restart Whether the server should be restarted automatically after installing the update
     */
    public static void commandUpdatePlugin(CommandSender sender, boolean restart) {

        try {

            MovableLodestones.newVersionAvailable = UpdateService.checkForUpdates();

            if (!MovableLodestones.newVersionAvailable) {

                sender.sendMessage(message("There are no updates available - you're up-to-date!", NamedTextColor.GRAY));

                return;

            }

            UpdateService.update(sender, restart);

        } catch (Exception e) {

            sender.sendMessage(Component.text("Something went wrong while executing the command ", NamedTextColor.RED)
                    .append(Component.text("/" + CommandRegistry.rootCommandName + " update", NamedTextColor.YELLOW))
                    .append(Component.text(". Please check the server logs for more detailed information.", NamedTextColor.RED)));

            log("Failed to execute /" + CommandRegistry.rootCommandName + " update for sender " + sender.getName() + ": " + e.getMessage(), ConsoleUtils.LogType.SEVERE);

        }

    }

}
