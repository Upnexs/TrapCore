package dev.upnexs.trapcore;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public final class TrapCore extends JavaPlugin {
    @Override
    public void onEnable() {
        getLogger().info("TrapCore enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("TrapCore disabled.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("trap")) return false;
        sender.sendMessage("§aTrapCore §7v" + getDescription().getVersion() + " §ais running.");
        return true;
    }
}
