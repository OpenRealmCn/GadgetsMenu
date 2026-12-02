package com.yapzhenyie.GadgetsMenu.utils.discount;

import com.yapzhenyie.GadgetsMenu.configuration.CustomConfiguration;
import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import java.util.List;

public class ItemCostDiscountManager {
   public static void loadDiscountGroups() {
      CustomConfiguration config = FileManager.getConfigFile();
      if (config.get("Item-Cost-Discount.Discount-Rates") != null) {
         for (String name : config.getConfigurationSection("Item-Cost-Discount.Discount-Rates").getKeys(false)) {
            int priority = config.getInt("Item-Cost-Discount.Discount-Rates." + name + ".Priority");
            String permission = config.getString("Item-Cost-Discount.Discount-Rates." + name + ".Permission");
            int rate = config.getInt("Item-Cost-Discount.Discount-Rates." + name + ".Rate");
            List<String> enoughMysteryDustLore = config.getStringList("Item-Cost-Discount.Discount-Rates." + name + ".Lore.Enough-Mystery-Dust");
            List<String> notEnoughMysteryDustLore = config.getStringList("Item-Cost-Discount.Discount-Rates." + name + ".Lore.Not-Enough-Mystery-Dust");
            new ItemCostDiscount(name, priority, permission, rate, enoughMysteryDustLore, notEnoughMysteryDustLore);
         }
      }

      ItemCostDiscount.arrangeDiscountGroups();
   }
}
