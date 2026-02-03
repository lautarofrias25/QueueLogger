package com.tfi.queuelogger.listeners;

import com.tfi.queuelogger.HashUtil;
import com.tfi.queuelogger.QueueLogger;
import com.tfi.queuelogger.QueueManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinListener implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        QueueManager.enqueue(event.getPlayer());
        QueueManager.tryPromote();
    }
}
