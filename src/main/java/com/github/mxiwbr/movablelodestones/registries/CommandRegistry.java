package com.github.mxiwbr.movablelodestones.registries;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.github.mxiwbr.movablelodestones.MovableLodestones;
import com.github.mxiwbr.movablelodestones.commands.CommandActions;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;

public class CommandRegistry {

    /**
     * Name of the root command /<plugin name from plugin.yml>
     */
    public static final String rootCommandName = MovableLodestones.pluginName.replace(" ", "").toLowerCase();

    /**
     * Registers all commands of the plugin
     */
    public static void registerCommands() {

        MovableLodestones.INSTANCE.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {

            // Root Command /<plugin name from plugin.yml>
            // Whitespaces are replaced by hyphens
            LiteralArgumentBuilder<CommandSourceStack> rootCommand
                    = Commands.literal(rootCommandName);

            rootCommand.then(Commands.literal("help")
                    .requires(src -> src.getSender().isOp())
                    .executes(ctx -> {

                        CommandActions.commandHelp(ctx.getSource().getSender());
                        return 1;

                    }));

            // Lets a user get the current plugin version and informs about updates
            rootCommand.then(Commands.literal("version")
                    // require operator permission
                    .requires(src -> src.getSender().isOp())
                    .executes(ctx -> {

                        CommandActions.commandVersion(ctx.getSource().getSender());
                        return 1;

                    }));

            // Updates the plugin and restarts the server (only if the user prompted the restart)
            rootCommand.then(Commands.literal("update")
                    // require operator permission
                    .requires(src -> src.getSender().isOp())
                    .executes(ctx -> {
                        CommandActions.commandUpdatePlugin(ctx.getSource().getSender(), false);
                        return 1;
                    })
                    .then(Commands.literal("restart")
                            .executes(ctx -> {
                                CommandActions.commandUpdatePlugin(ctx.getSource().getSender(), true);
                                return 1;
                            })
                    )
            );

            // register commands
            event.registrar().register(rootCommand.build());

        });

    }

}
