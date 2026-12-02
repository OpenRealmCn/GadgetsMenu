package com.yapzhenyie.GadgetsMenu.utils.parser;

import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

public class CommandParser {
   private static final String ATTRIBUTE_PREFIX = "--";
   private final CommandSender sender;
   private final String[] arguments;
   private final HashMap<String, String> ATTRIBUTES;

   public CommandParser(CommandSender sender, String[] arguments) {
      this.sender = sender;
      this.arguments = arguments;
      this.ATTRIBUTES = new LinkedHashMap<>();
      this.serializeAttributes(this.arguments);
   }

   public CommandSender getSender() {
      return this.sender;
   }

   public String[] getArguments() {
      return this.arguments;
   }

   @NotNull
   public @Unmodifiable Map<String, String> getAttributes() {
      return ImmutableMap.copyOf(this.ATTRIBUTES);
   }

   private void serializeAttributes(String[] arguments) {
      String attrKey = "";
      String attrValue = "";
      boolean isMultiArgumentValue = false;
      boolean shouldContinue = false;
      String currValue = null;
      int valStartingIndex = -1;

      for (int index = 0; index < arguments.length; index++) {
         String argument = arguments[index];
         if (shouldContinue || argument.startsWith("--")) {
            valStartingIndex = argument.indexOf("=");
            if (!shouldContinue) {
               attrKey = argument.substring(2, valStartingIndex == -1 ? argument.length() : valStartingIndex);
            }

            if (shouldContinue || valStartingIndex != -1) {
               currValue = shouldContinue ? argument : argument.substring(valStartingIndex + 1);
               int endIndexOccurrence = currValue.endsWith("\"") ? currValue.length() - 1 : currValue.length();
               if (shouldContinue) {
                  attrValue = attrValue + " " + currValue.substring(0, endIndexOccurrence);
               } else {
                  attrValue = currValue.substring(currValue.startsWith("\"") ? 1 : 0, endIndexOccurrence);
               }

               shouldContinue = (isMultiArgumentValue || currValue.startsWith("\"")) && !currValue.endsWith("\"");
               if (!isMultiArgumentValue && shouldContinue) {
                  isMultiArgumentValue = true;
               }
            }

            if (!isMultiArgumentValue || shouldContinue && index != arguments.length - 1) {
               if (!isMultiArgumentValue) {
                  this.ATTRIBUTES.put(attrKey, attrValue);
                  attrValue = "";
               }
            } else {
               this.ATTRIBUTES.put(attrKey, attrValue);
               attrValue = "";
               isMultiArgumentValue = false;
            }
         }
      }
   }
}
