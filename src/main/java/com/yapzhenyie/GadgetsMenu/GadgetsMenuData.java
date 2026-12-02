package com.yapzhenyie.GadgetsMenu;

import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.database.DatabaseStorage;
import com.yapzhenyie.GadgetsMenu.economy.EconomyStorage;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumClickType;
import com.yapzhenyie.GadgetsMenu.utils.EnumEquipType;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;

public class GadgetsMenuData {
   public static final String dateModified = "27 Sep 2026";
   public String configVersion = "1.0.20";
   private String prefix;
   private DatabaseStorage databaseStorage = DatabaseStorage.SQLITE;
   private EconomyStorage economyStorage = EconomyStorage.DEFAULT;
   private boolean checkUpdate = false;
   private boolean autoUpdate = true;
   private String defaultPetName = "Unknown";
   private int maxPetNameCharacters = 16;
   private int defaultMysteryDust = 0;
   private int gadgetSlot = 5;
   private boolean defaultSelfMorphView = true;
   private boolean isSelfMorphViewEnabled = true;
   private boolean isMobDisguiseDamageEnabled = true;
   private boolean showNameForMobDisguise = true;
   private boolean isAutoEquipAfterPurchaseEnabled = true;
   private boolean isAutoEquipOnLootFoundEnabled = true;
   private boolean showParticleEffectToEveryone = true;
   private boolean showCloakEffectToEveryone = true;
   private boolean hideParticleEffectForVanishedPlayer = true;
   private boolean hideCloakEffectForVanishedPlayer = true;
   private EnumEquipType equipCosmeticItemToSlot = EnumEquipType.WARN;
   private boolean syncCosmeticsOnJoin = true;
   private ItemStack menuSelector;
   private String menuItemName;
   private GMaterial menuItemMaterial;
   private List<String> menuItemLore;
   private int menuSelectorSlot = 4;
   private boolean giveMenuSelectorOnJoin = true;
   private EnumClickType menuSelectorClickType = EnumClickType.LEFT_AND_RIGHT;
   private boolean ableToMoveMenuSelector = false;
   private List<String> enabled_worlds;
   private List<String> disabled_commands;
   private String mainMenuGuiName = "Main";
   private String settingsGuiName = "Settings";
   private String itemPurchaseGuiName = "Confirm Purchase";
   private String mysteryVaultGuiName = "Mystery Vault";
   private String confirmOpenMysteryBoxGuiName = "Confirm";
   private String mysteryBoxCraftingGuiName = "Mystery Box Crafting";
   private String giftInventoryGuiName = "Gift Inventory";
   private String sendGiftGuiName = "Online Players";
   private String confirmSendGiftGuiName = "Confirm";
   private String mysteryVaultAnimationsGuiName = "Mystery Vault Animations";
   private String openMultipleBoxesGuiName = "Open Multiple Boxes";
   private String confirmOpenMultipleBoxesGuiName = "Confirm Open Multiple Boxes";
   private boolean isCosmeticItemPurchasable = true;
   private boolean reopenGuiAfterPurchase = true;
   private String cosmeticItemPurchaseCommand = "pex user {PLAYER} add {PERMISSION}";
   private boolean isMysteryBoxesEnabled = true;
   private boolean isMysteryBoxesRewardEnabled = true;
   private boolean isMysteryBoxesRewardAllowAFK = false;
   private List<String> enabledWorldsForMysteryBoxesReward;
   private String foundMysteryBoxLootCommand = "pex user {PLAYER} add {PERMISSION}";
   private boolean isExecuteCommandsWhenBackToMainMenu = false;
   private List<String> backToMainMenuCustomCommands;
   private boolean isLibsDisguiseEnable = false;
   private boolean isIDisguiseEnable = false;
   private boolean isItemCostDiscountEnabled = true;
   private boolean isCosmeticItemDiscountEnabled = true;
   private boolean isCraftingMysteryBoxDiscountEnabled = true;
   private boolean isFillEmptySlotWithItemEnable = false;
   private ItemStack fillEmptySlotItemStack = ItemUtils.item(null, "&8", EnumMaterial.BLACK_STAINED_GLASS_PANE, 15, null);
   private boolean isCooldownInActionBar = true;
   private String remainCooldownBlock;
   private String retainCooldownBlock;
   private int amountOfCooldownBlocks = 100;
   private String cooldownMessage;

   public void initData() {
      String dStorage = FileManager.getConfigFile().getString("Player-Data.Storage");
      if (dStorage != null) {
         if (dStorage.equalsIgnoreCase("file")) {
            FileManager.getConfigFile().set("Player-Data.Storage", "sqlite");
         }

         if (dStorage.equalsIgnoreCase("sqlite")) {
            this.databaseStorage = DatabaseStorage.SQLITE;
         } else if (dStorage.equalsIgnoreCase("mysql")) {
            this.databaseStorage = DatabaseStorage.MYSQL;
         }
      }

      String economyStorage = FileManager.getConfigFile().getString("Cosmetic-Item-Purchase.Mystery-Dust-Storage");
      if (economyStorage != null) {
         String[] slicedEconomyStorageList = economyStorage.split(":", 2);
         if (slicedEconomyStorageList[0].equalsIgnoreCase("sqlite") || slicedEconomyStorageList[0].equalsIgnoreCase("mysql")) {
            FileManager.getConfigFile().set("Cosmetic-Item-Purchase.Mystery-Dust-Storage", "default");
            slicedEconomyStorageList[0] = "default";
         }

         EconomyStorage storage = EconomyStorage.getEconomyStorageByIdentifier(slicedEconomyStorageList[0]);
         if (storage == null) {
            FileManager.getConfigFile().set("Cosmetic-Item-Purchase.Mystery-Dust-Storage", "default");
         } else {
            this.economyStorage = storage;
            if (slicedEconomyStorageList.length > 1 && slicedEconomyStorageList[1] != null && slicedEconomyStorageList[1].length() > 0) {
               this.economyStorage.setAdditionalParams(slicedEconomyStorageList[1]);
            }
         }
      }

      this.defaultPetName = FileManager.getConfigFile().getString("Settings.Default-Pet-Name");
      this.maxPetNameCharacters = FileManager.getConfigFile().getInt("Settings.Max-Pet-Name-Characters");
      this.defaultMysteryDust = FileManager.getConfigFile().getInt("Settings.Starting-Mystery-Dust");
      this.gadgetSlot = FileManager.getConfigFile().getInt("Settings.Gadget-Slot");
      this.defaultSelfMorphView = FileManager.getConfigFile().getBoolean("Settings.Default-Self-Morph-View");
      this.isSelfMorphViewEnabled = FileManager.getConfigFile().getBoolean("Settings.Enabled-Self-Morph-View");
      this.showNameForMobDisguise = FileManager.getConfigFile().getBoolean("Settings.Show-Name-For-Mob-Disguise");
      this.isMobDisguiseDamageEnabled = FileManager.getConfigFile().getBoolean("Settings.Enabled-Mob-Disguise-Damage");
      this.isAutoEquipAfterPurchaseEnabled = FileManager.getConfigFile().getBoolean("Settings.Auto-Equip-After-Purchase");
      this.isAutoEquipOnLootFoundEnabled = FileManager.getConfigFile().getBoolean("Settings.Auto-Equip-On-Loot-Found");
      this.showParticleEffectToEveryone = FileManager.getConfigFile().getBoolean("Settings.Show-Particle-Effect-To-Everyone");
      this.showCloakEffectToEveryone = FileManager.getConfigFile().getBoolean("Settings.Show-Cloak-Effect-To-Everyone");
      this.hideParticleEffectForVanishedPlayer = FileManager.getConfigFile().getBoolean("Settings.Hide-Particle-Effect-For-Vanished-Player");
      this.hideCloakEffectForVanishedPlayer = FileManager.getConfigFile().getBoolean("Settings.Hide-Cloak-Effect-For-Vanished-Player");
      String equipType = FileManager.getConfigFile().getString("Settings.Equip-Cosmetic-Item-To-Slot");
      if (equipType != null) {
         if (equipType.startsWith("REPLACE") || equipType.equalsIgnoreCase("REPLACE")) {
            this.equipCosmeticItemToSlot = EnumEquipType.REPLACE;
         } else if (equipType.startsWith("WARN") || equipType.equalsIgnoreCase("WARN")) {
            this.equipCosmeticItemToSlot = EnumEquipType.WARN;
         } else if (equipType.startsWith("DROP") || equipType.equalsIgnoreCase("DROP")) {
            this.equipCosmeticItemToSlot = EnumEquipType.DROP;
         }
      }

      if (FileManager.getConfigFile().get("Settings.Sync-Cosmetics-On-Join") != null) {
         this.syncCosmeticsOnJoin = FileManager.getConfigFile().getBoolean("Settings.Sync-Cosmetics-On-Join");
      }

      this.menuSelector = ItemUtils.item(
         null,
         FileManager.getConfigFile().getString("Menu-Item.Name"),
         new GMaterial(FileManager.getConfigFile().getString("Menu-Item.Material")),
         FileManager.getConfigFile().getStringList("Menu-Item.Lore")
      );
      this.menuItemName = FileManager.getConfigFile().getString("Menu-Item.Name");
      this.menuItemMaterial = new GMaterial(FileManager.getConfigFile().getString("Menu-Item.Material"));
      this.menuItemLore = FileManager.getConfigFile().getStringList("Menu-Item.Lore");
      this.menuSelectorSlot = FileManager.getConfigFile().getInt("Menu-Item.Slot");
      this.giveMenuSelectorOnJoin = FileManager.getConfigFile().getBoolean("Menu-Item.Give-On-Join");
      String clickType = FileManager.getConfigFile().getString("Menu-Item.Click-Type");
      if (clickType != null) {
         if (clickType.equalsIgnoreCase("LEFT")) {
            this.menuSelectorClickType = EnumClickType.LEFT;
         } else if (clickType.equalsIgnoreCase("RIGHT")) {
            this.menuSelectorClickType = EnumClickType.RIGHT;
         } else if (clickType.equalsIgnoreCase("LEFT_AND_RIGHT")) {
            this.menuSelectorClickType = EnumClickType.LEFT_AND_RIGHT;
         }
      }

      this.ableToMoveMenuSelector = FileManager.getConfigFile().getBoolean("Menu-Item.Able-To-Move");
      this.enabled_worlds = FileManager.getConfigFile().getStringList("Enabled-Worlds");
      List<String> disabled_cmds = new ArrayList<>();

      for (String cmd : FileManager.getConfigFile().getStringList("Disabled-Commands")) {
         disabled_cmds.add(cmd.replace("/", "").toLowerCase());
      }

      this.disabled_commands = disabled_cmds;
      this.isCosmeticItemPurchasable = FileManager.getConfigFile().getBoolean("Cosmetic-Item-Purchase.Enabled");
      this.reopenGuiAfterPurchase = FileManager.getConfigFile().getBoolean("Cosmetic-Item-Purchase.Reopen-GUI-Menu-After-Purchase");
      this.cosmeticItemPurchaseCommand = FileManager.getConfigFile().getString("Cosmetic-Item-Purchase.Execute-Command");
      this.isExecuteCommandsWhenBackToMainMenu = FileManager.getConfigFile().getBoolean("Back-To-Main-Menu.Execute-Commands.Enabled");
      this.isItemCostDiscountEnabled = FileManager.getConfigFile().getBoolean("Item-Cost-Discount.Enabled");
      this.isCosmeticItemDiscountEnabled = FileManager.getConfigFile().getBoolean("Item-Cost-Discount.Discount.Cosmetic-Item");
      this.isCraftingMysteryBoxDiscountEnabled = FileManager.getConfigFile().getBoolean("Item-Cost-Discount.Discount.Crafting-Mystery-Box");
      this.backToMainMenuCustomCommands = FileManager.getConfigFile().getStringList("Back-To-Main-Menu.Execute-Commands.Commands");
      this.isFillEmptySlotWithItemEnable = FileManager.getConfigFile().getBoolean("Fill-Empty-Slot-With-Item.Enabled");
      this.fillEmptySlotItemStack = ItemUtils.item(
         null,
         "&8",
         new GMaterial(FileManager.getConfigFile().getString("Fill-Empty-Slot-With-Item.Material")).getEnumMaterial(),
         new GMaterial(FileManager.getConfigFile().getString("Fill-Empty-Slot-With-Item.Material")).getData(),
         null
      );
      this.checkUpdate = FileManager.getConfigFile().getBoolean("Check-Update");
      this.autoUpdate = FileManager.getConfigFile().getBoolean("Auto-Update");
      this.prefix = ChatUtil.format(FileManager.getMessagesFile().getString("Prefix"));
      this.mainMenuGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Main"));
      this.itemPurchaseGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Purchase-Menu.GUI-Name"));
      this.mysteryVaultGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Mystery-Vault-Menu.GUI-Name"));
      this.confirmOpenMysteryBoxGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Confirm-Open-Mystery-Box-Menu.GUI-Name"));
      this.settingsGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Settings-Menu.GUI-Name"));
      this.mysteryBoxCraftingGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Mystery-Box-Crafting-Menu.GUI-Name"));
      this.giftInventoryGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Gift-Inventory-Menu.GUI-Name"));
      this.sendGiftGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Send-Gift-Menu.GUI-Name"));
      this.confirmSendGiftGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Confirm-Send-Gift-Menu.GUI-Name"));
      this.mysteryVaultAnimationsGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Mystery-Vault-Animations-Menu.GUI-Name"));
      this.openMultipleBoxesGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Open-Multiple-Boxes-Menu.GUI-Name"));
      this.confirmOpenMultipleBoxesGuiName = ChatUtil.format(FileManager.getMessagesFile().getString("GUI-Menus.Confirm-Open-Multiple-Boxes-Menu.GUI-Name"));
      this.isCooldownInActionBar = FileManager.getMessagesFile().getBoolean("Cooldown-In-Action-Bar.Enabled");
      this.remainCooldownBlock = FileManager.getMessagesFile().getString("Cooldown-In-Action-Bar.Cooldown-Block.Remain");
      this.retainCooldownBlock = FileManager.getMessagesFile().getString("Cooldown-In-Action-Bar.Cooldown-Block.Retain");
      this.amountOfCooldownBlocks = FileManager.getMessagesFile().getInt("Cooldown-In-Action-Bar.Cooldown-Block.Amount-Of-Blocks");
      this.cooldownMessage = FileManager.getMessagesFile().getString("Cooldown-In-Action-Bar.Cooldown-Message");
      this.isMysteryBoxesEnabled = FileManager.getMysteryBoxesFile().getBoolean("Mystery-Boxes.Enabled");
      this.isMysteryBoxesRewardEnabled = FileManager.getMysteryBoxesFile().getBoolean("Mystery-Boxes.Mystery-Boxes-Reward.Enabled");
      this.isMysteryBoxesRewardAllowAFK = FileManager.getMysteryBoxesFile().getBoolean("Mystery-Boxes.Mystery-Boxes-Reward.Allow-AFK");
      this.enabledWorldsForMysteryBoxesReward = FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Mystery-Boxes-Reward.Enabled-Worlds");
      this.foundMysteryBoxLootCommand = FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Execute-Command");
      if (Bukkit.getPluginManager().isPluginEnabled("LibsDisguises")) {
         this.isLibsDisguiseEnable = true;
      } else if (Bukkit.getPluginManager().isPluginEnabled("iDisguise")) {
         this.isIDisguiseEnable = true;
         if (Bukkit.getPluginManager().isPluginEnabled("LibsDisguises")) {
            this.isLibsDisguiseEnable = true;
            this.isIDisguiseEnable = false;
         }
      }
   }

   public String getPrefix() {
      return this.prefix;
   }

   public String getMainMenuGUIName() {
      return ChatUtil.format(this.mainMenuGuiName);
   }

   public String getSettingGUIName() {
      return ChatUtil.format(this.settingsGuiName);
   }

   public String getItemPurchaseGUIName() {
      return ChatUtil.format(this.itemPurchaseGuiName);
   }

   public String getMysteryVaultGUIName() {
      return ChatUtil.format(this.mysteryVaultGuiName);
   }

   public String getConfirmOpenMysteryBoxGUIName() {
      return ChatUtil.format(this.confirmOpenMysteryBoxGuiName);
   }

   public String getMysteryBoxCraftingGUIName() {
      return ChatUtil.format(this.mysteryBoxCraftingGuiName);
   }

   public String getGiftInventoryGUIName() {
      return ChatUtil.format(this.giftInventoryGuiName);
   }

   public String getSendGiftGUIName() {
      return ChatUtil.format(this.sendGiftGuiName);
   }

   public String getConfirmSendGiftGUIName() {
      return ChatUtil.format(this.confirmSendGiftGuiName);
   }

   public String getMysteryVaultAnimationsGUIName() {
      return ChatUtil.format(this.mysteryVaultAnimationsGuiName);
   }

   public String getOpenMultipleBoxesGUIName() {
      return ChatUtil.format(this.openMultipleBoxesGuiName);
   }

   public String getConfirmOpenMultipleBoxesGUIName() {
      return ChatUtil.format(this.confirmOpenMultipleBoxesGuiName);
   }

   public DatabaseStorage getDatabaseStorage() {
      return this.databaseStorage;
   }

   public EconomyStorage getEconomyStorage() {
      return this.economyStorage;
   }

   public void setEconomyStorage(EconomyStorage storage) {
      this.economyStorage = storage;
   }

   public String getDefaultPetName() {
      return ChatUtil.format(this.defaultPetName);
   }

   public int getMaximumPetNameCharacters() {
      return this.maxPetNameCharacters;
   }

   public int getDefaultMysteryDust() {
      return this.defaultMysteryDust;
   }

   public int getGadgetSlot() {
      return this.gadgetSlot;
   }

   public boolean getDefaultSelfMorphView() {
      return this.defaultSelfMorphView;
   }

   public boolean isSelfMorphViewEnabled() {
      return this.isSelfMorphViewEnabled;
   }

   public boolean isMobDisguiseDamageEnabled() {
      return this.isMobDisguiseDamageEnabled;
   }

   public boolean showNameForMobDisguise() {
      return this.showNameForMobDisguise;
   }

   public boolean isAutoEquipAfterPurchaseEnabled() {
      return this.isAutoEquipAfterPurchaseEnabled;
   }

   public boolean isAutoEquipOnLootFoundEnabled() {
      return this.isAutoEquipOnLootFoundEnabled;
   }

   public boolean showParticleEffectToEveryone() {
      return this.showParticleEffectToEveryone;
   }

   public boolean showCloakEffectToEveryone() {
      return this.showCloakEffectToEveryone;
   }

   public boolean hideParticleEffectForVanishedPlayer() {
      return this.hideParticleEffectForVanishedPlayer;
   }

   public boolean hideCloakEffectForVanishedPlayer() {
      return this.hideCloakEffectForVanishedPlayer;
   }

   public EnumEquipType getEquipCosmeticItemToSlotAction() {
      return this.equipCosmeticItemToSlot;
   }

   public boolean syncCosmeticsOnJoin() {
      return this.syncCosmeticsOnJoin;
   }

   public ItemStack getMenuSelector() {
      return this.menuSelector;
   }

   public String getMenuItemName() {
      return this.menuItemName;
   }

   public GMaterial getMenuItemMaterial() {
      return this.menuItemMaterial;
   }

   public List<String> getMenuItemLore() {
      return this.menuItemLore;
   }

   public int getMenuSelectorSlot() {
      return this.menuSelectorSlot;
   }

   public boolean isGiveMenuSelectorOnJoin() {
      return this.giveMenuSelectorOnJoin;
   }

   public EnumClickType getMenuSelectorClickType() {
      return this.menuSelectorClickType;
   }

   public boolean isAbleToMoveMenuSelector() {
      return this.ableToMoveMenuSelector;
   }

   public List<String> getEnabledWorlds() {
      return this.enabled_worlds;
   }

   public List<String> getDisabledCommands() {
      return this.disabled_commands;
   }

   public boolean isCosmeticItemPurchasable() {
      return this.isCosmeticItemPurchasable;
   }

   public boolean isReopenGUIMenuAfterPurchase() {
      return this.reopenGuiAfterPurchase;
   }

   public String getCosmeticItemPurchaseCommand() {
      return this.cosmeticItemPurchaseCommand;
   }

   public boolean isMysteryBoxesEnabled() {
      return this.isMysteryBoxesEnabled;
   }

   public boolean isMysteryBoxesRewardEnabled() {
      return this.isMysteryBoxesRewardEnabled;
   }

   public boolean isMysteryBoxesRewardAllowAFK() {
      return this.isMysteryBoxesRewardAllowAFK;
   }

   public List<String> getEnabledWorldsForMysteryBoxesReward() {
      return this.enabledWorldsForMysteryBoxesReward;
   }

   public String getFoundMysteryBoxLootCommand() {
      return this.foundMysteryBoxLootCommand;
   }

   public boolean isItemCostDiscountEnabled() {
      return this.isItemCostDiscountEnabled;
   }

   public boolean isCosmeticItemDiscountEnabled() {
      return this.isCosmeticItemDiscountEnabled;
   }

   public boolean isCraftingMysteryBoxDiscountEnabled() {
      return this.isCraftingMysteryBoxDiscountEnabled;
   }

   public boolean isExecuteCommandsWhenBackToMainMenu() {
      return this.isExecuteCommandsWhenBackToMainMenu;
   }

   public List<String> getBackToMainMenuCustomCommands() {
      return this.backToMainMenuCustomCommands;
   }

   public boolean isFillEmptySlotWithItemEnabled() {
      return this.isFillEmptySlotWithItemEnable;
   }

   public ItemStack getFillEmptySlotItemStack() {
      return this.fillEmptySlotItemStack;
   }

   public boolean isCheckUpdateEnabled() {
      return this.checkUpdate;
   }

   public boolean isAutoUpdateEnabled() {
      return this.autoUpdate;
   }

   public boolean isLibsDisguiseEnabled() {
      return this.isLibsDisguiseEnable;
   }

   public boolean isIDisguiseEnabled() {
      return this.isIDisguiseEnable;
   }

   public boolean isCooldownInActionBar() {
      return this.isCooldownInActionBar;
   }

   public String getRemainCooldownBlock() {
      return this.remainCooldownBlock;
   }

   public String getRetainCooldownBlock() {
      return this.retainCooldownBlock;
   }

   public int getTheAmountOfCooldownBlocks() {
      return this.amountOfCooldownBlocks;
   }

   public String getCooldownMessage() {
      return this.cooldownMessage;
   }
}
