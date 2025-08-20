package kr.sizniss.manager.map;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import static kr.sizniss.manager.Manager.utility;

public class Nuke implements Listener {

    @EventHandler
    private void PlayerMoveEvent(PlayerMoveEvent event) {

        Player player = event.getPlayer();
        World world = Bukkit.getWorld("world");

        // 방사능 지역
        if (utility.isBetweenLocations(player.getLocation(),
                new Location(world, -514, 28, 509),
                new Location(world, -521, 27, 496))) {

            // 게임 모드가 크리에이티브 모드가 아닐 경우
            if (player.getGameMode() != GameMode.CREATIVE) {
                player.setHealth(0);
            }

        }

    }

}
