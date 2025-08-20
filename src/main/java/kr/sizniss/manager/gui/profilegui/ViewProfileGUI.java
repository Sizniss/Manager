package kr.sizniss.manager.gui.profilegui;

import kr.sizniss.manager.gui.ProfileGUI;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.profile.PlayerProfile;
import org.bukkit.profile.PlayerTextures;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.UUID;

import static kr.sizniss.manager.Manager.plugin;

public class ViewProfileGUI {

    private Inventory inventory;

    private Player player;
    private int page;


    public ViewProfileGUI(Player player) {
        new ViewProfileGUI(player, 0);
    }
    public ViewProfileGUI(Player player, int page) {

        this.player = player;
        this.page = page;

        CreateGUI(); // GUI 생성
        Bukkit.getPluginManager().registerEvents(new Event(), plugin); // 이벤트 등록

    }


    // GUI 생성
    private void CreateGUI() {

        // 인벤토리 생성
        inventory = Bukkit.createInventory(player, 54, "프로필 - 조회 (Page." + (page + 1) + ")");


        // 검은색 색유리 판
        ItemStack blackPane = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
        ItemMeta blackPaneMeta = blackPane.getItemMeta();
        blackPaneMeta.setDisplayName("§f");
        blackPane.setItemMeta(blackPaneMeta);

        // 하얀색 색유리 판
        ItemStack whitePane = new ItemStack(Material.WHITE_STAINED_GLASS_PANE);
        ItemMeta whitePaneMeta = whitePane.getItemMeta();
        whitePaneMeta.setDisplayName("§f");
        whitePane.setItemMeta(whitePaneMeta);

        // 이전
        ItemStack prevPage = new ItemStack(Material.PLAYER_HEAD, 1, Short.parseShort("3"));
        SkullMeta prevPageMeta = (SkullMeta) prevPage.getItemMeta();
        PlayerProfile prevPageProfile = Bukkit.createPlayerProfile(UUID.randomUUID());
        PlayerTextures prevPageTextures = prevPageProfile.getTextures();
        prevPageMeta.setDisplayName("§f이전");
        try {
            prevPageTextures.setSkin(new URL("http://textures.minecraft.net/texture/1c0646a28b451da74394e698b04fac935ba1975f42829067a0fbfed181a36594"));
        }
        catch (MalformedURLException exception) {
            exception.printStackTrace();
        }
        prevPageProfile.setTextures(prevPageTextures);
        prevPageMeta.setOwnerProfile(prevPageProfile);
        prevPage.setItemMeta(prevPageMeta);

        // 다음
        ItemStack nextPage = new ItemStack(Material.PLAYER_HEAD, 1, Short.parseShort("3"));
        SkullMeta nextPageMeta = (SkullMeta) nextPage.getItemMeta();
        PlayerProfile nextPageProfile = Bukkit.createPlayerProfile(UUID.randomUUID());
        PlayerTextures nextPageTextures = nextPageProfile.getTextures();
        nextPageMeta.setDisplayName("§f다음");
        try {
            nextPageTextures.setSkin(new URL("http://textures.minecraft.net/texture/d63682f19de496cb3c314d629d3fc1f425e66025282d2ce8a1f0e22476c01c04"));
        }
        catch (MalformedURLException exception) {
            exception.printStackTrace();
        }
        nextPageProfile.setTextures(nextPageTextures);
        nextPageMeta.setOwnerProfile(nextPageProfile);
        nextPage.setItemMeta(nextPageMeta);


        // 플레이어 머리
        ItemStack head = new ItemStack(Material.PLAYER_HEAD, 1, Short.parseShort("3"));
        SkullMeta headMeta = (SkullMeta) head.getItemMeta();
        headMeta.setDisplayName("§f" + player.getName());
        headMeta.setOwner(player.getName());
        head.setItemMeta(headMeta);

        // 머리
        ArrayList<Player> onlinePlayers = new ArrayList<>(Bukkit.getOnlinePlayers());
        ArrayList<ItemStack> heads = new ArrayList<ItemStack>();
        for (Player onlinePlayer : onlinePlayers) {
            if (onlinePlayer.equals(player)) continue;
            ItemStack item = new ItemStack(Material.PLAYER_HEAD, 1, Short.parseShort("3"));
            SkullMeta itemMeta = (SkullMeta) item.getItemMeta();
            itemMeta.setDisplayName("§f" + onlinePlayer.getName());
            itemMeta.setOwner(onlinePlayer.getName());
            item.setItemMeta(itemMeta);
            heads.add(item);
        }
        int playerCount = heads.size();


        // 슬롯에 아이템 할당
        inventory.setItem(1, head);

        for (int i = 10; i < 45; i++) inventory.setItem(i, whitePane);

        for (int i = 9; i < 9 + (playerCount - 36 * page); i++) inventory.setItem(i, heads.get(i - 9));

        for (int i = 44; i >= (Math.max(9 + (playerCount - 36 * page), 9)); i--) inventory.setItem(i, whitePane);

        inventory.setItem(45, prevPage);
        inventory.setItem(53, nextPage);

        inventory.setItem(0, blackPane);
        for (int i = 2; i < 9; i++) inventory.setItem(i, blackPane);
        for(int i = 46; i < 53; i++) inventory.setItem(i, blackPane);


        // 인벤토리 열기
        player.openInventory(inventory);

    }


    // 이벤트 리스너
    private class Event implements Listener {

        // 인벤토리 클릭
        @EventHandler
        private void InventoryClickEvent(InventoryClickEvent event) {

            // 클릭한 인벤토리가 없을 경우
            if (event.getClickedInventory() == null) {
                return;
            }

            // 클릭한 인벤토리가 해당 인벤토리가 아닐 경우
            if (!event.getClickedInventory().equals(inventory)) {
                return;
            }

            event.setCancelled(true); // 이벤트 취소

            // 인벤토리 클릭자가 플레이어가 아닐 경우
            if (!event.getWhoClicked().equals(player)) {
                return;
            }

            // 클릭한 아이템이 공기일 경우
            if (event.getCurrentItem().getType() == Material.AIR) {
                return;
            }


            String name = event.getCurrentItem().getItemMeta().getDisplayName();

            if (name == null || name.equals("§f")) {
                return;
            }

            else if (name.contains("이전")) {
                if (page > 0) new ViewProfileGUI(player, page - 1);
            }

            else if (name.contains("다음")) {
                new ViewProfileGUI(player, page + 1);
            }


            int slot = event.getSlot();
            if (45 > slot && slot >= 9) {
                OfflinePlayer targetPlayer = Bukkit.getOfflinePlayer(name.replace("§f", ""));
                new ProfileGUI(player, targetPlayer);
            }

        }

        // 인벤토리 닫기
        @EventHandler
        private void InventoryCloseEvent(InventoryCloseEvent event) {

            // 닫힌 인벤토리가 해당 인벤토리가 아닐 경우
            if (!event.getInventory().equals(inventory)) {
                return;
            }

            HandlerList.unregisterAll(this); // 이벤트 등록 해제

        }

    }

}
