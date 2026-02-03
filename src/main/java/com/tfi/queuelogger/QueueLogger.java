package com.tfi.queuelogger;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class QueueLogger {

    private static File file;

    public static void init(JavaPlugin plugin) throws IOException {
        file = new File(plugin.getDataFolder(), "data.csv");
        if (!file.exists()) {
            plugin.getDataFolder().mkdirs();
            file.createNewFile();
            write("player_hash,event,timestamp,queue_position,online_count");
        }
    }

    public static synchronized void log(String hash, String event, Integer queuePos) {
        String line = String.format(
                "%s,%s,%d,%s,%d",
                hash,
                event,
                System.currentTimeMillis(),
                queuePos == null ? "" : queuePos,
                Bukkit.getOnlinePlayers().size()
        );
        write(line);
    }

    private static void write(String line) {
        try (FileWriter fw = new FileWriter(file, true)) {
            fw.write(line + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}