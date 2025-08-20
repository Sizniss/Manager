package kr.sizniss.manager.kit;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;
import java.util.Map;

import static kr.sizniss.manager.Manager.plugin;

public class Kit implements IKit {

    public static Map<String, Class<? extends IKit>> kitClasses;
    public static List<IKit> kitInstances;

    private ItemStack kit;
    private String kitKey;

    private String kitName;
    private Material kitType;


    public Kit(String kitName,
                   Material kitType) {

        this.kitName = kitName;
        this.kitType = kitType;

        this.kitKey = toString();
        this.kit = createKit();

    }


    public ItemStack getKit() {
        return kit;
    }
    public void setKit(ItemStack kit) {
        this.kit = kit;
    }
    public String getKitKey() {
        return kitKey;
    }
    public void setKitKey(String kitKey) {
        this.kitKey = kitKey;
    }
    public String getKitName() {
        return kitName;
    }
    public void setKitName(String kitName) {
        this.kitName = kitName;
    }
    public Material getKitType() {
        return kitType;
    }
    public void setKitType(Material kitType) {
        this.kitType = kitType;
    }

    // 키트 생성
    public ItemStack createKit() {

        ItemStack kit = new ItemStack(getKitType());

        ItemMeta kitMeta = kit.getItemMeta();
        kitMeta.getPersistentDataContainer().set(new NamespacedKey(plugin, "kitKey"), PersistentDataType.STRING, getKitKey());
        kit.setItemMeta(kitMeta);

        return kit;

    }

    // 키트 식별
    public boolean checkKit(ItemStack kit) {

        // 키트가 없을 경우
        if (kit == null) return false;

        ItemMeta kitMeta = kit.getItemMeta();

        // 키트 아이템 메타가 없을 경우
        if (kitMeta == null) return false;

        if (kitKey.equals(kitMeta.getPersistentDataContainer().get(new NamespacedKey(plugin, "kitKey"), PersistentDataType.STRING))) {
            this.kit = kit;
            return true;
        }

        else return false;

    }

}
