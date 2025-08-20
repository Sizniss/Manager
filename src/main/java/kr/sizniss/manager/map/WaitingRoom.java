package kr.sizniss.manager.map;

import kr.sizniss.zombieSurvival.Data;
import kr.sizniss.zombieSurvival.Manager;
import kr.sizniss.zombieSurvival.ZombieSurvival;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import static kr.sizniss.manager.Manager.utility;

public class WaitingRoom implements Listener {

    @EventHandler
    private void PlayerMoveEvent(PlayerMoveEvent event) {

        Player player = event.getPlayer();
        World world = Bukkit.getWorld("world");

        // 포탈
        if (utility.isBetweenLocations(player.getLocation(),
                new Location(world, 2, 53, 983),
                new Location(world, -1, 49, 982))) {

            Manager manager = ZombieSurvival.manager;

            // 플레이어를 게임에서 제외
            if (!manager.RemovePlayer(player)) {

                Data data = ZombieSurvival.data;

                // 플레이어를 로비로 위치 이동
                player.teleport(data.getLobbyLocation());

            }

        }

    }

}
