package pl.majkel.starterTools;

import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getLogger().info("Plugin StarterTools zostal wloczony");
        getServer().getPluginManager().registerEvents(new onJoinEvent(this), this);
        getCommand("ping").setExecutor(new PingCommand(this));
        getCommand("heal").setExecutor(new HealCommand(this));
        getCommand("feed").setExecutor(new FeedCommand(this));


    }

    @Override
    public void onDisable() {
        getLogger().info("Plugin StarterTools zostal wyloczony");
    }

    public String getMessage(String path, String defaultMessage) {
        return ChatColor.translateAlternateColorCodes('&',
                getConfig().getString(path, defaultMessage));
    }
}

