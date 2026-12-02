package com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets;

import com.yapzhenyie.GadgetsMenu.utils.GDyeColor;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types.GHorseVariant;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types.GLlamaColor;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types.GOcelotType;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types.GPandaGene;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types.GParrotVariant;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types.GProfession;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types.GSkeletonType;
import org.bukkit.DyeColor;
import org.bukkit.entity.Horse.Color;
import org.bukkit.entity.Horse.Variant;
import org.bukkit.entity.Rabbit.Type;
import org.bukkit.entity.Skeleton.SkeletonType;
import org.bukkit.entity.Villager.Profession;

public enum GEntityType {
   BABY_BLACKSMITH_VILLAGER("Baby Blacksmith Villager", GEntity.VILLAGER, 0.7, true, GProfession.BLACKSMITH),
   BABY_BLACK_AND_WHITE_RABBIT("Baby Black And White Rabbit", GEntity.RABBIT, 0.9, true, Type.BLACK_AND_WHITE),
   BABY_BLACK_CAT("Baby Black Cat", GEntity.CAT, 0.7, true, GOcelotType.BLACK_CAT),
   BABY_BLACK_HORSE("Baby Black Horse", GEntity.HORSE, 0.6, true, Color.BLACK, GHorseVariant.HORSE),
   BABY_BLACK_RABBIT("Baby Black Rabbit", GEntity.RABBIT, 0.9, true, Type.BLACK),
   BABY_BLACK_SHEEP("Baby Black Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.BLACK),
   BABY_BLUE_SHEEP("Baby Blue Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.BLUE),
   BABY_BROWN_HORSE("Baby Brown Horse", GEntity.HORSE, 0.6, true, Color.BROWN, GHorseVariant.HORSE),
   BABY_BROWN_LLAMA("Baby Brown Llama", GEntity.LLAMA, 0.5, true, GLlamaColor.BROWN),
   BABY_BROWN_RABBIT("Baby Brown Rabbit", GEntity.RABBIT, 0.9, true, Type.BROWN),
   BABY_BROWN_SHEEP("Baby Brown Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.BROWN),
   BABY_BUTCHER_VILLAGER("Baby Butcher Villager", GEntity.VILLAGER, 0.7, true, GProfession.BUTCHER),
   BABY_CHESTNUT_HORSE("Baby Chestnut Horse", GEntity.HORSE, 0.6, true, Color.CHESTNUT, GHorseVariant.HORSE),
   BABY_CHICKEN("Baby Chicken", GEntity.CHICKEN, 0.7, true),
   BABY_COW("Baby Cow", GEntity.COW, 0.7, true),
   BABY_CREAMY_HORSE("Baby Creamy Horse", GEntity.HORSE, 0.6, true, Color.CREAMY, GHorseVariant.HORSE),
   BABY_CREAMY_LLAMA("Baby Creamy Llama", GEntity.LLAMA, 0.5, true, GLlamaColor.CREAMY),
   BABY_CYAN_SHEEP("Baby Cyan Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.CYAN),
   BABY_DARK_BROWN_HORSE("Baby Dark Brown Horse", GEntity.HORSE, 0.6, true, Color.DARK_BROWN, GHorseVariant.HORSE),
   BABY_DONKEY("Baby Donkey", GEntity.DONKEY, 0.6, true, null, GHorseVariant.DONKEY),
   BABY_FARMER_VILLAGER("Baby Farmer Villager", GEntity.VILLAGER, 0.7, true, GProfession.FARMER),
   BABY_GRAY_HORSE("Baby Gray Horse", GEntity.HORSE, 0.6, true, Color.GRAY, GHorseVariant.HORSE),
   BABY_GRAY_LLAMA("Baby Gray Llama", GEntity.LLAMA, 0.5, true, GLlamaColor.GRAY),
   BABY_GRAY_SHEEP("Baby Gray Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.GRAY),
   BABY_GREEN_SHEEP("Baby Green Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.GREEN),
   BABY_GOLD_RABBIT("Baby Gold Rabbit", GEntity.RABBIT, 0.9, true, Type.GOLD),
   BABY_HUSK("Baby Husk", GEntity.HUSK, 0.5, true, GProfession.HUSK),
   BABY_LIBRARIAN_VILLAGER("Baby Librarian Villager", GEntity.VILLAGER, 0.7, true, GProfession.LIBRARIAN),
   BABY_LIGHT_BLUE_SHEEP("Baby Light Blue Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.LIGHT_BLUE),
   BABY_LIME_SHEEP("Baby Lime Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.LIME),
   BABY_MAGENTA_SHEEP("Baby Magenta Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.MAGENTA),
   BABY_MULE("Baby Mule", GEntity.MULE, 0.7, true, null, GHorseVariant.MULE),
   BABY_MUSHROOM_COW("Baby Mushroom Cow", GEntity.MUSHROOM_COW, 0.7, true),
   BABY_ORANGE_SHEEP("Baby Orange Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.ORANGE),
   BABY_PANDA_AGGRESSIVE("Baby Aggressive Panda", GEntity.PANDA, 0.5, true, GPandaGene.AGGRESSIVE),
   BABY_PANDA_BROWN("Baby Brown Panda", GEntity.PANDA, 0.5, true, GPandaGene.BROWN),
   BABY_PANDA_LAZY("Baby Lazy Panda", GEntity.PANDA, 0.5, true, GPandaGene.LAZY),
   BABY_PANDA_NORMAL("Baby Normal Panda", GEntity.PANDA, 0.5, true, GPandaGene.NORMAL),
   BABY_PANDA_PLAYFUL("Baby Playful Panda", GEntity.PANDA, 0.5, true, GPandaGene.PLAYFUL),
   BABY_PANDA_WEAK("Baby Weak Panda", GEntity.PANDA, 0.5, true, GPandaGene.WEAK),
   BABY_PANDA_WORRIED("Baby Worried Panda", GEntity.PANDA, 0.5, true, GPandaGene.WORRIED),
   BABY_PIG("Baby Pig", GEntity.PIG, 0.7, true),
   BABY_PIG_ZOMBIE("Baby Pig Zombie", GEntity.PIG_ZOMBIE, 0.5, true),
   BABY_PINK_SHEEP("Baby Pink Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.PINK),
   BABY_POLAR_BEAR("Baby Polar Bear", GEntity.POLAR_BEAR, 0.5, true),
   BABY_PRIEST_VILLAGER("Baby Priest Villager", GEntity.VILLAGER, 0.7, true, GProfession.PRIEST),
   BABY_PURPLE_SHEEP("Baby Purple Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.PURPLE),
   BABY_RED_CAT("Baby Red Cat", GEntity.CAT, 0.7, true, GOcelotType.RED_CAT),
   BABY_RED_SHEEP("Baby Red Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.RED),
   BABY_SALT_AND_PEPPER_RABBIT("Baby Salt And Pepper Rabbit", GEntity.RABBIT, 0.9, true, Type.SALT_AND_PEPPER),
   BABY_SIAMESE_CAT("Baby Siamese Cat", GEntity.CAT, 0.7, true, GOcelotType.SIAMESE_CAT),
   BABY_SILVER_SHEEP("Baby Silver Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.LIGHT_GRAY),
   BABY_SKELETON_HORSE("Baby Skeleton Horse", GEntity.SKELETON_HORSE, 0.6, true, null, GHorseVariant.SKELETON_HORSE),
   BABY_THE_KILLER_BUNNY_RABBIT("Baby The Killer Bunny Rabbit", GEntity.RABBIT, 0.9, true, Type.THE_KILLER_BUNNY),
   BABY_UNDEAD_HORSE("Baby Undead Horse", GEntity.ZOMBIE_HORSE, 0.6, true, null, GHorseVariant.UNDEAD_HORSE),
   BABY_WHITE_HORSE("Baby White Horse", GEntity.HORSE, 0.6, true, Color.WHITE, GHorseVariant.HORSE),
   BABY_WHITE_LLAMA("Baby White Llama", GEntity.LLAMA, 0.5, true, GLlamaColor.WHITE),
   BABY_WHITE_RABBIT("Baby White Rabbit", GEntity.RABBIT, 0.9, true, Type.WHITE),
   BABY_WHITE_SHEEP("Baby White Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.WHITE),
   BABY_WILD_OCELOT("Baby Wild Ocelot", GEntity.OCELOT, 0.7, true, GOcelotType.WILD_OCELOT),
   BABY_WOLF("Baby Wolf", GEntity.WOLF, 0.7, true),
   BABY_YELLOW_SHEEP("Baby Yellow Sheep", GEntity.SHEEP, 0.7, true, GDyeColor.YELLOW),
   BABY_ZOMBIE("Baby Zombie", GEntity.ZOMBIE, 0.5, true),
   BABY_ZOMBIE_VILLAGER("Baby Zombie Villager", GEntity.ZOMBIE_VILLAGER, 0.5, true, GProfession.BLACKSMITH),
   BLACKSMITH_VILLAGER("Blacksmith Villager", GEntity.VILLAGER, 0.7, false, GProfession.BLACKSMITH),
   BLACK_AND_WHITE_RABBIT("Black And White Rabbit", GEntity.RABBIT, 0.9, false, Type.BLACK_AND_WHITE),
   BLACK_CAT("Black Cat", GEntity.CAT, 0.7, false, GOcelotType.BLACK_CAT),
   BLACK_HORSE("Black Horse", GEntity.HORSE, 0.7, false, Color.BLACK, GHorseVariant.HORSE),
   BLACK_RABBIT("Black Rabbit", GEntity.RABBIT, 0.9, false, Type.BLACK),
   BLACK_SHEEP("Black Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.BLACK),
   BLAZE("Blaze", GEntity.BLAZE, 0.7, false),
   BLUE_SHEEP("Blue Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.BLUE),
   BROWN_HORSE("Brown Horse", GEntity.HORSE, 0.7, false, Color.BROWN, GHorseVariant.HORSE),
   BROWN_LLAMA("Brown Llama", GEntity.LLAMA, 0.6, false, GLlamaColor.BROWN),
   BROWN_RABBIT("Brown Rabbit", GEntity.RABBIT, 0.9, false, Type.BROWN),
   BROWN_SHEEP("Brown Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.BROWN),
   BUTCHER_VILLAGER("Butcher Villager", GEntity.VILLAGER, 0.7, false, GProfession.BUTCHER),
   CAVE_SPIDER("Cave Spider", GEntity.CAVE_SPIDER, 0.7, false),
   CHESTNUT_HORSE("Chestnut Horse", GEntity.HORSE, 0.7, false, Color.CHESTNUT, GHorseVariant.HORSE),
   CHICKEN("Chicken", GEntity.CHICKEN, 0.7, false),
   COW("Cow", GEntity.COW, 0.7, false),
   CREAMY_HORSE("Creamy Horse", GEntity.HORSE, 0.7, false, Color.CREAMY, GHorseVariant.HORSE),
   CREAMY_LLAMA("Creamy Llama", GEntity.LLAMA, 0.6, false, GLlamaColor.CREAMY),
   CREEPER("Creeper", GEntity.CREEPER, 0.7, false),
   CYAN_SHEEP("Cyan Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.CYAN),
   DARK_BROWN_HORSE("Dark Brown Horse", GEntity.HORSE, 0.7, false, Color.DARK_BROWN, GHorseVariant.HORSE),
   DONKEY("Donkey", GEntity.DONKEY, 0.7, false, null, GHorseVariant.DONKEY),
   ENDERMAN("Enderman", GEntity.ENDERMAN, 0.7, false),
   ENDERMITE("Endermite", GEntity.ENDERMITE, 0.6, false),
   EVOKER("Evoker", GEntity.EVOKER, 0.6, false),
   FARMER_VILLAGER("Farmer Villager", GEntity.VILLAGER, 0.7, false, GProfession.FARMER),
   GOLD_RABBIT("Gold Rabbit", GEntity.RABBIT, 0.9, false, Type.GOLD),
   GOLEM("Golem", GEntity.IRON_GOLEM, 0.6, false),
   GRAY_HORSE("Gray Horse", GEntity.HORSE, 0.7, false, Color.GRAY, GHorseVariant.HORSE),
   GRAY_LLAMA("Gray Llama", GEntity.LLAMA, 0.6, false, GLlamaColor.GRAY),
   GRAY_SHEEP("Gray Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.GRAY),
   GREEN_SHEEP("Green Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.GREEN),
   GUARDIAN("Guardian", GEntity.GUARDIAN, 0.7, false),
   HUSK("Husk", GEntity.HUSK, 0.6, false, GProfession.HUSK),
   ILLUSIONER("Illusioner", GEntity.ILLUSIONER, 0.6, false),
   LIBRARIAN_VILLAGER("Librarian Villager", GEntity.VILLAGER, 0.7, false, GProfession.LIBRARIAN),
   LIGHT_BLUE_SHEEP("Light Blue Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.LIGHT_BLUE),
   LIME_SHEEP("Lime Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.LIME),
   MAGENTA_SHEEP("Magenta Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.MAGENTA),
   MULE("Mule", GEntity.MULE, 0.7, false, null, GHorseVariant.MULE),
   MUSHROOM_COW("Mushroom Cow", GEntity.MUSHROOM_COW, 0.7, false),
   ORANGE_SHEEP("Orange Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.ORANGE),
   PANDA_AGGRESSIVE("Aggressive Panda", GEntity.PANDA, 0.6, false, GPandaGene.AGGRESSIVE),
   PANDA_BROWN("Brown Panda", GEntity.PANDA, 0.6, false, GPandaGene.BROWN),
   PANDA_LAZY("Lazy Panda", GEntity.PANDA, 0.6, false, GPandaGene.LAZY),
   PANDA_NORMAL("Normal Panda", GEntity.PANDA, 0.6, false, GPandaGene.NORMAL),
   PANDA_PLAYFUL("Playful Panda", GEntity.PANDA, 0.6, false, GPandaGene.PLAYFUL),
   PANDA_WEAK("Weak Panda", GEntity.PANDA, 0.6, false, GPandaGene.WEAK),
   PANDA_WORRIED("Worried Panda", GEntity.PANDA, 0.6, false, GPandaGene.WORRIED),
   PIG("Pig", GEntity.PIG, 0.7, false),
   PIG_ZOMBIE("Pig Zombie", GEntity.PIG_ZOMBIE, 0.6, false),
   PINK_SHEEP("Pink Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.PINK),
   POLAR_BEAR("Polar Bear", GEntity.POLAR_BEAR, 0.6, false),
   POWERED_CREEPER("Powered Creeper", GEntity.CREEPER, 0.7, false, true),
   PRIEST_VILLAGER("Priest Villager", GEntity.VILLAGER, 0.7, false, GProfession.PRIEST),
   PURPLE_SHEEP("Purple Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.PURPLE),
   RED_CAT("Red Cat", GEntity.CAT, 0.7, false, GOcelotType.RED_CAT),
   RED_SHEEP("Red Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.RED),
   SALT_AND_PEPPER_RABBIT("Salt And Pepper Rabbit", GEntity.RABBIT, 0.9, false, Type.SALT_AND_PEPPER),
   SIAMESE_CAT("Siamese Cat", GEntity.CAT, 0.7, false, GOcelotType.SIAMESE_CAT),
   SILVERFISH("Silverfish", GEntity.SILVERFISH, 0.6, false),
   SILVER_SHEEP("Silver Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.LIGHT_GRAY),
   SKELETON_HORSE("Skeleton Horse", GEntity.SKELETON_HORSE, 0.7, false, null, GHorseVariant.SKELETON_HORSE),
   SKELETON("Skeleton", GEntity.SKELETON, 0.7, false, GSkeletonType.NORMAL),
   SNOWMAN("Snowman", GEntity.SNOWMAN, 0.6, false),
   SPIDER("Spider", GEntity.SPIDER, 0.7, false),
   STRAY_SKELETON("Stray Skeleton", GEntity.STRAY, 0.6, false, GSkeletonType.STRAY),
   THE_KILLER_BUNNY_RABBIT("The Killer Bunny Rabbit", GEntity.RABBIT, 0.7, false, Type.THE_KILLER_BUNNY),
   UNDEAD_HORSE("Undead Horse", GEntity.ZOMBIE_HORSE, 0.7, false, null, GHorseVariant.UNDEAD_HORSE),
   VINDICATOR("Vindicator", GEntity.VINDICATOR, 0.6, false),
   WHITE_HORSE("White Horse", GEntity.HORSE, 0.7, false, Color.WHITE, GHorseVariant.HORSE),
   WHITE_LLAMA("White Llama", GEntity.LLAMA, 0.6, false, GLlamaColor.WHITE),
   WHITE_RABBIT("White Rabbit", GEntity.RABBIT, 0.9, false, Type.WHITE),
   WHITE_SHEEP("White Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.WHITE),
   WILD_OCELOT("Wild Ocelot", GEntity.OCELOT, 0.7, false, GOcelotType.WILD_OCELOT),
   WITCH("Witch", GEntity.WITCH, 0.7, false),
   WITHER_SKELETON("Wither Skeleton", GEntity.WITHER_SKELETON, 0.7, false, GSkeletonType.WITHER),
   WOLF("Wolf", GEntity.WOLF, 0.7, false),
   YELLOW_SHEEP("Yellow Sheep", GEntity.SHEEP, 0.7, false, GDyeColor.YELLOW),
   ZOMBIE("Zombie", GEntity.ZOMBIE, 0.6, false),
   ZOMBIE_VILLAGER("Zombie Villager", GEntity.ZOMBIE_VILLAGER, 0.6, false, GProfession.BLACKSMITH),
   RED_LITTLE_HELPER("Red Little Helper", GEntity.ZOMBIE, 0.5, true),
   GREEN_LITTLE_HELPER("Green Little Helper", GEntity.ZOMBIE, 0.5, true);

   private String name;
   private GEntity entityType;
   private boolean baby;
   private double moveSpeed;
   private GDyeColor dyeColor;
   private Color horseColor;
   private GLlamaColor llamaColor;
   private GHorseVariant variant;
   private GParrotVariant parrotVariant;
   private GOcelotType ocelotType;
   private Type rabbitType;
   private GSkeletonType skeletonType;
   private GProfession profession;
   private boolean isPowered;
   private GPandaGene pandaGene;

   GEntityType(String name, GEntity entityType, double moveSpeed, boolean baby) {
      this.name = name;
      this.entityType = entityType;
      this.moveSpeed = moveSpeed;
      this.baby = baby;
      this.dyeColor = null;
      this.horseColor = null;
      this.llamaColor = null;
      this.variant = null;
      this.parrotVariant = null;
      this.ocelotType = null;
      this.rabbitType = null;
      this.skeletonType = null;
      this.profession = null;
      this.isPowered = false;
   }

   GEntityType(String name, GEntity entityType, double moveSpeed, boolean baby, GDyeColor dyeColor) {
      this.name = name;
      this.entityType = entityType;
      this.moveSpeed = moveSpeed;
      this.baby = baby;
      this.dyeColor = dyeColor;
      this.horseColor = null;
      this.llamaColor = null;
      this.variant = null;
      this.parrotVariant = null;
      this.ocelotType = null;
      this.rabbitType = null;
      this.skeletonType = null;
      this.profession = null;
      this.isPowered = false;
   }

   GEntityType(String name, GEntity entityType, double moveSpeed, boolean baby, GLlamaColor llamaColor) {
      this.name = name;
      this.entityType = entityType;
      this.moveSpeed = moveSpeed;
      this.baby = baby;
      this.dyeColor = null;
      this.horseColor = null;
      this.llamaColor = llamaColor;
      this.variant = null;
      this.parrotVariant = null;
      this.ocelotType = null;
      this.rabbitType = null;
      this.skeletonType = null;
      this.profession = null;
      this.isPowered = false;
   }

   GEntityType(String name, GEntity entityType, double moveSpeed, boolean baby, GParrotVariant parrotVariant) {
      this.name = name;
      this.entityType = entityType;
      this.moveSpeed = moveSpeed;
      this.baby = baby;
      this.dyeColor = null;
      this.horseColor = null;
      this.llamaColor = null;
      this.variant = null;
      this.parrotVariant = parrotVariant;
      this.ocelotType = null;
      this.rabbitType = null;
      this.skeletonType = null;
      this.profession = null;
      this.isPowered = false;
   }

   GEntityType(String name, GEntity entityType, double moveSpeed, boolean baby, Color horseColor, GHorseVariant variant) {
      this.name = name;
      this.entityType = entityType;
      this.moveSpeed = moveSpeed;
      this.baby = baby;
      this.dyeColor = null;
      this.horseColor = horseColor;
      this.llamaColor = null;
      this.variant = variant;
      this.parrotVariant = null;
      this.ocelotType = null;
      this.rabbitType = null;
      this.skeletonType = null;
      this.profession = null;
      this.isPowered = false;
   }

   GEntityType(String name, GEntity entityType, double moveSpeed, boolean baby, GOcelotType ocelotType) {
      this.name = name;
      this.entityType = entityType;
      this.moveSpeed = moveSpeed;
      this.baby = baby;
      this.dyeColor = null;
      this.horseColor = null;
      this.llamaColor = null;
      this.variant = null;
      this.parrotVariant = null;
      this.ocelotType = ocelotType;
      this.rabbitType = null;
      this.skeletonType = null;
      this.profession = null;
      this.isPowered = false;
   }

   GEntityType(String name, GEntity entityType, double moveSpeed, boolean baby, Type rabbitType) {
      this.name = name;
      this.entityType = entityType;
      this.moveSpeed = moveSpeed;
      this.baby = baby;
      this.dyeColor = null;
      this.horseColor = null;
      this.llamaColor = null;
      this.variant = null;
      this.parrotVariant = null;
      this.ocelotType = null;
      this.rabbitType = rabbitType;
      this.skeletonType = null;
      this.profession = null;
      this.isPowered = false;
   }

   GEntityType(String name, GEntity entityType, double moveSpeed, boolean baby, GSkeletonType skeletonType) {
      this.name = name;
      this.entityType = entityType;
      this.moveSpeed = moveSpeed;
      this.baby = baby;
      this.dyeColor = null;
      this.horseColor = null;
      this.llamaColor = null;
      this.variant = null;
      this.parrotVariant = null;
      this.ocelotType = null;
      this.rabbitType = null;
      this.skeletonType = skeletonType;
      this.profession = null;
      this.isPowered = false;
   }

   GEntityType(String name, GEntity entityType, double moveSpeed, boolean baby, GProfession profession) {
      this.name = name;
      this.entityType = entityType;
      this.moveSpeed = moveSpeed;
      this.baby = baby;
      this.dyeColor = null;
      this.horseColor = null;
      this.llamaColor = null;
      this.variant = null;
      this.parrotVariant = null;
      this.ocelotType = null;
      this.rabbitType = null;
      this.skeletonType = null;
      this.profession = profession;
      this.isPowered = false;
   }

   GEntityType(String name, GEntity entityType, double moveSpeed, boolean baby, boolean isPowered) {
      this.name = name;
      this.entityType = entityType;
      this.moveSpeed = moveSpeed;
      this.baby = baby;
      this.dyeColor = null;
      this.horseColor = null;
      this.llamaColor = null;
      this.variant = null;
      this.parrotVariant = null;
      this.ocelotType = null;
      this.rabbitType = null;
      this.skeletonType = null;
      this.profession = null;
      this.isPowered = isPowered;
   }

   GEntityType(String name, GEntity entityType, double moveSpeed, boolean baby, GPandaGene pandaGene) {
      this(name, entityType, moveSpeed, baby);
      this.pandaGene = pandaGene;
   }

   public String getName() {
      return this.name;
   }

   public GEntity getGEntity() {
      return this.entityType;
   }

   public double getMoveSpeed() {
      return this.moveSpeed;
   }

   public double setMoveSpeed(double speed) {
      return this.moveSpeed = speed;
   }

   public boolean isBaby() {
      return this.baby;
   }

   public DyeColor getDyeColor() {
      return this.dyeColor.getColor();
   }

   public Variant getVariant() {
      return this.variant.toHorseVariant();
   }

   public org.bukkit.entity.Parrot.Variant getParrotVariant() {
      return this.parrotVariant.toParrotVariant();
   }

   public Color getHorseColor() {
      return this.horseColor;
   }

   public org.bukkit.entity.Llama.Color getLlamaColor() {
      return this.llamaColor == null ? null : this.llamaColor.toLlamaColor();
   }

   public GOcelotType getOcelotType() {
      return this.ocelotType;
   }

   public Type getRabbitType() {
      return this.rabbitType;
   }

   public SkeletonType getSkeletonType() {
      return this.skeletonType == null ? null : this.skeletonType.toSkeletonType();
   }

   public Profession getProfession() {
      return this.profession == null ? null : this.profession.toProfession();
   }

   public boolean getIsPowered() {
      return this.isPowered;
   }

   public GPandaGene getPandaGene() {
      return this.pandaGene;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public static GEntityType gValueOf(String name) throws NullPointerException {
      for (GEntityType type : values()) {
         if (type.getName().equalsIgnoreCase(name)) {
            return type;
         }
      }

      return null;
   }
}
