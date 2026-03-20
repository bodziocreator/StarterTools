package pl.majkel.starterTools;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class onJoinEvent implements Listener {

    private final JavaPlugin plugin;

    public onJoinEvent(JavaPlugin plugin) {
        this.plugin = plugin;
    }
    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player p = e.getPlayer();

        String JoinMessage = plugin.getConfig().getString("join-message");

        if(JoinMessage != null) {
            JoinMessage = JoinMessage.replace("{PLAYER}", p.getName());
            JoinMessage = ChatColor.translateAlternateColorCodes('&', JoinMessage);
            e.setJoinMessage(JoinMessage);

        }


    }
}
