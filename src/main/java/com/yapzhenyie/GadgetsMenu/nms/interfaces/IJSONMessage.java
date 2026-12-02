package com.yapzhenyie.GadgetsMenu.nms.interfaces;

import java.util.List;
import org.bukkit.entity.Player;

public interface IJSONMessage {
   IJSONMessage openFile(String var1);

   IJSONMessage openLink(String var1);

   IJSONMessage suggestCommand(String var1);

   IJSONMessage runCommand(String var1);

   IJSONMessage showText(String var1);

   IJSONMessage showText(List<String> var1);

   IJSONMessage then(Object var1);

   String toJSONString();

   void send(Player var1);
}
