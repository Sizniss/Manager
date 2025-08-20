package kr.sizniss.manager.map;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import static kr.sizniss.manager.Manager.utility;

public class Italy implements Listener {

    @EventHandler
    private void PlayerMoveEvent(PlayerMoveEvent event) {

        Player player = event.getPlayer();
        World world = Bukkit.getWorld("world");

        if (utility.isOnBlockLocation(player, new Location(world, 20, 39, 519))) {
            utility.jump(player, new Location(player.getWorld(), 0, 0.9, 0));
        }
        else if (utility.isOnBlockLocation(player, new Location(world, -15, 39, 501))) {
            utility.jump(player, new Location(player.getWorld(), 0, 1.1, 0));
        }
        else if (utility.isOnBlockLocation(player, new Location(world, 15, 45, 516))) {
            utility.jump(player, new Location(player.getWorld(), 0, 0.6, 0));
        }

    }

}
