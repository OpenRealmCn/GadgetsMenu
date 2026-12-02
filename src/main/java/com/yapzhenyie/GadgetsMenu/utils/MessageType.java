package com.yapzhenyie.GadgetsMenu.utils;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.utils.placeholder.PlaceholderUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public enum MessageType {
   CHECKING_FOR_UPDATE("{PREFIX}&rChecking for updates...", "Checking-For-Update"),
   CONNECTING_TO_DATABASE("Connecting to {DATABASE} database...", null),
   COOLDOWN("{PREFIX}&cYou must wait &b{COOLDOWN}s &cbefore using this!", "Cooldown"),
   DATABASE_CONNECTION_IS_CLOSED("{DATABASE} database connection has been closed.", null),
   DATABASE_RECONNECTION_IS_TOO_FREQUENT("The number of reconnections to {DATABASE} database is too frequent. Please contact the author for help.", null),
   ERROR("{PREFIX}&cAn error occurred while performing this operation!", "Error"),
   FAILED_TO_CLOSE_THE_DATEBASE("Failed to close {DATABASE} database connection!", null),
   FAILED_TO_CONNECT_TO_DATEBASE("Failed to connect to {DATABASE} database!", null),
   GIVE_MENU_ITEM("{PREFIX}&aYou've successfully gave a menu selector to &b{PLAYER}&a.", null),
   NO_PERMISSION("{PREFIX}&cYou don't have the required permission {PERMISSION}!", "No-Permission"),
   NO_PERMISSION_FOR_MENU_ITEM(
      "{PREFIX}&c{PLAYER} &cdoes not have permission for menu selector. You need to give him 'gadgetsmenu.menuselector' permission before he can receive the menu selector.",
      null
   ),
   NO_PERMISSION_FOR_MENU_ITEM_IN_THAT_WORLD(
      "{PREFIX}&c{PLAYER} &cmust stay at the world which GadgetsMenu is enabled before he can receive menu selector.", null
   ),
   PLAYER_RECEIVE_MENU_ITEM("{PREFIX}&eA menu selector has been added into your inventory!", null),
   SUCCESSFULLY_CONNECTED_TO_DATABASE("Successfully connected to {DATABASE} database!", null),
   WORLD_DISABLED("{PREFIX}&cYou don't have permission to do that in this world!", "World-Disabled"),
   PARTICLE_EFFECT_NOT_SUPPORTED("Particle effect {PARTICLE} doesn't support in your server!", null),
   COMING_SOON("{PREFIX}&cThis feature will be added soon.", null),
   UPDATE_DOWNLOADED("{PREFIX}&rThe latest GadgetsMenu plugin was downloaded and will be applied on next server launch.", null),
   SCANNING_PLAYER_DATA_FILES("{PREFIX}&eScanning player data files...", "Scanning-Player-Data-Files"),
   DELETED_PLAYER_DATA_FILES("{PREFIX}&c{DELETED_FILES} &efile(s) hav been deleted and &a{NON_DELETED_FILES} &efile(s) left.", "Deleted-Player-Data-Files"),
   FOLDER_IS_EMPTY("{PREFIX}&cDoesn't find any player data files.", "Folder-Is-Empty"),
   COSMETIC_USAGE_IS_DISABLED("{PREFIX}&cYou're not allowed to equip cosmetics at the moment.", "Cosmetic-Usage-Is-Disabled"),
   TARGET_PLAYER_NO_PERMISSION("{PREFIX}&c{PLAYER} does not have the required permissions to equip this cosmetic.", "Target-Player-No-Permission"),
   BANNERS_ARE_DISABLED("{PREFIX}&cCosmetic banners are disabled!", "Banners-Are-Disabled"),
   CLOAKS_ARE_DISABLED("{PREFIX}&cCosmetic cloaks are disabled!", "Cloaks-Are-Disabled"),
   EMOTES_ARE_DISABLED("{PREFIX}&cCosmetic emotes are disabled!", "Emotes-Are-Disabled"),
   GADGETS_ARE_DISABLED("{PREFIX}&cCosmetic gadgets are disabled!", "Gadgets-Are-Disabled"),
   HATS_ARE_DISABLED("{PREFIX}&cCosmetic hats are disabled!", "Hats-Are-Disabled"),
   ANIMATED_HATS_ARE_DISABLED("{PREFIX}&cCosmetic animated hats are disabled!", "Animated-Hats-Are-Disabled"),
   MORPHS_ARE_DISABLED("{PREFIX}&cCosmetic morphs are disabled!", "Morphs-Are-Disabled"),
   PARTICLES_ARE_DISABLED("{PREFIX}&cCosmetic particles are disabled!", "Particles-Are-Disabled"),
   PETS_ARE_DISABLED("{PREFIX}&cCosmetic pets are disabled!", "Pets-Are-Disabled"),
   SUITS_ARE_DISABLED("{PREFIX}&cCosmetic suits are disabled!", "Suits-Are-Disabled"),
   EQUIP_ANIMATED_HAT_FOR_PLAYER("&eYou equipped {ANIMATED_HAT} for &b{PLAYER}&e.", "Equip-Animated-Hat-For-Player"),
   EQUIP_BANNER_FOR_PLAYER("&eYou equipped {BANNER} for &b{PLAYER}&e.", "Equip-Banner-For-Player"),
   EQUIP_CLOAK_FOR_PLAYER("&eYou equipped {CLOAK} for &b{PLAYER}&e.", "Equip-Cloak-For-Player"),
   EQUIP_EMOTE_FOR_PLAYER("&eYou equipped {EMOTE} for &b{PLAYER}&e.", "Equip-Emote-For-Player"),
   EQUIP_GADGET_FOR_PLAYER("&eYou equipped {GADGET} for &b{PLAYER}&e.", "Equip-Gadget-For-Player"),
   EQUIP_HAT_FOR_PLAYER("&eYou equipped {HAT} for &b{PLAYER}&e.", "Equip-Hat-For-Player"),
   EQUIP_MORPH_FOR_PLAYER("&eYou morphed for &b{PLAYER} &eas a {MORPH}&e.", "Equip-Morph-For-Player"),
   EQUIP_PARTICLE_FOR_PLAYER("&eYou equipped {PARTICLE} for &b{PLAYER}&e.", "Equip-Particle-For-Player"),
   EQUIP_PET_FOR_PLAYER("&eSpawned {PET} &epet for &b{PLAYER}.", "Equip-Pet-For-Player"),
   EQUIP_SUIT_FOR_PLAYER("&eYou equipped {SUIT} for &b{PLAYER}&e.", "Equip-Suit-For-Player"),
   SELECT_ANIMATED_HAT("&eYou selected {ANIMATED_HAT}&e.", "Select-Animated-Hat"),
   SELECT_BANNER("&eYou selected {BANNER}&e.", "Select-Banner"),
   SELECT_CLOAK("&eYou selected {CLOAK}&e.", "Select-Cloak"),
   SELECT_EMOTE("&eYou selected {EMOTE}&e.", "Select-Emote"),
   SELECT_GADGET("&eYou selected {GADGET}&e.", "Select-Gadget"),
   SELECT_HAT("&eYou selected {HAT}&e.", "Select-Hat"),
   SELECT_MORPH("&eYou are now morphed as a {MORPH}&e.", "Select-Morph"),
   SELECT_PARTICLE("&eYou selected {PARTICLE}&e.", "Select-Particle"),
   SELECT_PET("&eSpawned your {PET} &epet.", "Select-Pet"),
   SELECT_SUIT("&eYou selected {SUIT}&e.", "Select-Suit"),
   RESET_ANIMATED_HAT("&eReset your Animated Hat.", "Reset-Animated-Hat"),
   RESET_BANNER("&eReset your Banner.", "Reset-Banner"),
   RESET_CLOAK("&eReset your Cloak.", "Reset-Cloak"),
   RESET_COSMETICS("&eReset active Cosmetics.", "Reset-Cosmetics"),
   RESET_EMOTE("&eReset your Emote.", "Reset-Emote"),
   RESET_GADGET("&eReset your Gadget.", "Reset-Gadget"),
   RESET_HAT("&eReset your Hat.", "Reset-Hat"),
   RESET_MORPH("&eReset your Morph.", "Reset-Morph"),
   RESET_PARTICLE("&eReset your Particle.", "Reset-Particle"),
   RESET_PET("&eReset your Pet.", "Reset-Pet"),
   RESET_SUIT("&eReset your Suit.", "Reset-Suit"),
   RESET_SUIT_HELMET("&eReset your Helmet.", "Reset-Suit-Helmet"),
   RESET_SUIT_CHESTPLATE("&eReset your Chestplate.", "Reset-Suit-Chestplate"),
   RESET_SUIT_LEGGINGS("&eReset your Leggings.", "Reset-Suit-Leggings"),
   RESET_SUIT_BOOTS("&eReset your Boots.", "Reset-Suit-Boots"),
   RESET_COMPLETED("&eCosmetic reset completed.", "Cosmetic-Reset-Completed"),
   CHARACTERS_TOO_LONG("{PREFIX}&cThe pet's name cannot be longer than {CHARACTERS} characters!", "Characters-Too-Long"),
   DOES_NOT_SUPPORT_CHARACTERS("{PREFIX}&cYou can only use English alphabet for the name.", "Does-Not-Support-Characters"),
   DOES_NOT_SUPPORT_SPECIAL_CHARACTERS("{PREFIX}&cYou can't use special characters for the name.", "Does-Not-Support-Special-Characters"),
   NO_PLAYER_NEARBY("{PREFIX}&cThere aren't any players nearby!", "No-Player-Nearby"),
   NOT_ALLOWED_FROM_CONSOLE("{PREFIX}&cYou cannot use this command from console!", "Not-Allowed-From-Console"),
   NOT_ALLOWED_TELEPORT_TO_THAT_LOCATION("{PREFIX}&cYou're not allowed to teleport to that location!", "Not-Allow-Teleport-To-That-Location"),
   NOT_ALLOWED_COSMETICS_IN_THIS_LOCATION("{PREFIX}&cYou're not allowed to use cosmetics in this location!", "Not-Allow-Cosmetics-In-This-Location"),
   NOT_ENOUGH_SPACE("{PREFIX}&cNot enough space around you or above you to use this gadget!", "Not-Enough-Space"),
   NOT_ENOUGH_SPACE_FOR_TARGET_BLOCK("{PREFIX}&cThere is not enough space to use this gadget on the block you targeted!", "Not-Enough-Space-For-Target-Block"),
   NOT_ON_GROUND("{PREFIX}&cYou must be on the ground to use this!", "Not-On-Ground"),
   NOT_ON_FLAT_GROUND("{PREFIX}&cYou must be on the flat ground to use this!", "Not-On-Flat-Ground"),
   STAND_ON_TWO_BLOCKS_HIGH("{PREFIX}&cYou must stand on higher than two blocks high of solid block!", "Stand-On-Two-Blocks-High"),
   PLAYER_NOT_FOUND("{PREFIX}&cPlayer not found!", "Player-Not-Found"),
   PLAYER_IS_OFFLINE("{PREFIX}&cThis player is currently offline!", "Player-Is-Offline"),
   PLUGIN_RELOADED("{PREFIX}&3GadgetsMenu plugin has been reloaded.", "Plugin-Reloaded"),
   RELOADING_PLUGIN("{PREFIX}&3Reloading plugin...", "Reloading-Plugin"),
   FAILED_TO_RELOAD_PLUGIN(
      "{PREFIX}&cUnable to reload GadgetsMenu plugin. The plugin has been disabled. You need to restart the server to re-enable the plugin.",
      "Failed-To-Reload-Plugin"
   ),
   REQUIRED_NUMBER_FORMAT("{PREFIX}&cA number is required!", "Required-Number-Format"),
   REQUIRED_POSITIVE_NUMBER("{PREFIX}&cA positive number is required!", "Required-Positive-Number"),
   TARGET_A_BLOCK("{PREFIX}&cYou must target a block!", "Target-A-Block"),
   TARGET_A_PLAYER("{PREFIX}&cYou must target a player!", "Target-A-Player"),
   VALUE_BETWEEN_ONE_TO_FIVE("{PREFIX}&cQuality value is between 1 to 5!", null),
   REMOVE_ITEM_FROM_SLOT_TO_EQUIP_GADGET(
      "{PREFIX}&cYou must remove your item in slot {SLOT}(&b{ITEM}&c) to equip gadget!", "Remove-Item-From-Slot-To-Equip-Gadget"
   ),
   REMOVE_ITEM_FROM_SLOT_TO_EQUIP_MORPH(
      "{PREFIX}&cYou must remove your item in slot {SLOT}(&b{ITEM}&c) to equip morph!", "Remove-Item-From-Slot-To-Equip-Morph"
   ),
   REMOVE_ITEM_FROM_SLOT_TO_EQUIP_EMOTE(
      "{PREFIX}&cYou must remove your item in slot {SLOT}(&b{ITEM}&c) to equip emote!", "Remove-Item-From-Slot-To-Equip-Emote"
   ),
   REMOVE_HELMET_TO_EQUIP_HAT("{PREFIX}&cYou must remove your helmet to equip hat!", "Remove-Helmet-To-Equip-Hat"),
   REMOVE_HELMET_TO_EQUIP_ANIMATED_HAT("{PREFIX}&cYou must remove your helmet to equip animated hat!", "Remove-Helmet-To-Equip-Animated-Hat"),
   REMOVE_HELMET_TO_EQUIP_BANNER("{PREFIX}&cYou must remove your helmet to equip banner!", "Remove-Helmet-To-Equip-Banner"),
   REMOVE_HELMET_TO_EQUIP_EMOTE("{PREFIX}&cYou must remove your helmet to equip emote!", "Remove-Helmet-To-Equip-Emote"),
   REMOVE_ARMOR_TO_EQUIP_SUIT("{PREFIX}&cYou must remove your armor to equip suit!", "Remove-Armor-To-Equip-Suit"),
   RESET_PET_NAME("&eSuccessfully reset the pet name.", "Reset-Pet-Name"),
   RESET_PET_NAME_FOR_PLAYER("&eSuccessfully reset {PLAYER}'s pet name.", "Reset-Pet-Name-For-Player"),
   FAILED_TO_PURCHASE("&cFailed to get your purchase item!", "Failed-To-Purchase"),
   ITEM_UNPURCHASABLE("{PREFIX}&cYou can't purchase this item!", "Item-Unpurchasable"),
   PLAYER_NOT_ENOUGH_MYSTERY_DUST("{PREFIX}&cYou only have &b{MYSTERY_DUST} &cmystery dust!", "Player-Not-Enough-MysteryDust"),
   PLAYER_ADDED_MYSTERY_DUST("{PREFIX}&eYou've successfully added &b{MYSTERY_DUST} &emystery dust to &b{PLAYER}&e.", "Added-MysteryDust"),
   PLAYER_ADDED_MYSTERY_DUST_TO_ONLINE_PLAYERS(
      "{PREFIX}&eYou've successfully added &b{MYSTERY_DUST} &emystery dust to &b{ONLINE} &eplayer(s).", "Added-MysteryDust-To-All-Players"
   ),
   PLAYER_CHECK_MYSTERY_DUST("&e{PLAYER} has &b{MYSTERY_DUST} &eMystery Dust.", "Check-MysteryDust"),
   PLAYER_RECEIVED_MYSTERY_DUST("{PREFIX}&eYou've received &b{MYSTERY_DUST} &emystery dust from &b{PLAYER}&e.", "Received-MysteryDust"),
   PLAYER_REMOVED_MYSTERY_DUST("{PREFIX}&eYou've removed &b{MYSTERY_DUST} &emystery dust from &b{PLAYER}&e.", "Removed-MysteryDust"),
   PLAYER_SENT_MYSTERY_DUST("{PREFIX}&eYou've sent &b{MYSTERY_DUST} &emystery dust to &b{PLAYER}&e.", "Sent-MysteryDust"),
   PLAYER_SET_MYSTERY_DUST("{PREFIX}&eYou've set &b{MYSTERY_DUST} &emystery dust for &b{PLAYER}&e.", "Set-MysteryDust"),
   PLAYER_ONLY_HAVE_MYSTERY_DUST("{PREFIX}&b{PLAYER} &chas only &b{MYSTERY_DUST} &cmystery dust!", "Only-Have-MysteryDust"),
   REMOVED_MYSTERY_DUST_FROM_PLAYER("{PREFIX}&b{MYSTERY_DUST} &emystery dust has been removed from your account.", "Removed-MysteryDust-From-Player"),
   SET_PLAYER_MYSTERY_DUST("{PREFIX}&eYour mystery dust have been set to &b{MYSTERY_DUST}&e.", "Set-Player-MysteryDust"),
   NOT_ENOUGH_MYSTERY_DUST_TO_PURCHASE("{PREFIX}&cSorry, you don't have enough mystery dust to purchase this item!", "Not-Enough-MysteryDust-To-Purchase"),
   PAY_MYSTERY_DUST_TO_SELF("{PREFIX}&cYou can't pay mystery dust to yourself!", "Pay-MysteryDust-To-Self"),
   FAILED_TO_DEDUCT_MYSTERY_DUST("{PREFIX}&cFailed to deduct your mystery dust. Please try again.", "Failed-To-Deduct-Mystery-Dust"),
   PLAYER_GAVE_MYSTERY_BOXES("{PREFIX}&eYou've successfully gave &b{MYSTERY_BOXES} mystery boxes &eto &b{PLAYER}&e.", "Gave-Mystery-Boxes"),
   PLAYER_GAVE_MYSTERY_BOXES_TO_ALL_PLAYERS(
      "{PREFIX}&eYou've successfully gave &b{MYSTERY_BOXES} mystery boxes &eto &b{ONLINE} &eplayer(s).", "Gave-Mystery-Boxes-To-All-Players"
   ),
   PLAYER_RECEIVED_MYSTERY_BOXES("{PREFIX}&eYou've received &b{MYSTERY_BOXES} mystery boxes &efrom &b{PLAYER}&e.", "Received-Mystery-Boxes"),
   ADDED_A_MYSTERY_VAULT("{PREFIX}&aSuccessful create Mystery Vault &f'{NAME}'&a.", "Added-Mystery-Vault"),
   REDEFINED_A_MYSTERY_VAULT("{PREFIX}&aThe location of mystery vault &f'{NAME}' &ahas been redefined.", "Redefined-Mystery-Vault"),
   MYSTERY_VAULT_SAME_LOCATION("{PREFIX}&cYou have already created mystery vault at this location!", "Mystery-Vault-Same-Location"),
   MYSTERY_VAULT_IS_EXISTS("{PREFIX}&cMystery Vault with that name already exists!", "Mystery-Vault-Is-Exists"),
   DO_NOT_HAVE_ANY_MYSTERY_VAULT("{PREFIX}&cYou do not have any Mystery Vault created!", "Do-Not-Have-Any-Mystery-Vault"),
   NO_MYSTERY_VAULT_NEARBY("{PREFIX}&cThere is no Mystery Vault in the given radius!", "No-Mystery-Vault-Nearby"),
   REMOVED_MYSTERY_VAULT("{PREFIX}&aSuccessfully removed the Mystery Vault &f'{NAME}'&a.", "Removed-Mystery-Vault"),
   MYSTERY_VAULT_NOT_FOUND("{PREFIX}&cCan't find any Mystery Vault at this location!", "Mystery-Vault-Not-Found"),
   MYSTERY_VAULT_NOT_FOUND_WITH_NAME("{PREFIX}&cCan't find a Mystery Vault named &f'{NAME}'&c!", "Mystery-Vault-Not-Found-With-Name"),
   TELEPORTED_TO_MYSTERY_VAULT("{PREFIX}&eYou were teleported to the Mystery Vault named &f'{NAME}'&e.", "Teleport-To-Mystery-Vault"),
   OPEN_MYSTERY_VAULT_AT_A_TIME("{PREFIX}&cOnly one player can use the Mystery Vault at a time!", "Open-Mystery-Vault-At-A-Time"),
   CAN_ONLY_OPEN_ONE_MYSTERY_BOX("{PREFIX}&cWait for this box to finish opening first!", "Can-Only-Open-One-Mystery-Box"),
   PURCHASE_CANCELLED("{PREFIX}&cPurchase cancelled!", "Purchase-Cancelled"),
   MYSTERY_BOXES_ARE_DISABLED("{PREFIX}&cMystery Boxes are disabled!", "Mystery-Boxes-Are-Disabled"),
   CRAFTED_MYSTERY_BOX("&aYou crafted &b{NAME}&a.", "Crafted-Mystery-Box"),
   PLAYER_GAVE_MYSTERY_GIFTS("{PREFIX}&eYou've successfully gave &b{GIFTS} &emystery gift packs&e to &r{PLAYER}&e.", "Gave-Mystery-Gifts"),
   PLAYER_RECEIVED_MYSTERY_GIFTS("{PREFIX}&eYou've received &b{GIFTS} &emystery gift packs&e from &r{PLAYER}&e.", "Received-Mystery-Gifts"),
   SEND_A_GIFT_TO_PLAYER("&aYou send a gift contaning &b5 Mystery Boxes &ato &r{PLAYER}&a!", "Send-A-Gift-To-Player"),
   RECEIVED_GIFT("&aYou received a gift from &r{PLAYER}&a! Visit a &bMystery Vault &ato open it!", "Received-Gift"),
   MYSTERY_BOX_WAS_EXPIRED("{PREFIX}&cThis mystery box was expired. Please open your mystery box before it's expired.", "Mystery-Box-Was-Expired"),
   PLAYER_CHECK_MYSTERY_BOXES("&e{PLAYER} has &b{MYSTERY_BOXES} &eMystery Boxes.", "Check-Mystery-Boxes"),
   SELECT_MYSTERY_VAULT_ANIMATION("&eYou selected &b{ANIMATION} &efor your mystery vault animation.", "Select-Mystery-Vault-Animation"),
   NOT_ENOUGH_MYSTERY_BOXES("&cYou do not have enough mystery boxes can be opened.", "Not-Enough-Mystery-Boxes"),
   COUNTING_MYSTERY_BOXES("&cCounting Mystery Boxes...", "Counting-Mystery-Boxes"),
   PURCHASED_ANIMATED_HAT("&eYou purchased {ITEM}&e.", "Item-Purchase-Messages.Purchase-Animated-Hat"),
   PURCHASED_BANNER("&eYou purchased {ITEM}&e.", "Item-Purchase-Messages.Purchase-Banner"),
   PURCHASED_CLOAK("&eYou purchased {ITEM}&e.", "Item-Purchase-Messages.Purchase-Cloak"),
   PURCHASED_EMOTE("&eYou purchased {ITEM}&e.", "Item-Purchase-Messages.Purchase-Emote"),
   PURCHASED_GADGET("&eYou purchased {ITEM}&e.", "Item-Purchase-Messages.Purchase-Gadget"),
   PURCHASED_HAT("&eYou purchased {ITEM}&e.", "Item-Purchase-Messages.Purchase-Hat"),
   PURCHASED_MORPH("&eYou purchased {ITEM}&e.", "Item-Purchase-Messages.Purchase-Morph"),
   PURCHASED_PARTICLE("&eYou purchased {ITEM}&e.", "Item-Purchase-Messages.Purchase-Particle"),
   PURCHASED_PET("&eYou purchased {ITEM}&e.", "Item-Purchase-Messages.Purchase-Pet"),
   PURCHASED_SUIT("&eYou purchased {ITEM}&e.", "Item-Purchase-Messages.Purchase-Suit"),
   EMOTE_IS_ACTIVATED("{PREFIX}&cEmote is already active!", "Emote-Is-Activated"),
   GADGET_IS_ACTIVATED("{PREFIX}&c{GADGET} is already active!", "Gadget-Is-Activated"),
   MORPH_SKILL_IS_ACTIVATED("{PREFIX}&c{MORPH} skill is already active!", "Morph-Skill-Is-Activated"),
   SUIT_ABILITY_IS_ACTIVATED("{PREFIX}&c{SUIT} ability is already active!", "Suit-Ability-Is-Activated"),
   IS_NOT_MORPHED("&cYou're not currently morphed!", "Is-Not-Morphed"),
   MORPH_ABILITY_IS_DISABLED("{PREFIX}&c{MORPH} ability is currently disabled!", "Morph-Ability-Is-Disabled"),
   RENAME_PET("&eSet your pet's name to &a{NAME}&e.", "Rename-Pet"),
   RENAME_PET_FOR_PLAYER("&eSet {PLAYER}'s pet's name to &a{NAME}&e.", "Rename-Pet-For-Player"),
   RENAME_PET_IN_CHAT(
      "&eYou have &c20 &eseconds to type your pet's name, please insert your pet's name in the chat.\n&eType &2Cancel &eto cancel renaming your pet.",
      "Rename-Pet-In-Chat"
   ),
   TIMED_OUT("&cRename pet time is over, you haven't changed your pet's name!", "Timed-Out"),
   CANCEL_RENAME_PET("&cCancelled renaming of your pet.", "Cancel-Rename-Pet"),
   ROCKET_COUNTDOWN("&c&lROCKET LAUNCH IN {TIMER} {SECOND}!", "Rocket-Countdown"),
   ROCKET_LIFT_OFF("&a&lWE HAVE LIFT OFF!", "Rocket-Lift-Off"),
   ENABLED_SELF_MORPH_VIEW("{PREFIX}&eYou enabled self view for morphs!", "Enabled-Self-Morph-View"),
   DISABLED_SELF_MORPH_VIEW("{PREFIX}&eYou disabled self view for morphs!", "Disabled-Self-Morph-View"),
   ENABLED_BYPASS_COOLDOWN("{PREFIX}&eYou enabled cooldown bypass.", "Enabled-Bypass-Cooldown"),
   DISABLED_BYPASS_COOLDOWN("{PREFIX}&eYou disabled cooldown bypass.", "Disabled-Bypass-Cooldown"),
   ENABLED_RANDOM_MYSTERY_VAULT_ANIMATION(
      "{PREFIX}&eYou &aenabled &bRandom Animation &efor your mystery vault animation.", "Enabled-Random-Mystery-Vault-Animation"
   ),
   DISABLED_RANDOM_MYSTERY_VAULT_ANIMATION(
      "{PREFIX}&eYou &cdisabled &bRandom Animation &efor your mystery vault animation.", "Disabled-Random-Mystery-Vault-Animation"
   ),
   DISABLED_COMMAND_WHILE_COSMETICS_ACTIVATED(
      "{PREFIX}&cYou can't use this command while cosmetics are activated!", "Disabled-Command-While-Cosmetics-Activated"
   ),
   INVALID_TYPE("{PREFIX}&cThis {TYPE} that you entered is invalid!", "Invalid-Type"),
   TYPE_IS_NOT_ENABLED("{PREFIX}&cThis {TYPE} is not enabled!", "Type-Is-Not-Enabled"),
   TURN_OFF_BUMBLEBEE_SONG("{PREFIX}&cBumblebee song has been turned off!", "Turn-Off-Bumblebee-Song"),
   PLAYING_SONG("{RANDOM_COLOR}Now playing: {SONG}", "Playing-Song"),
   ONLY_BOOLEAN_VALUE_CAN_BE_ACCEPTED("&cOnly boolean value can be accepted!", "Only-Boolean-Value-Can-Be-Accepted"),
   REQUIRED_TIME_FORMAT("{PREFIX}&cPlease fill in the correct time format! ('h' for hours,'d' for days, 'm' for months).", "Required-Time-Format"),
   REQUIRED_FULL_DATA("{PREFIX}&cPlease make sure your data is not missing.", "Required-Full-Data"),
   SAME_TYPE_GADGET_ACTIVATED("{PREFIX}&cThere's already have a {GADGET} activate! Please try again later.", "Already-Activate-One"),
   GADGET_ACTIVATED_IN_SAME_AREA("{PREFIX}&cThere's a gadget activated in this area! Please try at another area.", "Gadget-Activated-In-Same-Area"),
   ENABLED("&aEnabled", "Enabled"),
   DISABLED("&cDisabled", "Disabled"),
   COOLDOWN_BYPASS("Cooldown Bypass", "Cooldown-Bypass"),
   SELF_MORPH_VIEW("Self Morph View", "Self-Morph-View"),
   SECOND("Second", "Second"),
   SECONDS("Seconds", "Seconds"),
   MINUTE("minute", "Minute"),
   MINUTES("minutes", "Minutes"),
   HOUR("hour", "Hour"),
   HOURS("hours", "Hours"),
   DAY("day", "Day"),
   DAYS("days", "Days"),
   NO_COSMETIC_EQUIPPED("none", "No-Cosmetic-Equipped"),
   NO_RECENT_LOOT_FOUND("none", "No-Recent-Loot-Found"),
   INVALID("Invalid", "Invalid"),
   LOADING("&cLoading...", "Loading");

   private String defaultMessage;
   private String path;

   MessageType(String defaultMessage, String path) {
      this.defaultMessage = defaultMessage;
      this.path = path;
      if (this.path != null && this.getFileMessage() == null) {
         FileManager.getMessagesFile().addDefault(this.path, this.getDefaultMessage());
      }
   }

   public String getDefaultMessage() {
      return this.defaultMessage;
   }

   public String getFileMessage() {
      return FileManager.getMessagesFile().get(this.path);
   }

   public String getFormatMessage() {
      if (this.path == null) {
         return ChatUtil.format(this.getDefaultMessage().replace("{PREFIX}", GadgetsMenu.getGadgetsMenuData().getPrefix()));
      } else if (this.getFileMessage() == null) {
         FileManager.getMessagesFile().addDefault(this.path, this.getDefaultMessage());
         return ChatUtil.format(this.getDefaultMessage().replace("{PREFIX}", GadgetsMenu.getGadgetsMenuData().getPrefix()));
      } else {
         return ChatUtil.format(this.getFileMessage().replace("{PREFIX}", GadgetsMenu.getGadgetsMenuData().getPrefix()));
      }
   }

   public String setPlaceholders(CommandSender sender) {
      return sender instanceof Player ? PlaceholderUtil.setPlaceholders((Player)sender, this.getFormatMessage()) : this.getFormatMessage();
   }

   public void send(CommandSender sender) {
      if (this.getFormatMessage() != null && !this.getFormatMessage().isEmpty()) {
         if (sender instanceof Player) {
            sender.sendMessage(PlaceholderUtil.setPlaceholders((Player)sender, this.getFormatMessage()));
         } else {
            sender.sendMessage(this.getFormatMessage());
         }
      }
   }

   @Override
   public String toString() {
      return this.getDefaultMessage();
   }
}
