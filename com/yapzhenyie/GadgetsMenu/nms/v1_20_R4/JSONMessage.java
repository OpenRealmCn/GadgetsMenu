package com.yapzhenyie.GadgetsMenu.nms.v1_20_R4;

import com.yapzhenyie.GadgetsMenu.nms.interfaces.IJSONMessage;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.ClickEvent.Action;
import org.bukkit.entity.Player;

public class JSONMessage implements IJSONMessage {
   private List<JSONMessage.MessagePart> messageParts = new ArrayList<>();

   public JSONMessage(String firstPartText) {
      this.messageParts.add(new JSONMessage.MessagePart(firstPartText));
   }

   public JSONMessage openFile(String path) {
      this.onClick(Action.OPEN_FILE, path);
      return this;
   }

   public JSONMessage openLink(String url) {
      this.onClick(Action.OPEN_URL, url);
      return this;
   }

   public JSONMessage suggestCommand(String command) {
      this.onClick(Action.SUGGEST_COMMAND, command);
      return this;
   }

   public JSONMessage runCommand(String command) {
      this.onClick(Action.RUN_COMMAND, command);
      return this;
   }

   public JSONMessage showText(String text) {
      this.onHover(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT, text);
      return this;
   }

   public JSONMessage showText(List<String> text) {
      this.onHover(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT, String.join("\n", text));
      return this;
   }

   public JSONMessage then(Object obj) {
      this.messageParts.add(new JSONMessage.MessagePart(obj.toString()));
      return this;
   }

   @Override
   public String toJSONString() {
      return "";
   }

   public List<BaseComponent> build() {
      List<BaseComponent> json = new ArrayList<>();

      try {
         if (this.messageParts.size() == 1) {
            TextComponent com = new TextComponent();
            this.latest().writeJson(com);
            json.add(com);
         } else {
            for (JSONMessage.MessagePart part : this.messageParts) {
               TextComponent com = new TextComponent();
               part.writeJson(com);
               json.add(com);
            }
         }

         return json;
      } catch (IOException e) {
         throw new RuntimeException("Invalid message");
      }
   }

   @Override
   public void send(Player player) {
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R4)) {
         player.spigot().sendMessage(ChatMessageType.CHAT, this.build().toArray(new BaseComponent[0]));
      }
   }

   private void onClick(Action action, String data) {
      JSONMessage.MessagePart latest = this.latest();
      latest.clickActionName = action;
      latest.clickActionData = data;
   }

   private void onHover(net.md_5.bungee.api.chat.HoverEvent.Action action, String data) {
      JSONMessage.MessagePart latest = this.latest();
      latest.hoverActionName = action;
      latest.hoverActionData = data;
   }

   private JSONMessage.MessagePart latest() {
      return this.messageParts.get(this.messageParts.size() - 1);
   }

   private static class MessagePart {
      public Action clickActionName = null;
      public String clickActionData = null;
      public net.md_5.bungee.api.chat.HoverEvent.Action hoverActionName = null;
      public String hoverActionData = null;
      public final String text;

      public MessagePart(String text) {
         this.text = text;
      }

      public TextComponent writeJson(TextComponent component) throws IOException {
         component.setText(ChatUtil.format(this.text));
         if (this.clickActionName != null && this.clickActionData != null) {
            component.setClickEvent(new ClickEvent(this.clickActionName, ChatUtil.format(this.clickActionData)));
         }

         if (this.hoverActionName != null && this.hoverActionData != null) {
            component.setHoverEvent(new HoverEvent(this.hoverActionName, new ComponentBuilder(ChatUtil.format(this.hoverActionData)).create()));
         }

         return component;
      }
   }
}
