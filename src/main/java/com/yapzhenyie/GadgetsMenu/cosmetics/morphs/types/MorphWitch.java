package com.yapzhenyie.GadgetsMenu.cosmetics.morphs.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.util.UUID;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.util.Vector;

public class MorphWitch extends Morph {
   private int[] potion1 = new int[]{0, 8193, 8194, 8195, 8197, 8198, 8201, 8203, 8205, 8206, 8207, 8196, 8200, 8202, 8204};
   private int[] potion2 = new int[]{16385, 16386, 16419, 16388, 16453, 16422, 16424, 16393, 16426, 16395, 16460, 16429, 16430};

   public MorphWitch(UUID uuid) {
      super(uuid, MorphType.WITCH);
   }

   @Override
   public void onClick() {
      ThrownPotion potion = (ThrownPotion)this.getPlayer()
         .launchProjectile(ThrownPotion.class, this.getPlayer().getLocation().getDirection().multiply(1.25).add(new Vector(0.0, 0.1, 0.0)));
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         potion.setItem(
            GadgetsMenu.getNMSManager()
               .getPotionFromId(
                  new ItemStack(EnumMaterial.SPLASH_POTION.getType(), 1),
                  EnumMaterial.SPLASH_POTION,
                  this.potion1[GadgetsMenu.random().nextInt(this.potion1.length)]
               )
         );
      } else {
         potion.setItem(new ItemStack(EnumMaterial.POTION.getType(), 1, (byte)this.potion2[GadgetsMenu.random().nextInt(this.potion2.length)]));
      }

      potion.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      SoundEffect.ENTITY_SPLASH_POTION_THROW.playSound(potion.getLocation());
   }

   @Override
   public void onUpdate() {
   }

   @Override
   public void onClear() {
      HandlerList.unregisterAll(this);
   }
}
