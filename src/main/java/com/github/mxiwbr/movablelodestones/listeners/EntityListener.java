package com.github.mxiwbr.movablelodestones.listeners;

import com.github.mxiwbr.movablelodestones.MovableLodestones;
import com.github.mxiwbr.movablelodestones.services.UpdateService;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

/**
 * Listener class for entity events
 */
public class EntityListener implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {

        Player player = event.getPlayer();
        if (player.isOp() && MovableLodestones.newVersionAvailable) {
            UpdateService.sendUpdateMessageToPlayer(player);
        }

    }

}
