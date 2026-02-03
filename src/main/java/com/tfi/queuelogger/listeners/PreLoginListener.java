package com.tfi.queuelogger.listeners;

import com.tfi.queuelogger.HashUtil;
import com.tfi.queuelogger.QueueLogger;
import com.tfi.queuelogger.QueueManager;
import net.kyori.adventure.text.Component;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;

public class PreLoginListener implements Listener {

    @EventHandler
    public void onPreLogin(AsyncPlayerPreLoginEvent event) {
        String hash = HashUtil.hash(event.getUniqueId().toString());

        if (!QueueManager.canEnterQueue()) {
            event.disallow(AsyncPlayerPreLoginEvent.Result.KICK_FULL, Component.text("Cola llena, intentá más tarde"));
            QueueLogger.log(hash, "rejected", null);
        }
    }
}
