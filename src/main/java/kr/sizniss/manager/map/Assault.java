package kr.sizniss.manager.map;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import static kr.sizniss.manager.Manager.utility;

public class Assault implements Listener {

    @EventHandler
    private void PlayerMoveEvent(PlayerMoveEvent event) {

        Player player = event.getPlayer();
        World world = Bukkit.getWorld("world");

        if (utility.isOnBlockLocation(player, new Location(world, -23, 49, -469))) {
            utility.jump(player, new Location(player.getWorld(), 0, 1.5, 0));
        }
        else if (utility.isOnBlockLocation(player, new Location(world, 11, 49, -499))) {
            utility.jump(player, new Location(player.getWorld(), 0, 1.4, 0));
        }
        else if (utility.isOnBlockLocation(player, new Location(world, 14, 50, -473))) {
            utility.jump(player, new Location(player.getWorld(), 0, 1.2, 0));
        }

    }

}
