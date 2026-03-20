package pl.majkel.starterTools;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public class HealCommand implements CommandExecutor {

    private final Main plugin;
    public HealCommand(Main plugin) {
        this.plugin = plugin;
    }
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args){
        if(!(sender instanceof Player p)) {
            sender.sendMessage(ChatColor.RED + "Komenda tylko dla graczy!!");
            return true;
        }

        if(!p.hasPermission("startertools.heal")) {
            p.sendMessage(plugin.getMessage("messages.no-permission", "&cNie masz permisji do tej komendy!"));
            return true;
        }
        double currentHP = p.getHealth();
        double maxHP =p.getMaxHealth();
        int healedHP = (int) maxHP - (int)currentHP;

        p.setHealth(maxHP);
        String message = plugin.getConfig().getString("heal.message","&a&o» &rZostales &6wyleczony o &a{healedHP} !")
                .replace("{healedHP}", String.valueOf(healedHP));
        p.sendMessage(ChatColor.translateAlternateColorCodes('&', message));


        return true;
    }
}
