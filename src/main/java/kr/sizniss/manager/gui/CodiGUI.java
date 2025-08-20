package kr.sizniss.manager.gui;

import kr.sizniss.data.Data;
import kr.sizniss.data.codi.Codi;
import kr.sizniss.data.option.Option;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.ArrayList;

import static kr.sizniss.manager.Manager.plugin;

public class CodiGUI {

    private Inventory inventory;

    private Player player;
    private OfflinePlayer targetPlayer;

    private int task;

    private Codi codi;
    private Option option;

    private ArrayList<Material> colorBlocks;
    private ArrayList<String> colorTexts;


    public CodiGUI(Player player, OfflinePlayer targetPlayer) {

        this.player = player;
        this.targetPlayer = targetPlayer;

        codi = Data.codi;
        option = Data.option;


        colorBlocks = new ArrayList<Material>();
        colorBlocks.add(Material.WHITE_WOOL);
        colorBlocks.add(Material.LIME_WOOL);
        colorBlocks.add(Material.LIGHT_BLUE_WOOL);
        colorBlocks.add(Material.PINK_WOOL);
        colorBlocks.add(Material.MAGENTA_WOOL);
        colorBlocks.add(Material.YELLOW_WOOL);

        colorTexts = new ArrayList<String>();
        colorTexts.add("§f하얀색");
        colorTexts.add("§a연두색");
        colorTexts.add("§b하늘색");
        colorTexts.add("§c분홍색");
        colorTexts.add("§d자홍색");
        colorTexts.add("§e노란색");


        CreateGUI(); // GUI 생성
        Bukkit.getPluginManager().registerEvents(new Event(), plugin); // 이벤트 등록

    }


    // GUI 생성
    private void CreateGUI() {

        // 인벤토리 생성
        inventory = Bukkit.createInventory(player, 54, "코디");


        // 검은색 색유리 판
        ItemStack blackPane = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
        ItemMeta blackPaneMeta = blackPane.getItemMeta();
        blackPaneMeta.setDisplayName("§f");
        blackPane.setItemMeta(blackPaneMeta);

        // 레일
        ItemStack rail = new ItemStack(Material.RAIL);
        ItemMeta railMeta = rail.getItemMeta();
        railMeta.setDisplayName("§f");
        rail.setItemMeta(railMeta);


        // 테두리
        ItemStack border = new ItemStack(Material.PAINTING);
        ItemMeta borderMeta = border.getItemMeta();
        borderMeta.setDisplayName("§f테두리");
        border.setItemMeta(borderMeta);

        // 칭호
        ItemStack prefix = new ItemStack(Material.ITEM_FRAME);
        ItemMeta prefixMeta = prefix.getItemMeta();
        prefixMeta.setDisplayName("§f칭호");
        prefix.setItemMeta(prefixMeta);

        // 닉네임
        ItemStack nick = new ItemStack(Material.NAME_TAG);
        ItemMeta nickMeta = nick.getItemMeta();
        nickMeta.setDisplayName("§f닉네임");
        nick.setItemMeta(nickMeta);

        // 채팅
        ItemStack chat = new ItemStack(Material.OAK_SIGN);
        ItemMeta chatMeta = chat.getItemMeta();
        chatMeta.setDisplayName("§f채팅");
        chat.setItemMeta(chatMeta);


        // 플레이어
        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta headMeta = (SkullMeta) head.getItemMeta();
        headMeta.setDisplayName("§f" + targetPlayer.getName());
        headMeta.setOwner(targetPlayer.getName());
        head.setItemMeta(headMeta);


        int partSize = codi.getParts().size();
        int colorSize = codi.getColors().size();
        ItemStack[][] colorStacks = new ItemStack[partSize][colorSize];
        ItemMeta[][] colorMetas = new ItemMeta[partSize][colorSize];
        for (int a = 0; a < partSize; a++) {
            String part = codi.getParts().get(a);
            for (int b = 0; b < colorSize; b++) {
                String color = codi.getColors().get(b);

                if (codi.getColor(targetPlayer, part, color)) {
                    colorStacks[a][b] = new ItemStack(colorBlocks.get(b));
                    colorMetas[a][b] = colorStacks[a][b].getItemMeta();
                    colorMetas[a][b].setDisplayName(colorTexts.get(b));
                    if (option.getCodi(targetPlayer, part).equals(color)) {
                        colorMetas[a][b].setDisplayName(colorMetas[a][b].getDisplayName() + " §5선택됨");
                        colorMetas[a][b].addEnchant(Enchantment.LOOTING, 1, true);
                        colorMetas[a][b].addItemFlags(ItemFlag.HIDE_ENCHANTS);
                    }
                }
                else {
                    colorStacks[a][b] = new ItemStack(Material.GRAY_STAINED_GLASS);
                    colorMetas[a][b] = colorStacks[a][b].getItemMeta();
                    colorMetas[a][b].setDisplayName(colorTexts.get(b));
                }
                colorStacks[a][b].setItemMeta(colorMetas[a][b]);

            }
        }


        // 슬롯에 아이템 할당
        inventory.setItem(1, head);

        inventory.setItem(9, border);
        inventory.setItem(18, prefix);
        inventory.setItem(27, nick);
        inventory.setItem(36, chat);

        for (int i = 0; i < 6; i++) inventory.setItem(11 + i, colorStacks[0][i]);
        for (int i = 0; i < 6; i++) inventory.setItem(20 + i, colorStacks[1][i]);
        for (int i = 0; i < 6; i++) inventory.setItem(29 + i, colorStacks[2][i]);
        for (int i = 0; i < 6; i++) inventory.setItem(38 + i, colorStacks[3][i]);

        inventory.setItem(0, blackPane);
        for (int i = 2; i < 9; i++) inventory.setItem(i, blackPane);
        for (int i = 45; i < 54; i++) inventory.setItem(i, blackPane);

        for (int i = 10; i < 45; i += 9) inventory.setItem(i, rail);
        for (int i = 17; i < 45; i += 9) inventory.setItem(i, rail);


        // 인벤토리 열기
        player.openInventory(inventory);


        // GUI 갱신
        task = Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> {
            new CodiGUI(player, targetPlayer);
        }, 20L);

    }


    // 이벤트 리스너
    private class Event implements Listener {

        // 인벤토리 클릭
        @EventHandler
        private void InventoryClickEvent(InventoryClickEvent event) {

            // 클릭한 인벤토리가 없을 경우
            if (event.getClickedInventory() == null) return;

            // 클릭한 인벤토리가 해당 인벤토리가 아닐 경우
            if (!event.getClickedInventory().equals(inventory)) return;

            event.setCancelled(true); // 이벤트 취소

            // 인벤토리 클릭자가 플레이어가 아닐 경우
            if (!event.getWhoClicked().equals(player)) return;

            // 클릭한 아이템이 공기일 경우
            if (event.getCurrentItem().getType() == Material.AIR) return;

            // 플레이어와 대상이 다를 경우
            if (!player.equals(targetPlayer)) return;


            int slot = event.getSlot();
            for (int a = 11; a < 45; a += 9) {
                String part = codi.getParts().getFirst();
                String color = codi.getColors().getFirst();
                boolean isClicked = false;

                for (int b = 0; b < 6; b++) {
                    if (slot == a + b) {
                        part = codi.getParts().get(a / 9 - 1);
                        color = codi.getColors().get(b);
                        isClicked = true;
                        break;
                    }
                }

                if (!isClicked) continue;

                if (codi.getColor(targetPlayer, part, color)) {
                    option.setCodi(targetPlayer, part, color); // 데이터 변경
                }

                new CodiGUI(player, targetPlayer); // 'Codi' 창 열기

            }

        }

        // 인벤토리 닫기
        @EventHandler
        private void InventoryCloseEvent(InventoryCloseEvent event) {

            // 닫힌 인벤토리가 해당 인벤토리가 아닐 경우
            if (!event.getInventory().equals(inventory)) return;

            Bukkit.getScheduler().cancelTask(task); // GUI 갱신 중지
            HandlerList.unregisterAll(this); // 이벤트 등록 해제

        }

    }

}
