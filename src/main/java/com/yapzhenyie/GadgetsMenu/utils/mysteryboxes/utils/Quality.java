package com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.utils;

public enum Quality {
   ONE_STAR("One Star", 1, 4, 1, 1, 1),
   TWO_STAR("Two Star", 2, 3, 2, 1, 1),
   THREE_STAR("Three Star", 3, 2, 2, 2, 1),
   FOUR_STAR("Four Star", 4, 1, 1, 2, 3),
   FIVE_STAR("Five Star", 5, 0, 1, 2, 4);

   private String name;
   private int quality;
   private int includedCommonItem;
   private int includedRareItem;
   private int includedEpicItem;
   private int includedLegendaryItem;

   Quality(String name, int quality, int includedCommonItem, int includedRareItem, int includedEpicItem, int includedLegendaryItem) {
      this.name = name;
      this.quality = quality;
      this.includedCommonItem = includedCommonItem;
      this.includedRareItem = includedRareItem;
      this.includedEpicItem = includedEpicItem;
      this.includedLegendaryItem = includedLegendaryItem;
   }

   public String getName() {
      return this.name;
   }

   public int getQuality() {
      return this.quality;
   }

   public int getIncludedCommonItem() {
      return this.includedCommonItem;
   }

   public int getIncludedRareItem() {
      return this.includedRareItem;
   }

   public int getIncludedEpicItem() {
      return this.includedEpicItem;
   }

   public int getIncludedLegendaryItem() {
      return this.includedLegendaryItem;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public static Quality valueOfByInteger(int quality) throws NullPointerException {
      for (Quality type : values()) {
         if (type.getQuality() == quality) {
            return type;
         }
      }

      return null;
   }
}
