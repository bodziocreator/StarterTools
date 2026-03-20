package pl.majkel.starterTools;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public class PingCommand implements CommandExecutor {

    private final Main plugin;
    public PingCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Komenda tylko dla graczy!!");
            return true;
        }
        Player p = (Player) sender;

        int ping = p.getPing();

        int goodMax = plugin.getConfig().getInt("ping.good-max");

        String pingColor;

        if (ping <= goodMax) {
            pingColor = plugin.getConfig().getString("ping.colors.good");
        }else {
            pingColor = plugin.getConfig().getString("ping.colors.bad");
        }
        String message = plugin.getConfig().getString("ping.message", "&6Twoj &rping: {color}{ping}")
                .replace("{color}", pingColor)
                .replace("{ping}", String.valueOf(ping));

        p.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
        return true;
    }
}
