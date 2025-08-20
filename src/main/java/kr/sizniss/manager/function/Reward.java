package kr.sizniss.manager.function;

import kr.sizniss.data.Data;
import kr.sizniss.data.money.Money;
import kr.sizniss.zombieSurvival.Manager;
import kr.sizniss.zombieSurvival.ZombieSurvival;
import kr.sizniss.zombieSurvival.customevent.*;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import static kr.sizniss.manager.Manager.*;

public class Reward implements Listener {

    Money money;

    Manager manager;

    String serverTitle = variable.getServerTitle();


    public Reward() {

        Bukkit.getScheduler().runTaskLater(plugin, () -> {

            money = Data.money;

            manager = ZombieSurvival.manager;

        }, 0);

    }


    // 승리 보상
    @EventHandler
    private void WinRewardEvent(WinRewardEvent event) {

        Player player = event.getPlayer();

        int timer = manager.getTimer();
        int roundTime = manager.getRoundTime();
        int elapsedTime = roundTime - timer;

        int newbieBonus = utility.isNewbie(player) ? 2 : 1;

        int goldReward = elapsedTime * 6 * newbieBonus;
        int diamondReward = Math.min(elapsedTime / 60 + 1, roundTime / 60) * 2 * newbieBonus;
        int emeraldReward = Math.min(elapsedTime / 60 + 1, roundTime / 60) * 2 * newbieBonus;

        money.addMoney(player, "Gold", goldReward); // 골드 추가
        money.addMoney(player, "Diamond", diamondReward); // 다이아몬드 추가
        money.addMoney(player, "Emerald", emeraldReward); // 에메랄드 추가

        player.sendMessage(serverTitle + " §f§l라운드에서 승리하였습니다. [ §e§l+" + goldReward + "G§f§l, §b§l+" + diamondReward + "D§f§l, §a§l+" + emeraldReward + "E §f§l]");

    }

    // 패배 보상
    @EventHandler
    private void LoseRewardEvent(LoseRewardEvent event) {

        Player player = event.getPlayer();

        int timer = manager.getTimer();
        int roundTime = manager.getRoundTime();
        int elapsedTime = roundTime - timer;

        int newbieBonus = utility.isNewbie(player) ? 2 : 1;

        int goldReward = elapsedTime * 3 * newbieBonus;
        int diamondReward = Math.min(elapsedTime / 60 + 1, roundTime / 60) * 1 * newbieBonus;
        int emeraldReward = Math.min(elapsedTime / 60 + 1, roundTime / 60) * 1 * newbieBonus;

        money.addMoney(player, "Gold", goldReward); // 골드 추가
        money.addMoney(player, "Diamond", diamondReward); // 다이아몬드 추가
        money.addMoney(player, "Emerald", emeraldReward); // 에메랄드 추가

        player.sendMessage(serverTitle + " §f§l라운드에서 패배하였습니다. [ §e§l+" + goldReward + "G§f§l, §b§l+" + diamondReward + "D§f§l, §a§l+" + emeraldReward + "E §f§l]");

    }

    // 킬 보상
    @EventHandler
    private void KillRewardEvent(KillRewardEvent event) {

        Player player = event.getPlayer();

        boolean isHuman = manager.getHumanList().contains(player);
        boolean isZombie = manager.getZombieList().contains(player);

        int newbieBonus = utility.isNewbie(player) ? 2 : 1;

        int goldReward = (isHuman ? 25 : isZombie ? 75 : 50) * newbieBonus;

        money.addMoney(player, "Gold", goldReward); // 골드 추가

        player.sendMessage(serverTitle + " " + (isHuman ? "§c§l좀비§f§l를 처치" : isZombie ? "§9§l인간§f§l을 처치" : "§e§l대상§f§l을 처치") + "하였습니다. [ §e§l+" + goldReward + "G §f§l]");

    }

    // 치유 보상
    @EventHandler
    private void CureRewardEvent(CureRewardEvent event) {

        Player player = event.getPlayer();

        int newbieBonus = utility.isNewbie(player) ? 2 : 1;

        int goldReward = 50 * newbieBonus;

        money.addMoney(player, "Gold", goldReward); // 골드 추가

        player.sendMessage(serverTitle + " §c§l좀비§f§l를 치유하였습니다. [ §e§l+" + goldReward + "G §f§l]");

    }

    // 탈주 벌금
    @EventHandler
    private void EscapePenaltyEvent(EscapePenaltyEvent event) {

        Player player = event.getPlayer();

        // 신입 유저일 경우
        if (utility.isNewbie(player)) return;

        money.subtractMoney(player, "Gold", 3000); // 골드 차감

    }

}
