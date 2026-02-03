package com.tfi.queuelogger;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.LinkedList;

public class QueueManager {

    private static final int MAX_ACTIVE = 10;
    private static final int MAX_QUEUE = 5;

    private static final LinkedList<QueueEntry> queue = new LinkedList<>();

    /* ======== Modelo de entrada a cola ======== */
    public static synchronized boolean canEnterQueue() {
        return queue.size() < MAX_QUEUE;
    }

    public static synchronized void enqueue(Player player) {
        QueueEntry entry = new QueueEntry(player, System.currentTimeMillis());
        queue.add(entry);
        QueueLogger.log(entry.hash, "enqueued", queue.size());
    }

    /* ======== Promoción a servicio ======== */
    public static synchronized void tryPromote() {
        while (Bukkit.getOnlinePlayers().size() < MAX_ACTIVE && !queue.isEmpty()) {
            QueueEntry entry = queue.poll();
            if (entry != null && entry.player.isOnline()) {
                long waitTime = System.currentTimeMillis() - entry.enqueueTimestamp;
                QueueLogger.log(entry.hash, "dequeued", 0);
                QueueLogger.log(entry.hash, "joined", 0);
            }
        }
        refreshPositions();
    }

    /* ======== Abandono ======== */
    public static synchronized boolean abandon(Player player) {
        for (QueueEntry entry : queue) {
            if (entry.player.equals(player)) {
                queue.remove(entry);
                QueueLogger.log(entry.hash, "abandoned", -1);
                refreshPositions();
                return true;
            }
        }
        return false;
    }

    /* ======== Utilidades ======== */
    public static synchronized boolean isQueued(Player player) {
        return queue.stream().anyMatch(e -> e.player.equals(player));
    }


    private static synchronized void refreshPositions() {
        int pos = 1;
        for (QueueEntry entry : queue) {
            QueueLogger.log(entry.hash, "queue_update", pos);
            pos++;
        }
    }

    /* ======== Entrada de cola ======== */
    static class QueueEntry {
        Player player;
        String hash;
        long enqueueTimestamp;


        QueueEntry(Player player, long ts) {
            this.player = player;
            this.hash = HashUtil.hash(player.getUniqueId().toString());
            this.enqueueTimestamp = ts;
        }
    }
}