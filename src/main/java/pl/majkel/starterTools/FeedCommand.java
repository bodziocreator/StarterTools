package pl.majkel.starterTools;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FeedCommand implements CommandExecutor {

    private Main plugin;
    public FeedCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(!(sender instanceof Player p)) {
            sender.sendMessage(ChatColor.RED + "Komenda tylko dla graczy!!");
            return true;
        }

        if(!p.hasPermission("startertools.feed")) {
            p.sendMessage(plugin.getMessage("messages.no-permission", "&cNie masz permisji do tej komendy!"));
            return true;
        }

        p.setFoodLevel(20);
        p.setSaturation(20);

        String message = plugin.getConfig().getString("feed.message","&a&l» &rZostales &6nakarmiony&r!");
        p.sendMessage(ChatColor.translateAlternateColorCodes('&', message));

        return true;

    }
}
