package com.yapzhenyie.GadgetsMenu.command.mysteryboxes;

import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import java.util.Arrays;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public abstract class SubCommand {
   private String usage;
   private String description;
   private String hoverText;
   private String permission;
   private String[] aliases;
   private boolean canConsoleUse;

   public SubCommand(String usage, String description, String hoverText, String permission, String[] aliases, boolean canConsoleUse) {
      this.usage = usage;
      this.description = description;
      this.hoverText = hoverText;
      this.permission = permission;
      this.aliases = aliases;
      this.canConsoleUse = canConsoleUse;
   }

   public String getUsage() {
      return this.usage;
   }

   public String getDescription() {
      return this.description;
   }

   public String getHoverText() {
      return this.hoverText == null ? this.description : this.hoverText;
   }

   public String getPermission() {
      return this.permission;
   }

   public String[] getAliases() {
      return this.aliases;
   }

   public boolean canConsoleUse() {
      return this.canConsoleUse;
   }

   public boolean contains(String arg0) {
      return Arrays.asList(this.aliases) == null ? false : Arrays.asList(this.aliases).contains(arg0.toLowerCase());
   }

   protected abstract void onCommandPlayer(Player var1, String[] var2);

   protected abstract void onOtherCommandSender(CommandSender var1, String[] var2);

   protected void notAllowed(CommandSender sender) {
      MessageType.NOT_ALLOWED_FROM_CONSOLE.send(sender);
   }
}
