package com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types;

import org.bukkit.entity.Panda.Gene;

public enum GPandaGene {
   NORMAL("normal", 0, false),
   LAZY("lazy", 1, false),
   WORRIED("worried", 2, false),
   PLAYFUL("playful", 3, false),
   BROWN("brown", 4, true),
   WEAK("weak", 5, true),
   AGGRESSIVE("aggressive", 6, false);

   private String name;
   private int id;
   private boolean recessive;

   GPandaGene(String name, int id, boolean recessive) {
      this.id = id;
      this.name = name;
      this.recessive = recessive;
   }

   public String getName() {
      return this.name;
   }

   public int getId() {
      return this.id;
   }

   public boolean isRecessive() {
      return this.recessive;
   }

   public Gene getGene() {
      return Gene.values()[this.id];
   }

   public static GPandaGene valueOfById(int id) {
      for (GPandaGene gene : values()) {
         if (gene.getId() == id) {
            return gene;
         }
      }

      return NORMAL;
   }

   public static GPandaGene valueOfByName(String name) {
      for (GPandaGene gene : values()) {
         if (gene.getName().equals(name)) {
            return gene;
         }
      }

      return NORMAL;
   }
}
