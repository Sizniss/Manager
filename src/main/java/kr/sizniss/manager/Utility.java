package kr.sizniss.manager;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.entity.Player;

import java.util.ArrayList;

import static kr.sizniss.data.Data.record;

public class Utility {

    // 위치 판별
    public boolean isBetweenLocations(Location targetLocation, Location location1, Location location2) {

        double minX = Math.min(location1.getX(), location2.getX());
        double minY = Math.min(location1.getY(), location2.getY());
        double minZ = Math.min(location1.getZ(), location2.getZ());

        double maxX = Math.max(location1.getX(), location2.getX());
        double maxY = Math.max(location1.getY(), location2.getY());
        double maxZ = Math.max(location1.getZ(), location2.getZ());

        double targetX = targetLocation.getX();
        double targetY = targetLocation.getY();
        double targetZ = targetLocation.getZ();

        return targetX >= minX && targetX <= maxX
                && targetY >= minY && targetY <= maxY
                && targetZ >= minZ && targetZ <= maxZ;

    }

    // 블럭 표면 접촉 판별
    public boolean isOnBlockLocation(Player player, Location location) {

        double playerPosX = player.getLocation().getX();
        double playerPosY = player.getLocation().getY();
        double playerPosZ = player.getLocation().getZ();
        Location playerLocation = new Location(player.getWorld(), playerPosX, playerPosY - 1, playerPosZ);

        return location.getBlock().getLocation().equals(playerLocation.getBlock().getLocation());

    }

    // 중간 위치 얻기
    public Location getMiddleLocation(ArrayList<Location> locations) {

        World world = Bukkit.getWorld("world");
        int size = locations.size();
        double x = 0, y = 0, z = 0;

        for (int i = 0; i < locations.size(); i++) {
            x += locations.get(i).getX();
            y += locations.get(i).getY();
            z += locations.get(i).getZ();
        }

        return new Location(world, x / size, y / size, z / size);

    }

    // 점프
    public void jump(Player player, Location location) {
        player.setVelocity(location.toVector());
    }

    // 계급 얻기
    public String getRank(OfflinePlayer player) {

        int roundCount = record.getRecord(player, "Win") + record.getRecord(player, "Lose");

        String rank;
        int interval = 50;
        if (roundCount < interval * (0 + 1)) rank = "§6이병";
        else if (roundCount < interval * (1 + 2)) rank = "§6일병";
        else if (roundCount < interval * (3 + 3)) rank = "§6상병";
        else if (roundCount < interval * (6 + 4)) rank = "§6병장";
        else if (roundCount < interval * (10 + 5)) rank = "§6하사";
        else if (roundCount < interval * (15 + 6)) rank = "§6중사";
        else if (roundCount < interval * (21 + 7)) rank = "§6상사";
        else if (roundCount < interval * (28 + 8)) rank = "§6원사";
        else if (roundCount < interval * (36 + 9)) rank = "§6준위";
        else if (roundCount < interval * (45 + 10)) rank = "§7소위";
        else if (roundCount < interval * (55 + 11)) rank = "§7중위";
        else if (roundCount < interval * (66 + 12)) rank = "§7대위";
        else if (roundCount < interval * (78 + 13)) rank = "§7소령";
        else if (roundCount < interval * (91 + 14)) rank = "§7중령";
        else if (roundCount < interval * (105 + 15)) rank = "§7대령";
        else if (roundCount < interval * (120 + 16)) rank = "§e준장";
        else if (roundCount < interval * (136 + 17)) rank = "§e소장";
        else if (roundCount < interval * (153 + 18)) rank = "§e중장";
        else if (roundCount < interval * (171 + 19)) rank = "§e대장";
        else rank = "§e원수";

        return rank;

    }

    // 신입 유저 얻기
    public boolean isNewbie(OfflinePlayer player) {
        int roundCount = record.getRecord(player, "Win") + record.getRecord(player, "Lose");
        int interval = 50;
        return (roundCount < interval * (6 + 4));
    }

}
