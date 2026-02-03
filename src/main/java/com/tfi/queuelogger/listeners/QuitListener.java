package com.tfi.queuelogger.listeners;
import com.tfi.queuelogger.HashUtil;
import com.tfi.queuelogger.QueueLogger;
import com.tfi.queuelogger.QueueManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class QuitListener implements Listener {

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        if (QueueManager.isQueued(event.getPlayer())) {
            QueueManager.abandon(event.getPlayer());
        } else {
            String hash = HashUtil.hash(event.getPlayer().getUniqueId().toString());
            QueueLogger.log(hash, "left", null);
            QueueManager.tryPromote();
        }
    }
}
