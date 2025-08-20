package kr.sizniss.manager.map;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import static kr.sizniss.manager.Manager.utility;

public class VampireLondon implements Listener {

    @EventHandler
    private void PlayerMoveEvent(PlayerMoveEvent event) {

        Player player = event.getPlayer();
        World world = Bukkit.getWorld("world");

        if (utility.isOnBlockLocation(player, new Location(world, -1000, 100, -20))) {
            utility.jump(player, new Location(player.getWorld(), 0, 0.8, 0));
        }
        else if (utility.isOnBlockLocation(player, new Location(world, -997, 99, -1))) {
            utility.jump(player, new Location(player.getWorld(), 0, 1.3, 0));
        }

    }

}
