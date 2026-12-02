package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import java.util.List;
import java.util.UUID;
import org.bukkit.event.HandlerList;

public class GadgetMagic9Ball extends Gadget {
   private static List<String> messages = FileManager.getGadgetsFile().getStringList("Gadgets.Fun And Games.Types.Magic 9 Ball.Messages");

   public GadgetMagic9Ball(UUID uuid) {
      super(uuid, GadgetType.MAGIC_9_BALL);
   }

   @Override
   public void onClick() {
      this.getPlayer().sendMessage(ChatUtil.format(messages.get(GadgetsMenu.random().nextInt(messages.size()))));
   }

   @Override
   public void onUpdate() {
   }

   @Override
   public void onClear() {
      HandlerList.unregisterAll(this);
   }
}
