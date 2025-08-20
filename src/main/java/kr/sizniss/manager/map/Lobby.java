package kr.sizniss.manager.map;

import com.google.gson.JsonObject;
import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import kr.sizniss.data.money.Donation;
import kr.sizniss.data.money.Money;
import kr.sizniss.manager.gui.CodiGUI;
import kr.sizniss.manager.gui.LinkGUI;
import kr.sizniss.manager.gui.ProfileGUI;
import kr.sizniss.manager.gui.RuleGUI;
import kr.sizniss.zombieSurvival.Data;
import kr.sizniss.zombieSurvival.Manager;
import kr.sizniss.zombieSurvival.ZombieSurvival;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.EquipmentSlot;

import java.io.File;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.UUID;

import static kr.sizniss.manager.Manager.plugin;
import static kr.sizniss.manager.Manager.utility;

public class Lobby implements Listener {

    kr.sizniss.data.Data data;
    Money money;
    Donation donation;


    public Lobby() {

        Bukkit.getScheduler().runTaskLater(plugin, () -> {

            data = kr.sizniss.data.Data.plugin;
            money = kr.sizniss.data.Data.money;
            donation = kr.sizniss.data.Data.donation;

            // 순위 갱신
            UpdateRanking();

        }, 0);

        // 타이머
        Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, this::Timer, 1, 1);

    }


    // 플레이어 이동
    @EventHandler
    private void PlayerMoveEvent(PlayerMoveEvent event) {

        Player player = event.getPlayer();
        World world = Bukkit.getWorld("world");

        // 포탈
        if (utility.isBetweenLocations(player.getLocation(),
                new Location(world, 8, 65, 51),
                new Location(world, -7, 47, 50))) {

            Manager manager = ZombieSurvival.manager;

            // 플레이어를 게임에 추가
            if (!manager.AddPlayer(player)) {

                Data data = ZombieSurvival.data;

                // 플레이어를 대기실로 위치 이동
                player.teleport(data.getWaitingRoomLocation());

            }

        }

    }


    // 플레이어의 상호작용
    @EventHandler
    private void PlayerInteractEvent(PlayerInteractEvent event) {

        // 블럭을 우클릭한 것이 아닐 경우
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;

        Player player = event.getPlayer();
        World world = Bukkit.getWorld("world");
        Location blockLocation = event.getClickedBlock().getLocation();

        if (blockLocation.equals(new Location(world, -10, 51, -10))) {
            new ProfileGUI(player, player); // 'Profile' 창 열기
        }

        else if (blockLocation.equals(new Location(world, -5, 51, -13))) {
            new CodiGUI(player, player); // 'Codi' 창 열기
        }

    }


    // 플레이어의 엔티티 상호작용
    @EventHandler
    private void PlayerInteractEntityEvent(PlayerInteractEntityEvent event) {

        Player player = event.getPlayer();

        // 클릭한 엔티티 타입이 플레이어가 아닐 경우
        if (event.getRightClicked().getType() != EntityType.PLAYER) return;

        Player npc = (Player) event.getRightClicked();

        if (event.getHand() != EquipmentSlot.HAND) return;

        // 이름이 '규칙'일 경우
        if (npc.getName().equals("§e규칙")) {
            new RuleGUI(player); // 'Rule' 창 열기
        }

        // 이름이 '링크'일 경우
        else if (npc.getName().equals("§e링크")) {
            new LinkGUI(player); // 'Link' 창 열기
        }

    }


    // 타이머
    private void Timer() {

        String year = new SimpleDateFormat("yyyy").format(new Date());
        String month = new SimpleDateFormat("MM").format(new Date());
        String date = new SimpleDateFormat("dd").format(new Date());
        String hour = new SimpleDateFormat("HH").format(new Date());
        String minute = new SimpleDateFormat("mm").format(new Date());
        String second = new SimpleDateFormat("ss").format(new Date());
        String day = new SimpleDateFormat("E요일").format(new Date());
        
        // 15분마다
        if (Integer.parseInt(minute) % 15 == 0 && second.equals("00")) UpdateRanking(); // 순위 갱신

    }


    // 순위 갱신
    private void UpdateRanking() {

        String[] moneys = { "Gold", "Diamond", "Emerald" };
        for (String money : moneys) {

            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {

                ArrayList<OfflinePlayer> rankingList = getMoneyRanking(money);

                Bukkit.getScheduler().runTask(plugin, () -> {

                    int id = money.equals("Gold") ? 4 : money.equals("Diamond") ? 5 : money.equals("Emerald") ? 6 : 4;

                    NPC npc = CitizensAPI.getNPCRegistry().getById(id);
                    npc.setName(rankingList.getFirst().getName());

                    Hologram hologram = DecentHologramsAPI.get().getHologramManager().getHologram(money + "Ranking");
                    for (int i = 0; i < Math.min(rankingList.size(), 7); i++) {
                        int ranking = i + 1;
                        OfflinePlayer player = rankingList.get(i);
                        int amount = this.money.getMoney(player, money);
                        hologram.getPage(0).setLine(ranking, "§f[" + ranking + "] &6" + player.getName() + " &f: &e" + new DecimalFormat("###,###").format(amount));
                    }

                });

            });

        }

    }


    // 돈 순위 얻기
    private ArrayList<OfflinePlayer> getMoneyRanking(String money) {

        ArrayList<OfflinePlayer> rankingList = new ArrayList<OfflinePlayer>();

        // 순위 목록 갱신
        File[] fileList = new File(data.getDataFolder() + File.separator + "userData").listFiles();
        for (File file : fileList.clone()) {

            UUID uuid = UUID.fromString(file.getName().substring(0, file.getName().lastIndexOf(".")));
            OfflinePlayer filePlayer = Bukkit.getOfflinePlayer(uuid);

            // 순위 목록이 비어있을 경우
            if (rankingList.isEmpty()) {
                rankingList.add(filePlayer);
                continue;
            }

            boolean isInsert = false;
            for (int i = 0; i < rankingList.size(); i++) {
                if (this.money.getMoney(filePlayer, money) > this.money.getMoney(rankingList.get(i), money)) {
                    rankingList.add(i, filePlayer);
                    isInsert = true;
                    break;
                }
            }

            if (isInsert) continue;

            rankingList.add(filePlayer);

        }

        return rankingList;

    }
    private int getMoneyRanking(String money, OfflinePlayer player) {

        int ranking = -1;

        // 순위 구하기
        ArrayList<OfflinePlayer> rankingList = getMoneyRanking(money);
        for (int i = 0; i < rankingList.size(); i++) {
            if (rankingList.get(i).equals(player)) {
                ranking = i;
                break;
            }
        }

        return ranking;

    }

    // 후원금 순위 얻기
    private ArrayList<OfflinePlayer> getDonationRanking() {

        ArrayList<OfflinePlayer> rankingList = new ArrayList<OfflinePlayer>();

        JsonObject sponsors = donation.getSponsor();
        for (var sponsor : sponsors.entrySet()) {
            String key = sponsor.getKey();

            UUID uuid = UUID.fromString(key);
            OfflinePlayer player = Bukkit.getOfflinePlayer(uuid);

            // 순위 목록이 비어있을 경우
            if (rankingList.isEmpty()) {
                rankingList.add(player);
                continue;
            }

            boolean isInsert = false;
            for (int i = 0; i < rankingList.size(); i++) {
                if (donation.getSponsorAmount(player) > donation.getSponsorAmount(rankingList.get(i))) {
                    rankingList.add(i, player);
                    isInsert = true;
                    break;
                }
            }

            if (isInsert) continue;

            rankingList.add(player);

        }

        return rankingList;

    }
    private int getDonationRanking(OfflinePlayer player) {

        int ranking = -1;

        // 순위 구하기
        ArrayList<OfflinePlayer> rankingList = getDonationRanking();
        for (int i = 0; i < rankingList.size(); i++) {
            if (rankingList.get(i).equals(player)) {
                ranking = i;
                break;
            }
        }

        return ranking;

    }

}
