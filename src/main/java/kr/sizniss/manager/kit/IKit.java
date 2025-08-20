package kr.sizniss.manager.kit;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public interface IKit {

    ItemStack getKit();
    void setKit(ItemStack kit);
    String getKitKey();
    void setKitKey(String kitKey);
    String getKitName();
    void setKitName(String kitName);
    Material getKitType();
    void setKitType(Material kitType);

    ItemStack createKit();
    boolean checkKit(ItemStack kit);

}
