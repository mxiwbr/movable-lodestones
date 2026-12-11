package com.github.mxiwbr.movablelodestones;

import com.github.mxiwbr.movablelodestones.listeners.EntityListener;
import com.github.mxiwbr.movablelodestones.registries.CommandRegistry;
import com.github.mxiwbr.movablelodestones.services.UpdateService;
import com.github.mxiwbr.movablelodestones.utils.ConsoleUtils;
import org.bstats.bukkit.Metrics;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Field;
import java.util.logging.Logger;

import static com.github.mxiwbr.movablelodestones.utils.ConsoleUtils.log;

public final class MovableLodestones extends JavaPlugin {

    // Console logger
    public static Logger LOGGER;

    public static MovableLodestones INSTANCE;
    public static Boolean newVersionAvailable;

    public static String pluginName;

    @Override
    public void onEnable() {

        // Global plugin instance object
        INSTANCE = this;

        pluginName = this.getName();

        // Set logger object to log from other classes
        LOGGER = getLogger();
        log("Enabled!", ConsoleUtils.LogType.INFO);

        try {

            final int bStatsPluginId = 35983;
            Metrics bStatsMetrics = new Metrics(this, bStatsPluginId);

        }
        catch (Exception e) {

            log("An error occurred while trying to establish bStats connection: " + e.getMessage(), ConsoleUtils.LogType.WARNING);

        }

        newVersionAvailable = UpdateService.checkForUpdates();

        // Register EntityListener
        getServer().getPluginManager().registerEvents(new EntityListener(), this);

        CommandRegistry.registerCommands();

        log("Enabling lodestone moveability...", ConsoleUtils.LogType.INFO);

        try {
            enableLodestoneMoveability();
            log("Successfully enabled lodestone moveability!", ConsoleUtils.LogType.INFO);
        }
        catch (Throwable throwable) {
            log("Enabling lodestone moveability failed: " + throwable.getMessage(), ConsoleUtils.LogType.SEVERE);
        }

    }

    /**
     * Makes lodestone pushable by pistons.
     * Uses reflection to copy the push reaction from stone onto every lodestone block state.
     * @throws Exception
     */
    private static void enableLodestoneMoveability() throws Exception {

        Class<?> blocks = Class.forName("net.minecraft.world.level.block.Blocks");
        Class<?> block = Class.forName("net.minecraft.world.level.block.Block");
        Class<?> stateBase = Class.forName("net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase");

        Field pushBlockReactionField = null;

        for (Field f : stateBase.getDeclaredFields()) {

            if (f.getType().getSimpleName().equals("PushReaction")) {

                pushBlockReactionField = f;
                break;

            }

        }

        if (pushBlockReactionField == null) {
            throw new NoSuchFieldException("Could not find field 'PushReaction' in BlockStateBase");
        }
        pushBlockReactionField.setAccessible(true);

        // Get push reaction from stone (pushable block)
        Object stone = blocks.getField("STONE").get(null);
        Object stoneState = block.getMethod("defaultBlockState", new Class[0]).invoke(stone, new Object[0]);
        Object movable = pushBlockReactionField.get(stoneState);

        Object lodestone = blocks.getField("LODESTONE").get(null);

        Object stateDefinition = block.getMethod("getStateDefinition", new Class[0]).invoke(lodestone, new Object[0]);

        Iterable<?> blockStates = (Iterable) stateDefinition.getClass().getMethod("getPossibleStates", new Class[0]).invoke(stateDefinition, new Object[0]);

        // Apply stone's push reaction to every lodestone state so it can be moved
        for (Object blockState : blockStates) {
            pushBlockReactionField.set(blockState, movable);
        }

    }
}
