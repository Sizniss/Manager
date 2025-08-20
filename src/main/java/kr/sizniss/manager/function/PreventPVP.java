package kr.sizniss.manager.function;

import kr.sizniss.zombieSurvival.Manager;
import kr.sizniss.zombieSurvival.ZombieSurvival;
import org.bukkit.GameMode;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class PreventPVP implements Listener {

    // 엔티티 피해
    @EventHandler
    private void EntityDamageByEntityEvent(EntityDamageByEntityEvent event) {

        // 엔티티 타입이 플레이어가 아닐 경우
        if (event.getEntityType() != EntityType.PLAYER) {
            return;
        }

        Player victim = (Player) event.getEntity();
        Manager manager = ZombieSurvival.manager;

        // 피해자가 게임 참여 중일 경우
        if (manager.getPlayerList().contains(victim)) {
            return;
        }


        // 피해 사유가 엔티티 공격이 아닐 경우
        if (event.getCause() != EntityDamageEvent.DamageCause.ENTITY_ATTACK
                && event.getCause() != EntityDamageEvent.DamageCause.PROJECTILE) {
            return;
        }

        Player attacker = null;

        // 가해자가 플레이어일 경우
        if (event.getDamager().getType() == EntityType.PLAYER) {
            attacker = (Player) event.getDamager();
        }

        // 가해자가 투사체일 경우
        else if (event.getDamager() instanceof Projectile) {

            // 투사체 발사자가 플레이어가 아닐 경우
            if (!(((Projectile) event.getDamager()).getShooter() instanceof Player)) {
                return;
            }

            attacker = (Player) ((Projectile) event.getDamager()).getShooter();

        }

        // 가해자가 플레이어가 아닐 경우
        else {
            return;
        }

        // 가해자의 게임 모드가 크리에이티브일 경우
        if (attacker.getGameMode() == GameMode.CREATIVE) {
            return;
        }


        // 이벤트 취소
        event.setCancelled(true);

    }

}
