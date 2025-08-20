package kr.sizniss.manager.function;

import kr.sizniss.data.Data;
import kr.sizniss.zombieSurvival.customevent.*;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import static kr.sizniss.manager.Manager.plugin;

public class Record implements Listener {

    kr.sizniss.data.record.Record record;


    public Record() {

        Bukkit.getScheduler().runTaskLater(plugin, () -> {

            record = Data.record;

        }, 0);

    }


    // 승리 보상
    @EventHandler
    private void WinRewardEvent(WinRewardEvent event) {
        Player player = event.getPlayer();
        record.addRecord(player, "Win", 1);
    }

    // 패배 보상
    @EventHandler
    private void LoseRewardEvent(LoseRewardEvent event) {
        Player player = event.getPlayer();
        record.addRecord(player, "Lose", 1);
    }

    // 킬 보상
    @EventHandler
    private void KillRewardEvent(KillRewardEvent event) {
        Player player = event.getPlayer();
        record.addRecord(player, "Kill", 1);
    }

    // 치유 보상
    @EventHandler
    private void CureRewardEvent(CureRewardEvent event) {
        Player player = event.getPlayer();
        record.addRecord(player, "Cure", 1);
    }

    // 데스 보상
    @EventHandler
    private void DeathRewardEvent(DeathRewardEvent event) {
        Player player = event.getPlayer();
        record.addRecord(player, "Death", 1);
    }

    // 탈주 벌금
    @EventHandler
    private void EscapePenaltyEvent(EscapePenaltyEvent event) {
        Player player = event.getPlayer();
        record.addRecord(player, "Escape", 1);
    }

}
