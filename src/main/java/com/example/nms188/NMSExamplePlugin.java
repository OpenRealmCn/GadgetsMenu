package com.example.nms188;

import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.MinecraftServer;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Minimal plugin proving the CodeMC NMS dependency resolves against 1.8.8.
 * {@code /nmsinfo} reads server identity straight from net.minecraft.server.v1_8_R3.
 */
public final class NMSExamplePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("NMSExamplePlugin enabled on " + Bukkit.getVersion());
        // Touch the NMS class at enable time so a broken compile-only coordinate
        // fails loudly here instead of at first command use.
        MinecraftServer server = MinecraftServer.getServer();
        getLogger().info("Linked NMS " + MinecraftServer.class.getName()
                + " -> server name '" + server.getName() + "'");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("nmsinfo")) {
            return false;
        }

        MinecraftServer server = MinecraftServer.getServer();
        sender.sendMessage("NMS class: " + MinecraftServer.class.getName());
        sender.sendMessage("Server name: " + server.getName());
        sender.sendMessage("MOTD: " + server.getMotd());
        sender.sendMessage("Version: " + server.getVersion());

        if (sender instanceof Player player) {
            EntityPlayer handle = ((CraftPlayer) player).getHandle();
            sender.sendMessage("Handle: " + handle.getClass().getName());
            sender.sendMessage("Ping: " + handle.ping);
        }
        return true;
    }
}
