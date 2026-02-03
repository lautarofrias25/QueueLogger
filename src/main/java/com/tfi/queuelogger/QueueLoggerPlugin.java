package com.tfi.queuelogger;

import com.tfi.queuelogger.listeners.QuitListener;
import com.tfi.queuelogger.listeners.JoinListener;
import com.tfi.queuelogger.listeners.PreLoginListener;
import org.bukkit.plugin.java.JavaPlugin;


public class QueueLoggerPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        try {
            QueueLogger.init(this);
        } catch (Exception e) {
            getLogger().severe("No se pudo inicializar el logger");
            e.printStackTrace();
        }


        getServer().getPluginManager().registerEvents(new PreLoginListener(), this);
        getServer().getPluginManager().registerEvents(new JoinListener(), this);
        getServer().getPluginManager().registerEvents(new QuitListener(), this);


        getLogger().info("QueueLogger habilitado con sistema de cola");
    }
}