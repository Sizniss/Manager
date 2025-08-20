package kr.sizniss.manager.gui;

import kr.sizniss.data.Data;
import kr.sizniss.data.connection.Connection;
import kr.sizniss.data.money.Money;
import kr.sizniss.data.record.Record;
import kr.sizniss.data.warning.Warning;
import kr.sizniss.manager.gui.profilegui.ViewProfileGUI;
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

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import static kr.sizniss.manager.Manager.plugin;

public class ProfileGUI {

    private Inventory inventory;

    private Player player;
    private OfflinePlayer targetPlayer;

    private int task;

    private Connection connection;
    private Warning warning;
    private Record record;
    private Money money;


    public ProfileGUI(Player player, OfflinePlayer targetPlayer) {

        this.player = player;
        this.targetPlayer = targetPlayer;

        connection = Data.connection;
        warning = Data.warning;
        record = Data.record;
        money = Data.money;

        CreateGUI(); // GUI 생성
        Bukkit.getPluginManager().registerEvents(new Event(), plugin); // 이벤트 등록

    }


    // GUI 생성
    private void CreateGUI() {

        // 인벤토리 생성
        inventory = Bukkit.createInventory(player, 36, "프로필" + (player == targetPlayer ? "" : " - 조회 - " + targetPlayer.getName()));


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


        // 플레이어
        ItemStack head = new ItemStack(Material.PLAYER_HEAD, 1, Short.parseShort("3"));
        SkullMeta headMeta = (SkullMeta) head.getItemMeta();
        headMeta.setDisplayName("§f" + targetPlayer.getName());
        if (player.hasPermission("manager.op")) {
            ArrayList<String> headLore = new ArrayList<String>();
            headLore.add("");
            headLore.add("§fName: §7" + connection.getName(targetPlayer));
            headLore.add("§fNameList: §7" + connection.getNameList(targetPlayer));
            headLore.add("§fIp: §7" + connection.getIp(targetPlayer));
            headLore.add("§fIpList: §7" + connection.getIpList(targetPlayer));
            headLore.add("§fLastDate: §7" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(connection.getLastDate(targetPlayer)));
            headLore.add("§fCount: §7" + new DecimalFormat("###,###").format(connection.getCount(targetPlayer)));
            headMeta.setLore(headLore);
        }
        headMeta.setOwner(targetPlayer.getName());
        head.setItemMeta(headMeta);

        // 조회
        ItemStack view = new ItemStack(Material.ENDER_EYE);
        ItemMeta viewMeta = view.getItemMeta();
        viewMeta.setDisplayName("§f조회");
        view.setItemMeta(viewMeta);

        // 전적
        ItemStack iRecord = new ItemStack(Material.BOOK, 1);
        ItemMeta iRecordMeta = iRecord.getItemMeta();
        iRecordMeta.setDisplayName("§f전적");
        ArrayList<String> iRecordLore = new ArrayList<String>();
        iRecordLore.add("");
        iRecordLore.add("§f라운드: §7" + new DecimalFormat("###,###").format(record.getRecord(targetPlayer, "Win") + record.getRecord(targetPlayer, "Lose")));
        // iRecordLore.add("§f승리: §7" + new DecimalFormat("###,###").format(record.getRecord(targetPlayer, "Win")));
        // iRecordLore.add("§f패배: §7" + new DecimalFormat("###,###").format(record.getRecord(targetPlayer, "Lose")));
        iRecordLore.add("");
        iRecordLore.add("§f킬: §7" + new DecimalFormat("###,###").format(record.getRecord(targetPlayer, "Kill")));
        iRecordLore.add("§f치유: §7" + new DecimalFormat("###,###").format(record.getRecord(targetPlayer, "Cure")));
        // iRecordLore.add("§f데스: §7" + new DecimalFormat("###,###").format(record.getRecord(targetPlayer, "Death")));
        iRecordLore.add("");
        iRecordLore.add("§f탈주: §7" + new DecimalFormat("###,###").format(record.getRecord(targetPlayer, "Escape")));
        iRecordMeta.setLore(iRecordLore);
        iRecord.setItemMeta(iRecordMeta);

        // 경고
        ItemStack iWarn = new ItemStack(Material.PAPER, 1);
        ItemMeta iWarnMeta = iWarn.getItemMeta();
        iWarnMeta.setDisplayName("§f" + warning.getWarnCount(targetPlayer) + " 경고");
        if (warning.getTotalWarnCount(targetPlayer) > 0) {
            ArrayList<String> iWarnLore = new ArrayList<String>();
            iWarnLore.add("");
            for (int i = 0; i < warning.getTotalWarnCount(targetPlayer); i++) {
                if (warning.isInvaliedWarn(targetPlayer, i)) {
                    iWarnLore.add("§f- §7" + i + ": §7§mDate: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(warning.getWarnDate(targetPlayer, i)));
                    iWarnLore.add("   §0. §7§mExecutor: " + warning.getWarnExecutor(targetPlayer, i).getName());
                    iWarnLore.add("   §0. §7§mReason: " + warning.getWarnReason(targetPlayer, i));
                }
                else {
                    iWarnLore.add("§f- §7" + i + ": §7Date: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(warning.getWarnDate(targetPlayer, i)));
                    iWarnLore.add("   §0. §7Executor: " + warning.getWarnExecutor(targetPlayer, i).getName());
                    iWarnLore.add("   §0. §7Reason: " + warning.getWarnReason(targetPlayer, i));
                }
            }
            iWarnMeta.setLore(iWarnLore);
        }
        iWarn.setItemMeta(iWarnMeta);

        // 캐시
        ItemStack cash = new ItemStack(Material.MAP, 1);
        ItemMeta cashMeta = cash.getItemMeta();
        cashMeta.setDisplayName("§f" + new DecimalFormat("###,###").format(money.getMoney(targetPlayer, "Cash")) + " 캐시");
        cash.setItemMeta(cashMeta);

        // 골드
        ItemStack gold = new ItemStack(Material.GOLD_INGOT, 1);
        ItemMeta goldMeta = gold.getItemMeta();
        goldMeta.setDisplayName("§e" + new DecimalFormat("###,###").format(money.getMoney(targetPlayer, "Gold")) + " 골드");
        gold.setItemMeta(goldMeta);

        // 다이아몬드
        ItemStack diamond = new ItemStack(Material.DIAMOND, 1);
        ItemMeta diamondMeta = diamond.getItemMeta();
        diamondMeta.setDisplayName("§b" + new DecimalFormat("###,###").format(money.getMoney(targetPlayer, "Diamond")) + " 다이아몬드");
        diamond.setItemMeta(diamondMeta);

        // 에메랄드
        ItemStack emerald = new ItemStack(Material.EMERALD, 1);
        ItemMeta emeraldMeta = emerald.getItemMeta();
        emeraldMeta.setDisplayName("§a" + new DecimalFormat("###,###").format(money.getMoney(targetPlayer, "Emerald")) + " 에메랄드");
        emerald.setItemMeta(emeraldMeta);


        // 슬롯에 아이템 할당
        inventory.setItem(1, head);
        inventory.setItem(7, player == targetPlayer ? view : blackPane);
        inventory.setItem(11, iRecord);
        inventory.setItem(20, iWarn);
        inventory.setItem(14, cash);
        inventory.setItem(15, gold);
        inventory.setItem(23, diamond);
        inventory.setItem(24, emerald);

        inventory.setItem(0, blackPane);
        for (int i = 2; i < 7; i++) inventory.setItem(i, blackPane);
        inventory.setItem(8, blackPane);
        inventory.setItem(9, blackPane);
        inventory.setItem(17, blackPane);
        inventory.setItem(18, blackPane);
        inventory.setItem(26, blackPane);
        for (int i = 27; i < 36; i++) inventory.setItem(i, blackPane);

        inventory.setItem(10, whitePane);
        inventory.setItem(12, whitePane);
        inventory.setItem(13, whitePane);
        inventory.setItem(16, whitePane);
        inventory.setItem(19, whitePane);
        inventory.setItem(21, whitePane);
        inventory.setItem(22, whitePane);
        inventory.setItem(25, whitePane);


        // 인벤토리 열기
        player.openInventory(inventory);


        // GUI 갱신
        task = Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> {
            new ProfileGUI(player, targetPlayer);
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


            String name = event.getCurrentItem().getItemMeta().getDisplayName();

            if (name.contains("조회")) {
                new ViewProfileGUI(player); // 'ViewProfile' 창 열기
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
