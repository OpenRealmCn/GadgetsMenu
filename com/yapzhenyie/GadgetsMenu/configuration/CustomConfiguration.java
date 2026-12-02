package com.yapzhenyie.GadgetsMenu.configuration;

import com.google.common.base.Charsets;
import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;

public class CustomConfiguration extends YamlConfiguration {
   private Map<String, List<String>> comments = null;
   private boolean newLineAfterHeader = false;
   private boolean newLinePerKey = false;

   private CustomConfiguration() {
      this.comments = new LinkedHashMap<>();
   }

   public void addDefault(String path, Object defaultValue, String... comments) {
      if (!this.contains(path)) {
         this.set(path, defaultValue, comments);
      }
   }

   public ConfigurationSection createSection(String path, String... comments) {
      if (path != null && comments != null && comments.length > 0) {
         List<String> commentsList = new ArrayList<>();

         for (String comment : comments) {
            if (comment != null) {
               commentsList.add(comment);
            } else {
               commentsList.add("");
            }
         }

         this.comments.put(path, commentsList);
      }

      return super.createSection(path);
   }

   public void addDefault(String path, Object value) {
      if (!this.contains(path)) {
         this.set(path, value);
      }
   }

   public void load(File file) throws IOException, InvalidConfigurationException {
      super.load(file);
      BufferedReader configReader = null;
      List<String> configLines = new ArrayList<>();

      try {
         configReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8));

         String configReadLine;
         while ((configReadLine = configReader.readLine()) != null) {
            configLines.add(configReadLine);
         }
      } finally {
         if (configReader != null) {
            configReader.close();
         }
      }

      boolean hasHeader = configLines.size() < 2 || !trim(configLines.get(1)).isEmpty();
      String firstComment = null;
      boolean secondComment = false;
      boolean hasFirstComment = false;
      Map<String, List<String>> configComments = new LinkedHashMap<>();

      for (int lineIndex = 0; lineIndex < configLines.size(); lineIndex++) {
         String configLine = configLines.get(lineIndex);
         String trimmedLine = trimPrefixSpaces(configLine);
         if (trimmedLine.startsWith("#") && lineIndex >= 0 && lineIndex <= 10 && !secondComment) {
            if (lineIndex == 0) {
               hasFirstComment = true;
            }

            if (!hasFirstComment) {
               continue;
            }

            String configKey = getPathToComment(configLines, lineIndex, configLine);
            if (firstComment == null) {
               firstComment = configKey;
               continue;
            }

            if (firstComment.equals(configKey)) {
               continue;
            }

            secondComment = true;
         }

         if (trimmedLine.startsWith("#") && (lineIndex > 0 || !hasHeader)) {
            String configKey = getPathToComment(configLines, lineIndex, configLine);
            if (configKey != null) {
               List<String> keyComments = configComments.get(configKey);
               if (keyComments == null) {
                  keyComments = new ArrayList<>();
               }

               keyComments.add(trimmedLine.substring(trimmedLine.startsWith("# ") ? 2 : 1));
               configComments.put(configKey, keyComments);
            }
         }
      }

      this.comments = configComments;
   }

   public void load(File file, boolean loadComments) throws IOException, InvalidConfigurationException {
      if (loadComments) {
         this.load(file);
      } else {
         super.load(file);
      }
   }

   public void save(File file) throws IOException {
      super.save(file);
      List<String> configContent = new ArrayList<>();
      BufferedReader configReader = null;

      try {
         configReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8));

         String configReadLine;
         while ((configReadLine = configReader.readLine()) != null) {
            configContent.add(configReadLine);
         }
      } finally {
         if (configReader != null) {
            configReader.close();
         }
      }

      BufferedWriter configWriter = null;
      boolean isHeaderCommentInserted = false;

      try {
         configWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), Charsets.UTF_8));
         configWriter.write("");

         for (int lineIndex = 0; lineIndex < configContent.size(); lineIndex++) {
            String configLine = configContent.get(lineIndex);
            String trimmedLine = trimPrefixSpaces(configLine);
            String configKey = null;
            if (!trimmedLine.startsWith("#") && configLine.contains(":")) {
               configKey = getPathToKey(configContent, lineIndex, configLine);
               if (!isHeaderCommentInserted) {
                  isHeaderCommentInserted = true;
               }
            }

            if (configKey != null && this.comments.containsKey(configKey)) {
               int numOfSpaces = getPrefixSpaceCount(configLine);
               String spacePrefix = "";

               for (int i = 0; i < numOfSpaces; i++) {
                  spacePrefix = spacePrefix + " ";
               }

               List<String> configComments = this.comments.get(configKey);
               if (configComments != null) {
                  for (String comment : configComments) {
                     configWriter.append(spacePrefix).append("# ").append(comment);
                     configWriter.newLine();
                  }
               }
            } else if (!isHeaderCommentInserted && configKey == null && configLine.startsWith("#")) {
               configWriter.append(configLine);
               configWriter.newLine();
            }

            if (configLine.startsWith("# Storages: 'file' or 'mysql'.")) {
               configLine = "# Storages: 'sqlite' or 'mysql'.";
            }

            if (!trimmedLine.startsWith("#")) {
               configWriter.append(configLine);
               configWriter.newLine();
            }

            boolean isComment = trimmedLine.startsWith("#");
            if (this.newLineAfterHeader && lineIndex == 0 && isComment) {
               configWriter.newLine();
            } else if (this.newLinePerKey && lineIndex < configContent.size() - 1 && !isComment) {
               String nextConfigLine = configContent.get(lineIndex + 1);
               if (nextConfigLine != null && !nextConfigLine.startsWith(" ") && !nextConfigLine.startsWith("'") && !nextConfigLine.startsWith("-")) {
                  configWriter.newLine();
               }
            }
         }
      } finally {
         if (configWriter != null) {
            configWriter.close();
         }
      }
   }

   public void set(String key, Object value, String... comments) {
      if (value != null) {
         if (comments != null) {
            if (comments.length > 0) {
               List<String> commentsList = new ArrayList<>();

               for (String comment : comments) {
                  if (comment != null) {
                     commentsList.add(comment);
                  } else {
                     commentsList.add("");
                  }
               }

               this.comments.put(key, commentsList);
            } else {
               this.comments.remove(key);
            }
         }
      } else {
         this.comments.remove(key);
      }

      super.set(key, value);
   }

   public static CustomConfiguration loadConfiguration(File file) {
      CustomConfiguration config = new CustomConfiguration();

      try {
         config.load(file);
      } catch (FileNotFoundException var4) {
      } catch (IOException e) {
         LoggerManager.printLog(LoggerManager.LogLevel.SEVERE, "Cannot load " + file, e);
      } catch (InvalidConfigurationException e) {
         File broken = new File(file.getAbsolutePath().replace(".yml", "") + ".broken." + System.currentTimeMillis() + ".yml");
         file.renameTo(broken);
         LoggerManager.printLog(
            LoggerManager.LogLevel.SEVERE, "The file " + file.getName() + " is broken, it has been renamed to " + broken.getName(), e.getCause()
         );
      }

      return config;
   }

   private static String getPathToComment(List<String> configContents, int lineIndex, String configLine) {
      if (configContents != null && lineIndex >= 0 && lineIndex < configContents.size() - 1 && configLine != null) {
         String trimmedConfigLine = trimPrefixSpaces(configLine);
         if (trimmedConfigLine.startsWith("#")) {
            int currentIndex = lineIndex;

            while (currentIndex < configContents.size() - 1) {
               String currentLine = configContents.get(++currentIndex);
               String trimmedCurrentLine = trimPrefixSpaces(currentLine);
               if (!trimmedCurrentLine.startsWith("#")) {
                  if (trimmedCurrentLine.contains(":")) {
                     return getPathToKey(configContents, currentIndex, currentLine);
                  }
                  break;
               }
            }
         }
      }

      return null;
   }

   private static String getPathToKey(List<String> configContents, int lineIndex, String configLine) {
      if (configContents != null
         && lineIndex >= 0
         && lineIndex < configContents.size()
         && configLine != null
         && !configLine.startsWith("#")
         && configLine.contains(":")) {
         int spacesBeforeKey = getPrefixSpaceCount(configLine);
         String key = trimPrefixSpaces(configLine.substring(0, configLine.indexOf(58)));
         if (spacesBeforeKey > 0) {
            int currentIndex = lineIndex;
            int previousSpacesBeforeCurrentLine = -1;
            boolean atZeroSpaces = false;

            while (currentIndex > 0) {
               String currentLine = configContents.get(--currentIndex);
               int spacesBeforeCurrentLine = getPrefixSpaceCount(currentLine);
               if (trim(currentLine).isEmpty()) {
                  break;
               }

               if (!trim(currentLine).startsWith("#") && spacesBeforeCurrentLine < spacesBeforeKey && currentLine.contains(":")) {
                  if (spacesBeforeCurrentLine <= 0 && atZeroSpaces) {
                     break;
                  }

                  if (spacesBeforeCurrentLine == 0) {
                     atZeroSpaces = true;
                  }

                  if (previousSpacesBeforeCurrentLine == -1 || spacesBeforeCurrentLine < previousSpacesBeforeCurrentLine) {
                     previousSpacesBeforeCurrentLine = spacesBeforeCurrentLine;
                     key = trimPrefixSpaces(currentLine.substring(0, currentLine.indexOf(":"))) + "." + key;
                  }
               }
            }
         }

         return key;
      } else {
         return null;
      }
   }

   private static int getPrefixSpaceCount(String aString) {
      int spaceCount = 0;
      if (aString != null && aString.contains(" ")) {
         for (char aCharacter : aString.toCharArray()) {
            if (aCharacter != ' ') {
               break;
            }

            spaceCount++;
         }
      }

      return spaceCount;
   }

   private static String trim(String aString) {
      return aString != null ? aString.trim().replace(System.lineSeparator(), "") : "";
   }

   private static String trimPrefixSpaces(String aString) {
      if (aString != null) {
         while (aString.startsWith(" ")) {
            aString = aString.substring(1);
         }
      }

      return aString;
   }
}
