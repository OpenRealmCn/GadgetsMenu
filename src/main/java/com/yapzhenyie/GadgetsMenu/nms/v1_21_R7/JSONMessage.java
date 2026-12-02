package com.yapzhenyie.GadgetsMenu.nms.v1_21_R7;

import com.yapzhenyie.GadgetsMenu.nms.interfaces.IJSONMessage;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.ClickEvent.Action;
import org.bukkit.entity.Player;

public class JSONMessage implements IJSONMessage {
   private final List<JSONMessage.MessagePart> messageParts = new ArrayList<>();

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
      if (this.messageParts.size() == 1) {
         json.add(this.messageParts.get(0).toComponent());
      } else {
         for (JSONMessage.MessagePart part : this.messageParts) {
            json.add(part.toComponent());
         }
      }

      return json;
   }

   @Override
   public void send(Player player) {
      player.spigot().sendMessage(ChatMessageType.CHAT, this.build().toArray(new BaseComponent[0]));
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
      private static final Pattern HEX_COLOR_PATTERN = Pattern.compile("\\{#([A-Fa-f0-9]{6})\\}");
      public Action clickActionName;
      public String clickActionData;
      public net.md_5.bungee.api.chat.HoverEvent.Action hoverActionName;
      public String hoverActionData;
      public final String text;

      public MessagePart(String text) {
         this.text = text;
      }

      public TextComponent toComponent() {
         TextComponent component = new TextComponent();

         for (BaseComponent bc : parseFancy(this.text)) {
            component.addExtra(bc);
         }

         if (this.clickActionName != null && this.clickActionData != null) {
            component.setClickEvent(new ClickEvent(this.clickActionName, ChatUtil.translateLegacy(this.clickActionData)));
         }

         if (this.hoverActionName != null && this.hoverActionData != null) {
            List<BaseComponent> hoverComps = parseFancy(this.hoverActionData);
            component.setHoverEvent(new HoverEvent(this.hoverActionName, hoverComps.toArray(new BaseComponent[0])));
         }

         return component;
      }

      private static List<BaseComponent> parseFancy(String input) {
         List<BaseComponent> result = new ArrayList<>();
         Matcher m = HEX_COLOR_PATTERN.matcher(input);
         int index = 0;
         ChatColor currentHex = null;

         while (m.find()) {
            if (m.start() > index) {
               String chunk = input.substring(index, m.start());
               appendLegacyChunk(result, chunk, currentHex);
            }

            currentHex = safeHex(m.group(1));
            index = m.end();
         }

         if (index < input.length()) {
            String chunk = input.substring(index);
            appendLegacyChunk(result, chunk, currentHex);
         }

         if (result.isEmpty()) {
            appendLegacyChunk(result, input, null);
         }

         if (result.isEmpty()) {
            result.add(new TextComponent(""));
         }

         return result;
      }

      private static void appendLegacyChunk(List<BaseComponent> target, String chunk, ChatColor overlayHex) {
         if (chunk != null && !chunk.isEmpty()) {
            BaseComponent[] comps = TextComponent.fromLegacyText(ChatUtil.translateLegacy(chunk));
            if (overlayHex != null) {
               for (BaseComponent c : comps) {
                  if (getColorRaw(c) == null) {
                     c.setColor(overlayHex);
                  }
               }
            }

            for (BaseComponent c : comps) {
               target.add(c);
            }
         }
      }

      private static ChatColor safeHex(String hex) {
         String h = hex.startsWith("#") ? hex : "#" + hex;

         try {
            return ChatColor.of(h);
         } catch (Exception e) {
            return ChatColor.WHITE;
         }
      }

      private static ChatColor getColorRaw(BaseComponent c) {
         try {
            Method m = BaseComponent.class.getMethod("getColorRaw");
            Object v = m.invoke(c);
            return (ChatColor)v;
         } catch (Throwable ignore) {
            return ChatColor.WHITE;
         }
      }
   }
}
