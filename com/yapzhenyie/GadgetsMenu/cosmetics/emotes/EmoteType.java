package com.yapzhenyie.GadgetsMenu.cosmetics.emotes;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.utils.Rarity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bukkit.inventory.ItemStack;

public class EmoteType {
   private static final List<EmoteType> ENABLED = new ArrayList<>();
   private static final List<EmoteType> VALUES = new ArrayList<>();
   public static final EmoteType SMILE = new EmoteType(
      "Smile",
      "&aSmile Emote",
      "gadgetsmenu.emotes.smile",
      10,
      10,
      Rarity.COMMON,
      "&fsmiles",
      Arrays.asList("&7Feeling great? Show the", "&7world how happy you are", "&7with this animated Smile", "&7emote!"),
      new GMaterial.GMaterialHead("60c432cbc490a8af6e9dfeb28095c0a0ec79fff705fb184674d1e743bd05baa"),
      5L
   );
   public static final EmoteType COOL = new EmoteType(
      "Cool",
      "&aCool Emote",
      "gadgetsmenu.emotes.cool",
      10,
      12,
      Rarity.COMMON,
      "&fB)",
      Arrays.asList("&7Feel like the coolest cat", "&7on the server? Strut your", "&7stuff with this animated", "&7Cool emote!"),
      new GMaterial.GMaterialHead("766b3eef3c726ecb816c43839189eeb8e36382e3e5fe41128372785185a322"),
      2L
   );
   public static final EmoteType WINK = new EmoteType(
      "Wink",
      "&aWink Emote",
      "gadgetsmenu.emotes.wink",
      10,
      12,
      Rarity.COMMON,
      "&fwinks",
      Arrays.asList("&7Having fun? Let someone", "&7know you're in on the joke", "&7with this animated Wink", "&7emote!"),
      new GMaterial.GMaterialHead("a42ff870f5538b4c785b2e3873c689d71844c23a5bee15c7aa1f5b8b3593d"),
      2L
   );
   public static final EmoteType GRIN = new EmoteType(
      "Grin",
      "&aGrin Emote",
      "gadgetsmenu.emotes.grin",
      10,
      13,
      Rarity.COMMON,
      "&fYay!",
      Arrays.asList("&7If you are feeling amazing,", "&7there's no better way to", "&7show it than with this", "&7animated Grin emote!"),
      new GMaterial.GMaterialHead("bd14f201719bac723781fbe664e3199512dbcef5ddff30914ca5a8e7937e26"),
      2L
   );
   public static final EmoteType SURPRISED = new EmoteType(
      "Surprised",
      "&aSurprised Emote",
      "gadgetsmenu.emotes.surprised",
      10,
      15,
      Rarity.COMMON,
      "&fOMG",
      Arrays.asList("&7Has something shocked you?", "&7Let the lobby know with", "&7this animated Surprised", "&7emote!"),
      new GMaterial.GMaterialHead("1c20905bc09bb8c39b53c4c5f72952c29d4a73734cbfdf3719bdc3bb9f9dcb"),
      2L
   );
   public static final EmoteType CRY = new EmoteType(
      "Cry",
      "&9Cry Emote",
      "gadgetsmenu.emotes.cry",
      10,
      25,
      Rarity.RARE,
      "&fWaaaaa!",
      Arrays.asList("&7You feel sad? Shed tears", "&7with this animated Crying", "&7emote!"),
      new GMaterial.GMaterialHead("45436e46e4885eeb9882089601e9852f6546ad7b2101cf47b4369156a44b7ba"),
      2L
   );
   public static final EmoteType SLEEPY = new EmoteType(
      "Sleepy",
      "&9Sleepy Emote",
      "gadgetsmenu.emotes.sleepy",
      10,
      20,
      Rarity.RARE,
      "&fZZzzzz",
      Arrays.asList("&7Stayed up all night playing", "&7your favorite game? Fall", "&7asleep with this animated", "&7Sleepy emote!"),
      new GMaterial.GMaterialHead("8629c6bf575dee657626a84b887a1e714714c994f2782deb96818cc3829e7c69"),
      2L
   );
   public static final EmoteType RAGE = new EmoteType(
      "Rage",
      "&9Rage Emote",
      "gadgetsmenu.emotes.rage",
      10,
      23,
      Rarity.RARE,
      "&cGRRRRR!!!",
      Arrays.asList("&7Is something boiling your", "&7blood? Let off steam with", "&7this animated Rage Emote!"),
      new GMaterial.GMaterialHead("973fd955ca4389b68642483e53e5e2f1fabafc2416fc8e95d43694b76c5a81"),
      2L
   );
   public static final EmoteType FROWN = new EmoteType(
      "Frown",
      "&9Frown Emote",
      "gadgetsmenu.emotes.frown",
      10,
      22,
      Rarity.RARE,
      "&fsniff",
      Arrays.asList("&7Has something got you down?", "&7Let the world know with", "&7this animated Frown Emote!"),
      new GMaterial.GMaterialHead("d29652d937554e13b9bb9dd9ffcae8c79e549ac3fbbc23bf92644ce45684"),
      2L
   );
   public static final EmoteType CHEEKY = new EmoteType(
      "Cheeky",
      "&9Cheeky Emote",
      "gadgetsmenu.emotes.cheeky",
      10,
      22,
      Rarity.RARE,
      "&f:P",
      Arrays.asList("&7Up to some mischief? Warn", "&7everyone how you're feeling", "&7with this animated Cheeky", "&7Emote!"),
      new GMaterial.GMaterialHead("997722293829e13d2ba7ba575ce78a5d7eeb5e745e6e295961348d55cc7fe7"),
      2L
   );
   public static final EmoteType SUN_TAN = new EmoteType(
      "Sun Tan",
      "&9Sun Tan Emote",
      "gadgetsmenu.emotes.suntan",
      10,
      25,
      Rarity.RARE,
      "&fSunny",
      Arrays.asList(
         "&7Did you forget your sun", "&7screen when you went to the", "&7beach? Let others know how", "&7crispy you are with this", "&7Sun Tan Emote!"
      ),
      new GMaterial.GMaterialHead("2d2175ebe9ae0e1a658d9af82dacfb8369052d8121d4ea3886738a1cca5"),
      2L
   );
   public static final EmoteType HEART_EYES = new EmoteType(
      "Heart Eyes",
      "&9Heart Eye Emote",
      "gadgetsmenu.emotes.hearteyes",
      10,
      28,
      Rarity.RARE,
      "&d❤  ❤",
      Arrays.asList("&7Feeling good? Spread the", "&7good vibes with the Heart", "&7Eyes Emote!"),
      new GMaterial.GMaterialHead("fd26ae4b5793d087e62a2cf3f34359829d02869aae6626bfcff59de1469f51"),
      2L
   );
   public static final EmoteType DIZZY = new EmoteType(
      "Dizzy",
      "&9Dizzy Emote",
      "gadgetsmenu.emotes.dizzy",
      10,
      28,
      Rarity.RARE,
      "&fx_x",
      Arrays.asList("&7The rollercoaster is not", "&7for you? Show others how", "&7you feel with the Dizzy", "&7Emote!"),
      new GMaterial.GMaterialHead("4c46ee76fd9e947e3789fac348216ab98c2421268fafaf3eb29ec949c0b82169"),
      2L
   );
   public static final EmoteType RIP = new EmoteType(
      "RIP",
      "&9RIP Emote",
      "gadgetsmenu.emotes.rip",
      10,
      28,
      Rarity.RARE,
      "&fRest In Pepperoni",
      Arrays.asList("&7Did you get that final", "&7blow? Show mercy to your", "&7opponents with this Rest In", "&7Pepperoni Emote!"),
      new GMaterial.GMaterialHead("439c3df7a628af8d751ecca197642cdc1a07c30e3289b2d3261f7a65cf395b"),
      2L
   );
   public static final EmoteType RELAX = new EmoteType(
      "Relax",
      "&9Relax Emote",
      "gadgetsmenu.emotes.relax",
      10,
      28,
      Rarity.RARE,
      "&fPhew",
      Arrays.asList("&7Feeling cozy? You surely", "&7will with the Relax Emote!"),
      new GMaterial.GMaterialHead("2f7e6c079efa69cb3a23dd3b147643c7cb5e5c9129b74af0cab47b04f355a"),
      2L
   );
   public static final EmoteType SPICY = new EmoteType(
      "Spicy",
      "&9Spicy Emote",
      "gadgetsmenu.emotes.spicy",
      10,
      28,
      Rarity.RARE,
      "&fBurns!",
      Arrays.asList("&7Did that habanero pepper", "&7get to you? Let the rest", "&7know with this Spicy Emote!"),
      new GMaterial.GMaterialHead("e34dad6c9eab0baf9f9d9b0f6be6e19936b3a1e20fc3e217b885eadeb318"),
      2L
   );
   public static final EmoteType DEAL_WITH_IT = new EmoteType(
      "Deal With It",
      "&9Deal With It Emote",
      "gadgetsmenu.emotes.dealwithit",
      10,
      28,
      Rarity.RARE,
      "&fDeal With It :)",
      Arrays.asList("&7Do you feel like showing", "&7off? Let others see how", "&7cool you feel with the real", "&7Deal With It Emote!"),
      new GMaterial.GMaterialHead("599eb74ec2bb0added18ebd777a5a7478e86256deb536dccbfc4acd9be2a28"),
      2L
   );
   private String name;
   private String displayName;
   private String permission;
   private int cooldown;
   private int mysteryDust;
   private Rarity rarity;
   private boolean isHologramEnable;
   private String hologram;
   private List<String> lore;
   private GMaterial.GMaterialHead headTexture;
   private Long ticksPerFrame;
   private boolean isEnable;
   private boolean canBeFound;
   private boolean purchasable;
   private ItemStack itemStack;
   private ArrayList<ItemStack> frames;

   private EmoteType(
      String name,
      String displayName,
      String permission,
      int cooldown,
      int mysteryDust,
      Rarity rarity,
      String hologram,
      List<String> lore,
      GMaterial.GMaterialHead headTexture,
      Long ticksPerFrame
   ) {
      this.name = name;
      if (FileManager.getEmotesFile().get("Emotes." + this.name + ".Name") == null) {
         this.displayName = displayName;
         FileManager.getEmotesFile().set("Emotes." + this.name + ".Name", this.displayName);
      } else {
         this.displayName = FileManager.getEmotesFile().getString("Emotes." + this.name + ".Name");
      }

      this.permission = permission;
      if (FileManager.getEmotesFile().get("Emotes." + this.name + ".Cooldown") == null) {
         this.cooldown = cooldown;
         FileManager.getEmotesFile().set("Emotes." + this.name + ".Cooldown", this.cooldown);
      } else {
         this.cooldown = FileManager.getEmotesFile().<Integer>get("Emotes." + this.name + ".Cooldown");
      }

      if (FileManager.getEmotesFile().get("Emotes." + this.name + ".Mystery Dust") == null) {
         this.mysteryDust = mysteryDust;
         FileManager.getEmotesFile().set("Emotes." + this.name + ".Mystery Dust", this.mysteryDust);
      } else {
         this.mysteryDust = FileManager.getEmotesFile().<Integer>get("Emotes." + this.name + ".Mystery Dust");
      }

      if (FileManager.getEmotesFile().get("Emotes." + this.name + ".Rarity") == null) {
         this.rarity = rarity;
         FileManager.getEmotesFile().set("Emotes." + this.name + ".Rarity", this.rarity.getName());
      } else {
         this.rarity = Rarity.getName(FileManager.getEmotesFile().getString("Emotes." + this.name + ".Rarity"));
      }

      if (FileManager.getEmotesFile().get("Emotes." + this.name + ".Enabled") == null) {
         this.isEnable = true;
         FileManager.getEmotesFile().set("Emotes." + this.name + ".Enabled", true);
      } else {
         this.isEnable = FileManager.getEmotesFile().getBoolean("Emotes." + this.name + ".Enabled");
      }

      if (FileManager.getEmotesFile().get("Emotes." + this.name + ".CanBeFound") == null) {
         this.canBeFound = true;
         FileManager.getEmotesFile().set("Emotes." + this.name + ".CanBeFound", true);
      } else {
         this.canBeFound = FileManager.getEmotesFile().getBoolean("Emotes." + this.name + ".CanBeFound");
      }

      if (FileManager.getEmotesFile().get("Emotes." + this.name + ".Purchasable") == null) {
         this.purchasable = true;
         FileManager.getEmotesFile().set("Emotes." + this.name + ".Purchasable", true);
      } else {
         this.purchasable = FileManager.getEmotesFile().getBoolean("Emotes." + this.name + ".Purchasable");
      }

      if (FileManager.getEmotesFile().get("Emotes." + this.name + ".Hologram.Enabled") == null) {
         this.isHologramEnable = true;
         FileManager.getEmotesFile().set("Emotes." + this.name + ".Hologram.Enabled", true);
      } else {
         this.isHologramEnable = FileManager.getEmotesFile().getBoolean("Emotes." + this.name + ".Hologram.Enabled");
      }

      if (FileManager.getEmotesFile().get("Emotes." + this.name + ".Hologram.Text") == null) {
         this.hologram = hologram;
         FileManager.getEmotesFile().set("Emotes." + this.name + ".Hologram.Text", this.hologram);
      } else {
         this.hologram = FileManager.getEmotesFile().getString("Emotes." + this.name + ".Hologram.Text");
      }

      if (FileManager.getEmotesFile().get("Emotes." + this.name + ".Lore") == null) {
         this.lore = lore;
         if (lore == null) {
            FileManager.getEmotesFile().set("Emotes." + this.name + ".Lore", "");
         } else {
            FileManager.getEmotesFile().set("Emotes." + this.name + ".Lore", this.lore);
         }
      } else {
         this.lore = FileManager.getEmotesFile().getStringList("Emotes." + this.name + ".Lore");
      }

      this.headTexture = headTexture;
      this.ticksPerFrame = ticksPerFrame;
      this.itemStack = ItemUtils.item(this.displayName, this.headTexture);
      this.itemStack = GadgetsMenu.getNMSManager().setNBTTag(this.itemStack, "Cosmetics", "true");
      this.itemStack = GadgetsMenu.getNMSManager().setNBTTag(this.itemStack, "Category", "Emote");
      this.frames = new ArrayList<>();
      if (!VALUES.contains(this)) {
         VALUES.add(this);
      }
   }

   public EmoteType(
      String name,
      String displayName,
      String permission,
      int cooldown,
      int mysteryDust,
      Rarity rarity,
      boolean isHologramEnable,
      String hologram,
      List<String> lore,
      GMaterial.GMaterialHead headTexture,
      Long ticksPerFrame,
      boolean isEnable,
      boolean canBeFound,
      boolean purchasable,
      ItemStack itemStack,
      ArrayList<ItemStack> frames
   ) {
      this.name = name;
      this.displayName = displayName;
      this.permission = permission;
      this.cooldown = cooldown;
      this.mysteryDust = mysteryDust;
      this.rarity = rarity;
      this.isHologramEnable = isHologramEnable;
      this.hologram = hologram;
      this.lore = lore;
      this.headTexture = headTexture;
      this.ticksPerFrame = ticksPerFrame;
      this.isEnable = isEnable;
      this.canBeFound = canBeFound;
      this.purchasable = purchasable;
      this.itemStack = itemStack;
      this.frames = frames;
      if (!VALUES.contains(this)) {
         VALUES.add(this);
      }

      if (isEnable && !ENABLED.contains(this)) {
         ENABLED.add(this);
      }
   }

   public String getName() {
      return this.name;
   }

   public String getDisplayName() {
      return ChatUtil.format(this.displayName);
   }

   public String getDisplayNameStripColor() {
      return ChatUtil.stripColor(this.displayName);
   }

   public String getPermission() {
      return this.permission;
   }

   public int getCooldown() {
      return this.cooldown;
   }

   public int getMysteryDust() {
      return this.mysteryDust;
   }

   public Rarity getRarity() {
      return this.rarity;
   }

   public boolean isHologramEnabled() {
      return this.isHologramEnable;
   }

   public String getHologram() {
      return ChatUtil.format(this.hologram);
   }

   public List<String> getLore() {
      return this.lore;
   }

   public GMaterial.GMaterialHead getMaterialHead() {
      return this.headTexture;
   }

   public Long getTicksPerFrame() {
      return this.ticksPerFrame;
   }

   public ItemStack getItemStack() {
      return this.itemStack;
   }

   public void addTexture(int amount, String texture) {
      ItemStack item = ItemUtils.itemSkull(this.displayName, texture);
      item = GadgetsMenu.getNMSManager().setNBTTag(item, "Cosmetics", "true");
      item = GadgetsMenu.getNMSManager().setNBTTag(item, "Category", "Emote");
      if (amount == 1) {
         this.frames.add(item);
      } else {
         for (int i = 0; i < amount; i++) {
            this.frames.add(item);
         }
      }
   }

   public ArrayList<ItemStack> getFrames() {
      return this.frames;
   }

   public boolean isEnabled() {
      return this.isEnable;
   }

   public boolean canBeFound() {
      return this.canBeFound;
   }

   public boolean isPurchasable() {
      return this.purchasable;
   }

   public static List<EmoteType> enabled() {
      return ENABLED;
   }

   public static List<EmoteType> values() {
      return VALUES;
   }

   public static void checkEnabled() {
      for (EmoteType type : values()) {
         if (type.isEnabled() && !ENABLED.contains(type)) {
            ENABLED.add(type);
         }
      }
   }

   @Override
   public String toString() {
      return this.name;
   }

   public static EmoteType valueOf(String name) throws NullPointerException {
      for (EmoteType emoteType : values()) {
         if (emoteType.getName().equalsIgnoreCase(name)) {
            return emoteType;
         }
      }

      return null;
   }

   static {
      SMILE.addTexture(5, "264614ad4bb2eb61b06b1a8b5d57f02448a975a8217ec16571f87c49227cbd");
      SMILE.addTexture(1, "60c432cbc490a8af6e9dfeb28095c0a0ec79fff705fb184674d1e743bd05baa");
      SMILE.addTexture(11, "41ac21d93ce17f2b7ee2e0e07a983eeb4a539e341ce5c77c36c722f77a2235");
      SMILE.addTexture(1, "4168b716281635ceafc3268dfa7d5f46466c8032e11c1cfb7db711a9f647d");
      SMILE.addTexture(11, "41ac21d93ce17f2b7ee2e0e07a983eeb4a539e341ce5c77c36c722f77a2235");
      SMILE.addTexture(1, "4168b716281635ceafc3268dfa7d5f46466c8032e11c1cfb7db711a9f647d");
      SMILE.addTexture(3, "41ac21d93ce17f2b7ee2e0e07a983eeb4a539e341ce5c77c36c722f77a2235");
      COOL.addTexture(16, "a21e6dbfd74a1859ddbae3380fc1ab71f2389745945fc92329b164635bd14f");
      COOL.addTexture(1, "3733db9a94bfe15cdbb7ca5832c85cfada98ad2c839934766bdc41f977b5c163");
      COOL.addTexture(61, "766b3eef3c726ecb816c43839189eeb8e36382e3e5fe41128372785185a322");
      WINK.addTexture(11, "d6a48486db32c98790d55e20bc4278651620ac2787ee13ceb2bb4cc3b2721f");
      WINK.addTexture(1, "b8723d35b8efae1aca8f61ab4613375fa472647c6a80d94c53474f3f77e03d");
      WINK.addTexture(1, "3fac4d8a9e066b31854387375846a22bf23bbde8a2c2084f696b07689b2");
      WINK.addTexture(1, "a42ff870f5538b4c785b2e3873c689d71844c23a5bee15c7aa1f5b8b3593d");
      WINK.addTexture(1, "3fac4d8a9e066b31854387375846a22bf23bbde8a2c2084f696b07689b2");
      WINK.addTexture(11, "a42ff870f5538b4c785b2e3873c689d71844c23a5bee15c7aa1f5b8b3593d");
      WINK.addTexture(1, "3fac4d8a9e066b31854387375846a22bf23bbde8a2c2084f696b07689b2");
      WINK.addTexture(1, "a42ff870f5538b4c785b2e3873c689d71844c23a5bee15c7aa1f5b8b3593d");
      WINK.addTexture(1, "3fac4d8a9e066b31854387375846a22bf23bbde8a2c2084f696b07689b2");
      WINK.addTexture(51, "a42ff870f5538b4c785b2e3873c689d71844c23a5bee15c7aa1f5b8b3593d");
      GRIN.addTexture(16, "798e7b1edcc3152a51b23d0a9d9486d34b1378836fc7757ed9f6078eedaa8");
      GRIN.addTexture(1, "b8723d35b8efae1aca8f61ab4613375fa472647c6a80d94c53474f3f77e03d");
      GRIN.addTexture(1, "3fac4d8a9e066b31854387375846a22bf23bbde8a2c2084f696b07689b2");
      GRIN.addTexture(61, "bd14f201719bac723781fbe664e3199512dbcef5ddff30914ca5a8e7937e26");
      SURPRISED.addTexture(16, "dc9bb8ad34566c2fb3d94bc8bcd7989f2d9c5b5f78604acae8a8b0c09f61f7");
      SURPRISED.addTexture(3, "6c27343072c0a262b13bddc64e6d762ce5ef45c738d290a487d5b847f2a5f62");
      SURPRISED.addTexture(61, "1c20905bc09bb8c39b53c4c5f72952c29d4a73734cbfdf3719bdc3bb9f9dcb");
      CRY.addTexture(21, "bd40f71c40fc308718d39813b2a8fd9602f44b803a5b587d3f3b131e4b8c61");
      CRY.addTexture(3, "1b9932b5658f4cac4f4f8d9e98f6dcee2e17744169ccb5c8145365f17d445f3");
      CRY.addTexture(3, "8987e5c3859823aec3cdebd2be7ada04aeed30a3a83381c4df9c4762f0c9d1");
      CRY.addTexture(3, "b0966259f2e1f97dbf19662ad1d003d5af5dd8b85384bfbb6237839ae9925");
      CRY.addTexture(1, "3e6ef5e168ed65936c74a3351e9bb7e4ff0133bed5af27dccc625d92a3fe91f");
      CRY.addTexture(1, "a8468f09a57bc3bbe614f6bcfdf203f52dfe57b401471acc18977bffa9bfecf");

      for (int i = 0; i <= 15; i++) {
         CRY.addTexture(1, "652631c8593bcd643761aa81d36aa96dd39c899d2b90eca70e035c4410ae9e");
         CRY.addTexture(1, "a1226aa3c1429363ddb5bcdf6f28556287eb2c554c847789d508c47cfae3b8d");
         CRY.addTexture(1, "45436e46e4885eeb9882089601e9852f6546ad7b2101cf47b4369156a44b7ba");
      }

      SLEEPY.addTexture(11, "bd40f71c40fc308718d39813b2a8fd9602f44b803a5b587d3f3b131e4b8c61");
      SLEEPY.addTexture(1, "8586709ec3fded4f6938218ad21b48fa32eeff3c4ae15c65d7ad26578869c19");
      SLEEPY.addTexture(1, "1592af29d7b115c9d922fbd1a0a3a7afb2e876c1553cd33e640c4c613e8af");
      SLEEPY.addTexture(9, "8629c6bf575dee657626a84b887a1e714714c994f2782deb96818cc3829e7c69");
      SLEEPY.addTexture(1, "194df642b2762624481a5b2be21a813d5ea412f521d10c363a714e4748a9269");
      SLEEPY.addTexture(1, "b2e2f643618b5198b6fdfa4f4efa357f2a679d3dfae90f8fef03ecdaf42ca");
      SLEEPY.addTexture(10, "3e106ec67cb2a232f4f27971a52b3ab4b950a31ea446ea92eeb259263cfd119");
      SLEEPY.addTexture(9, "e434972c326c2c39a5e41d073feeca4aeba91df1a120402b894efc8c5af99");
      SLEEPY.addTexture(10, "3e106ec67cb2a232f4f27971a52b3ab4b950a31ea446ea92eeb259263cfd119");
      SLEEPY.addTexture(9, "e434972c326c2c39a5e41d073feeca4aeba91df1a120402b894efc8c5af99");
      SLEEPY.addTexture(10, "3e106ec67cb2a232f4f27971a52b3ab4b950a31ea446ea92eeb259263cfd119");
      SLEEPY.addTexture(9, "e434972c326c2c39a5e41d073feeca4aeba91df1a120402b894efc8c5af99");
      RAGE.addTexture(7, "2c74e6f64c837671b17694259b07cd5c79fbf8bfd3227332a5191e6ab11f3d5");
      RAGE.addTexture(4, "ad96543cf9304e9a97ecccbdc416b45bb48feb5a0bd1518a52da4b2f7386");
      RAGE.addTexture(3, "2f9aad5c98a444576fe9330e0a36e5b614956b1901ed4c8b1b97114544099");
      RAGE.addTexture(4, "973fd955ca4389b68642483e53e5e2f1fabafc2416fc8e95d43694b76c5a81");

      for (int i = 0; i <= 35; i++) {
         RAGE.addTexture(1, "1a9ee344c3def5b3f3593e26ce0f52471d95993393e497ed6a77e38ec8a221");
         RAGE.addTexture(1, "9cb2253e5f3e41953757724d458698f3c3137279764dbee3d56be776cddccf79");
      }

      FROWN.addTexture(20, "bd40f71c40fc308718d39813b2a8fd9602f44b803a5b587d3f3b131e4b8c61");
      FROWN.addTexture(6, "80e54c21c825c92144a1b56d19743ee7e5d89be4ccf231caa8235d12eb34e6");
      FROWN.addTexture(5, "21dff48846d1524273859d717729556f626fa5f2185a1c322e723325263f09c");
      FROWN.addTexture(1, "88e4eba3ade2136e401e91aa42af6b981a6deb61d1c11b66e9daa657f69156e");
      FROWN.addTexture(1, "7dae9bab67d2bb9830ced5338cf8a0be67f52a408a92f423aa6ccfb2c786c");
      FROWN.addTexture(1, "b61c50ba43d78570377217b304773110e8ca7d8784e08c73144a659221228");
      FROWN.addTexture(35, "d29652d937554e13b9bb9dd9ffcae8c79e549ac3fbbc23bf92644ce45684");
      FROWN.addTexture(1, "84f8843f7f9e7b4f20668851b499ce709325343c30cf237346cf91dcef5f2");
      FROWN.addTexture(40, "d29652d937554e13b9bb9dd9ffcae8c79e549ac3fbbc23bf92644ce45684");
      FROWN.addTexture(1, "84f8843f7f9e7b4f20668851b499ce709325343c30cf237346cf91dcef5f2");
      FROWN.addTexture(45, "d29652d937554e13b9bb9dd9ffcae8c79e549ac3fbbc23bf92644ce45684");
      FROWN.addTexture(1, "84f8843f7f9e7b4f20668851b499ce709325343c30cf237346cf91dcef5f2");
      FROWN.addTexture(50, "d29652d937554e13b9bb9dd9ffcae8c79e549ac3fbbc23bf92644ce45684");
      CHEEKY.addTexture(16, "bd40f71c40fc308718d39813b2a8fd9602f44b803a5b587d3f3b131e4b8c61");
      CHEEKY.addTexture(7, "264614ad4bb2eb61b06b1a8b5d57f02448a975a8217ec16571f87c49227cbd");
      CHEEKY.addTexture(5, "c14b89d43b2e928f1c5897777dd85e34f45f8b83d0e25c2f755588712a903c");
      CHEEKY.addTexture(7, "f25ce74bf36832a8f779b967bedae551f5ed2f223d767ba18ee63e3615d59bd");
      CHEEKY.addTexture(20, "997722293829e13d2ba7ba575ce78a5d7eeb5e745e6e295961348d55cc7fe7");

      for (int i = 0; i < 3; i++) {
         CHEEKY.addTexture(1, "5785abea5135083893f1a2f1bfaf9f4972553f9af24d6bd81da68a910736");
         CHEEKY.addTexture(1, "1c49bd4138603a904faafe1366f6bfb73ebd1674058a89856628eb2c95c20");
      }

      for (int i = 0; i < 20; i++) {
         CHEEKY.addTexture(1, "997722293829e13d2ba7ba575ce78a5d7eeb5e745e6e295961348d55cc7fe7");
      }

      SUN_TAN.addTexture(6, "2d2175ebe9ae0e1a658d9af82dacfb8369052d8121d4ea3886738a1cca5");
      SUN_TAN.addTexture(6, "7ef575629a2689d63a3a3e91bd342ec3f78b4f397687c0833bf6d64bf26d12e8");
      SUN_TAN.addTexture(8, "285c789b1bafeb6274d5c3314e0333ccf6ab92d7312ef214f89793c959d25");
      SUN_TAN.addTexture(8, "e38adde3aa4df2cf8a5216643d3f6f92133e1599d50b2ef41cefc81f1eec17c");
      SUN_TAN.addTexture(6, "285c789b1bafeb6274d5c3314e0333ccf6ab92d7312ef214f89793c959d25");
      SUN_TAN.addTexture(6, "7ef575629a2689d63a3a3e91bd342ec3f78b4f397687c0833bf6d64bf26d12e8");
      SUN_TAN.addTexture(5, "56f0c6a6f5525d0876773768e2a7f6bd43608d8b15f0e8780f64d512f20");
      SUN_TAN.addTexture(5, "f03ec621ef23175ee4eecc5d1d9222b9e27ca8758bede504e3fa3c0ac1532bd");
      SUN_TAN.addTexture(5, "778ab3781dfe96e519b174e47efdbc6881715d7ae8ca41a1d8ae620f4779d2");
      SUN_TAN.addTexture(5, "8ddda3df9fde30208cad1a308634c95f95c9b48a427842adc9c8ccfec626b4f");
      SUN_TAN.addTexture(12, "7365c666e7d9804397e76de355ee2e68d4c969b5ff7c0ab6af77bd7c7e266");

      for (int i = 0; i < 3; i++) {
         SUN_TAN.addTexture(5, "15e1122c837a87ce18d51e797983da6ad384793fdd9f77253763ae9b6d9a1");
         SUN_TAN.addTexture(15, "803889e44b55465abff5cedc5b86d3bda346bc70c9bf8b97fcf793948f379c1");
      }

      HEART_EYES.addTexture(10, "901b958ed2c36e45bae72b42d4ee719d45240b233669091b1cc9e070e31119");

      for (int i = 0; i < 5; i++) {
         HEART_EYES.addTexture(2, "895f6415bd9424a664d694371a846838c20fb36c3b4a22f385fe7e3dce2996");
         HEART_EYES.addTexture(2, "96fbb52a4d0c62d8e6cae8c485e551b37fec68e6daab23d85f2ff52faa4c4");
         HEART_EYES.addTexture(2, "fd26ae4b5793d087e62a2cf3f34359829d02869aae6626bfcff59de1469f51");
         HEART_EYES.addTexture(2, "96fbb52a4d0c62d8e6cae8c485e551b37fec68e6daab23d85f2ff52faa4c4");
         HEART_EYES.addTexture(2, "fd26ae4b5793d087e62a2cf3f34359829d02869aae6626bfcff59de1469f51");
         HEART_EYES.addTexture(10, "895f6415bd9424a664d694371a846838c20fb36c3b4a22f385fe7e3dce2996");
      }

      HEART_EYES.addTexture(5, "901b958ed2c36e45bae72b42d4ee719d45240b233669091b1cc9e070e31119");

      for (int i = 0; i < 4; i++) {
         DIZZY.addTexture(10, "4c46ee76fd9e947e3789fac348216ab98c2421268fafaf3eb29ec949c0b82169");
         DIZZY.addTexture(1, "416f3dce977d8b797e1e476f5ab93619ed2f2b21a49ac93743140cf67a088");
         DIZZY.addTexture(1, "d892fc55b234b3b53563cd48f98c26e8e3f7e5ae3523b6eed89b262ecf1c5d5");
         DIZZY.addTexture(1, "ba151a55eba734f1c651bbc7e717cc8a7ff5575d6804f137d1cd2161314989f");
         DIZZY.addTexture(1, "61803a7132fbe59e65060ddec6263d674a1da6d238ce0ada140e6799b28559d");
         DIZZY.addTexture(1, "d892fc55b234b3b53563cd48f98c26e8e3f7e5ae3523b6eed89b262ecf1c5d5");
         DIZZY.addTexture(1, "416f3dce977d8b797e1e476f5ab93619ed2f2b21a49ac93743140cf67a088");
         DIZZY.addTexture(1, "61803a7132fbe59e65060ddec6263d674a1da6d238ce0ada140e6799b28559d");
         DIZZY.addTexture(1, "ba151a55eba734f1c651bbc7e717cc8a7ff5575d6804f137d1cd2161314989f");
         DIZZY.addTexture(1, "61803a7132fbe59e65060ddec6263d674a1da6d238ce0ada140e6799b28559d");
         DIZZY.addTexture(1, "d892fc55b234b3b53563cd48f98c26e8e3f7e5ae3523b6eed89b262ecf1c5d5");
         DIZZY.addTexture(1, "ba151a55eba734f1c651bbc7e717cc8a7ff5575d6804f137d1cd2161314989f");
         DIZZY.addTexture(1, "d892fc55b234b3b53563cd48f98c26e8e3f7e5ae3523b6eed89b262ecf1c5d5");
         DIZZY.addTexture(1, "ba151a55eba734f1c651bbc7e717cc8a7ff5575d6804f137d1cd2161314989f");
         DIZZY.addTexture(1, "416f3dce977d8b797e1e476f5ab93619ed2f2b21a49ac93743140cf67a088");
         DIZZY.addTexture(1, "ba151a55eba734f1c651bbc7e717cc8a7ff5575d6804f137d1cd2161314989f");
      }

      RIP.addTexture(8, "30e78285d5aee0b28787ad88a5d58fb05ccf22918daa516ead85a6bf4fe068");
      RIP.addTexture(8, "63611b5724e091854e79926fd11e486bfd0f99042721c3b34177f818639c19d");
      RIP.addTexture(2, "83e0621b45d3a326d236293cd8ea49ae74d52e56fc8d1d133e7fc8bcf2a5988");
      RIP.addTexture(2, "6e16a7ae186c3cfeac364eac0e83d3528741c3dd9ef8277080e03deabc714");
      RIP.addTexture(2, "20ec3a80ed35bd9beb7d20cb75f1ecd5b8ab0d576f1db699f7def13131fbc5");
      RIP.addTexture(2, "b03badcc9fb966c87e0dc1332d735b2b587c2602d35fecb44ba6ed94ceb4");
      RIP.addTexture(70, "439c3df7a628af8d751ecca197642cdc1a07c30e3289b2d3261f7a65cf395b");
      RELAX.addTexture(3, "927ebbf5c2535fe6b5cef8b8a7e1e7067a39ed21ba547f83fce4472184d80c7");
      RELAX.addTexture(3, "fd2dc4db780294919517306964d65ea078b47b823fda5628be48b6ae61c");
      RELAX.addTexture(2, "e744e61b46a5f749ccaa2bf8132981b8986234359f9a2924f547ec0111e4375");
      RELAX.addTexture(2, "f673dd2ced78d89dac845d395443d6d39bcfe9c74c71a652029487b9281");
      RELAX.addTexture(2, "720f158ea771adf0862e7c1a19f01409cddd6edfd64385682ed7bc653eda3");
      RELAX.addTexture(2, "b6d6581ee0ec93ca9d5f4afbf6e28f5a9582a896ccccb9e7c17e6419e597e27");
      RELAX.addTexture(2, "e08876a49b1abbad149724be3eae35aa6305c529e384c118ba381a81e2df59e");

      for (int i = 0; i < 2; i++) {
         RELAX.addTexture(5, "927ebbf5c2535fe6b5cef8b8a7e1e7067a39ed21ba547f83fce4472184d80c7");
         RELAX.addTexture(5, "b6d6581ee0ec93ca9d5f4afbf6e28f5a9582a896ccccb9e7c17e6419e597e27");
      }

      RELAX.addTexture(7, "cc86703cc5839d413e393f173dde4fb71cfc965e1d254ae7d7bb38bf0a233d5");
      RELAX.addTexture(7, "762c3a6265418977a564fa9376fb5b1a87f9f8b8052c63a2d51817691e4223a");

      for (int i = 0; i < 4; i++) {
         RELAX.addTexture(7, "c6aa9e27c69b4738cf2523e387271ddd1f4bb07ed38af3ad923db578e884081");
         RELAX.addTexture(7, "81b13b2dcb94dcfc30ec7ce7705e6e38a6457c43eb9f8ae1c43ba524163fa469");
         RELAX.addTexture(7, "2f7e6c079efa69cb3a23dd3b147643c7cb5e5c9129b74af0cab47b04f355a");
      }

      SPICY.addTexture(5, "927ebbf5c2535fe6b5cef8b8a7e1e7067a39ed21ba547f83fce4472184d80c7");
      SPICY.addTexture(5, "584f9ee685ec654ea5941d789838785d3214e236153fa2e4822876bcfef89");
      SPICY.addTexture(5, "e34dad6c9eab0baf9f9d9b0f6be6e19936b3a1e20fc3e217b885eadeb318");
      SPICY.addTexture(5, "963ba9f88fa5f5359d5cd94e9df8ceebfdcd4355d5bfb5fe673251ede0e7f63d");
      SPICY.addTexture(5, "8e58ac9911456110377799cdfd75a5f4fd731a38bd29ab39887943aaa139");
      SPICY.addTexture(5, "21f96bfc905c4689698c09cd2cbb818825146c1bc618494033e8077cb9a70");
      SPICY.addTexture(5, "1e5675557dedeeedd4599fd0c0b2eae7d8defbfc613f321f510c74c662a3a6");

      for (int i = 0; i < 20; i++) {
         SPICY.addTexture(2, "49f0482ca6ba599fbed46a1e7bb332459ac1321bb5cc2dc9bf2a2ba7f61b8");
         SPICY.addTexture(2, "8811ec3618dfc075818af8a7fda52ee56c0bb203e4d27821e1786f2af55b9d");
      }

      DEAL_WITH_IT.addTexture(5, "65ee6541245fd5b98217ceaf9410a4aa9fbd5abcfb646d33222729a1d6d159f");
      DEAL_WITH_IT.addTexture(5, "9aaf1dcbc1a88534f4c6a83961ad08569f7559dcc967bb648ac48ee70fc4c");
      DEAL_WITH_IT.addTexture(5, "eba7158981232a5121e955ea3f20e3611ab85bd17b3724ac2481dbc0c19054");
      DEAL_WITH_IT.addTexture(5, "599eb74ec2bb0added18ebd777a5a7478e86256deb536dccbfc4acd9be2a28");
      DEAL_WITH_IT.addTexture(15, "de2d826df4cf169cb8bc28ef4a1ce47b273ed57c7993c41c2069c8d36ce47df6");
      DEAL_WITH_IT.addTexture(5, "4734d2b46ad33a689869515d17a820f1f2319aad54554b6ba28e79e2c9ce5eb");
      DEAL_WITH_IT.addTexture(15, "a324b5c8fe69dfd062185589962da66e28a8999a797c04053abc1e3fc1c1");
      DEAL_WITH_IT.addTexture(5, "fe79e5f9d81c8a84e1f9c2a817687f3b9543bdbb609ef8c6f90974f73d0c2");
      DEAL_WITH_IT.addTexture(50, "3923f5b42d1677155d08442c0aa39851596156c5e09b3461aa35868989a4bb");
   }
}
