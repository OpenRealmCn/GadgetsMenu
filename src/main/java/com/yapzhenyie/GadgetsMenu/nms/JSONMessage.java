package com.yapzhenyie.GadgetsMenu.nms;

import com.google.gson.stream.JsonWriter;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.IJSONMessage;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.entity.Player;

public class JSONMessage implements IJSONMessage {
   private List<JSONMessage.MessagePart> messageParts = new ArrayList<>();

   public JSONMessage(String firstPartText) {
      this.messageParts.add(new JSONMessage.MessagePart(firstPartText));
   }

   public JSONMessage openFile(String path) {
      this.onClick("open_file", path);
      return this;
   }

   public JSONMessage openLink(String url) {
      this.onClick("open_url", url);
      return this;
   }

   public JSONMessage suggestCommand(String command) {
      this.onClick("suggest_command", command);
      return this;
   }

   public JSONMessage runCommand(String command) {
      this.onClick("run_command", command);
      return this;
   }

   public JSONMessage showText(String text) {
      this.onHover("show_text", text);
      return this;
   }

   public JSONMessage showText(List<String> text) {
      this.onHover("show_text", String.join("\n", text));
      return this;
   }

   public JSONMessage then(Object obj) {
      this.messageParts.add(new JSONMessage.MessagePart(obj.toString()));
      return this;
   }

   @Override
   public String toJSONString() {
      StringWriter stringWriter = new StringWriter();
      JsonWriter json = new JsonWriter(stringWriter);

      try {
         if (this.messageParts.size() == 1) {
            this.latest().writeJson(json);
         } else {
            json.beginObject().name("text").value("").name("extra").beginArray();

            for (JSONMessage.MessagePart part : this.messageParts) {
               part.writeJson(json);
            }

            json.endArray().endObject();
         }
      } catch (IOException e) {
         throw new RuntimeException("Invalid message");
      }

      return stringWriter.toString();
   }

   @Override
   public void send(Player player) {
      Object packet = null;

      try {
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_19_R1)) {
            packet = ReflectionUtils.getConstructor(
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("ClientboundSystemChatPacket", "network.protocol.game"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("IChatBaseComponent", "network.chat"),
                  boolean.class
               )
               .newInstance(
                  ReflectionUtils.invokeMethod(
                     null, ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("IChatBaseComponent$ChatSerializer", "network.chat"), "a", this.toJSONString()
                  ),
                  false
               );
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_16_R1)) {
            packet = ReflectionUtils.getConstructor(
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutChat", "network.protocol.game"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("IChatBaseComponent", "network.chat"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("ChatMessageType", "network.chat"),
                  UUID.class
               )
               .newInstance(
                  ReflectionUtils.invokeMethod(
                     null, ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("IChatBaseComponent$ChatSerializer", "network.chat"), "a", this.toJSONString()
                  ),
                  ReflectionUtils.invokeMethod(
                     null, ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("ChatMessageType", "network.chat"), "valueOf", "CHAT"
                  ),
                  UUID.randomUUID()
               );
         } else {
            packet = ReflectionUtils.getConstructor(
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutChat"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("IChatBaseComponent")
               )
               .newInstance(
                  ReflectionUtils.invokeMethod(
                     null, ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("IChatBaseComponent$ChatSerializer"), "a", this.toJSONString()
                  )
               );
         }
      } catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
         e.printStackTrace();
      }

      ReflectionUtils.sendPacket(player, packet);
   }

   private void onClick(String name, String data) {
      JSONMessage.MessagePart latest = this.latest();
      latest.clickActionName = name;
      latest.clickActionData = data;
   }

   private void onHover(String name, String data) {
      JSONMessage.MessagePart latest = this.latest();
      latest.hoverActionName = name;
      latest.hoverActionData = data;
   }

   private JSONMessage.MessagePart latest() {
      return this.messageParts.get(this.messageParts.size() - 1);
   }

   private static class MessagePart {
      private static final Pattern HEX_COLOR_PATTERN = Pattern.compile("(§)[Xx](§[0-9A-Fa-f]){6}");
      public String clickActionName = null;
      public String clickActionData = null;
      public String hoverActionName = null;
      public String hoverActionData = null;
      public final String text;

      public MessagePart(String text) {
         this.text = text;
      }

      public JsonWriter writeJson(JsonWriter json) throws IOException {
         json = this.constructText(json);
         if (this.clickActionName != null && this.clickActionData != null) {
            json.name("clickEvent").beginObject().name("action").value(this.clickActionName).name("value").value(this.clickActionData).endObject();
         }

         if (this.hoverActionName != null && this.hoverActionData != null) {
            json.name("hoverEvent").beginObject().name("action").value(this.hoverActionName).name("value").value(this.hoverActionData).endObject();
         }

         return json.endObject();
      }

      public JsonWriter constructText(JsonWriter json) throws IOException {
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_16_R1) && HEX_COLOR_PATTERN.matcher(this.text).find()) {
            int start = 0;
            int end = 0;
            boolean init = true;
            Matcher m = HEX_COLOR_PATTERN.matcher(this.text);

            while (m.find()) {
               String colorPattern = m.group();
               start = m.start();
               if (!init) {
                  json.name("text").value(this.text.substring(end, start)).endObject();
               }

               end = m.end();
               if (init) {
                  if (start > 0) {
                     json.beginObject().name("text").value(this.text.substring(0, start));
                  } else {
                     json.beginObject().name("text").value("");
                  }

                  init = false;
                  json.name("extra").beginArray();
               }

               String strColored = "#" + colorPattern.replaceFirst("(§)[Xx]", "").replace("§", "");
               json.beginObject().name("color").value(strColored);
            }

            json.name("text").value(this.text.substring(end)).endObject();
            json.endArray();
            return json;
         } else {
            return json.beginObject().name("text").value(this.text);
         }
      }
   }
}
