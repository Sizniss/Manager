package kr.sizniss.manager.function;

import kr.sizniss.data.Data;
import kr.sizniss.data.option.Option;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import ru.tehkode.permissions.PermissionUser;
import ru.tehkode.permissions.bukkit.PermissionsEx;

import java.util.HashMap;

import static kr.sizniss.manager.Manager.plugin;
import static kr.sizniss.manager.Manager.utility;
import static kr.sizniss.zombieSurvival.ZombieSurvival.config;

public class Chatting implements Listener {

    Option option;

    private String serverTitle = config.getServerTitle();

    private HashMap<Player, Double> delayMap;

    public Chatting() {

        Bukkit.getScheduler().runTaskLater(plugin, () -> {

            option = Data.option;

        }, 0);

        delayMap = new HashMap<Player, Double>();

    }


    @EventHandler
    private void AsyncPlayerChatEvent(AsyncPlayerChatEvent event) {

        Player player = event.getPlayer();
        PermissionUser permissionUser = PermissionsEx.getUser(player);

        // 유저일 경우
        if (permissionUser.inGroup("user")) {

            if (delayMap.containsKey(player)) {
                double time = delayMap.get(player);
                player.sendMessage(serverTitle + " §f§l채팅 속도가 너무 빠릅니다! [§7§l" + time + "초§f§l]");
                event.setCancelled(true); // 이벤트 취소
                return;
            }

            int delayTime = 3;
            delayMap.put(player, (double) delayTime);
            for (int i = 0; i <= delayTime * 10; i++) {
                final int number = i;
                if (number != delayTime * 10) Bukkit.getScheduler().runTaskLater(plugin, () -> delayMap.put(player, (double) (delayTime * 10 - number) / 10), number);
                else Bukkit.getScheduler().runTaskLater(plugin, () -> delayMap.remove(player), number);
            }

        }

        String prefix = permissionUser.getPrefix();
        String rank = utility.getRank(player);
        String playerName = player.getName();
        String message = event.getMessage();
        message = player.hasPermission("manager.op") ? message.replace("&", "§") : message.replace("§", "&");

        String borderColor = "§f";
        switch (option.getCodi(player, "BorderColor")) {
            case "White":
                borderColor = "§f";
                break;
            case "Green":
                borderColor = "§a";
                break;
            case "Skyblue":
                borderColor = "§b";
                break;
            case "Pink":
                borderColor = "§c";
                break;
            case "Magenta":
                borderColor = "§d";
                break;
            case "Yellow":
                borderColor = "§e";
                break;
        }
        String prefixColor = "§f";
        switch (option.getCodi(player, "PrefixColor")) {
            case "White":
                prefixColor = "§f";
                break;
            case "Green":
                prefixColor = "§a";
                break;
            case "Skyblue":
                prefixColor = "§b";
                break;
            case "Pink":
                prefixColor = "§c";
                break;
            case "Magenta":
                prefixColor = "§d";
                break;
            case "Yellow":
                prefixColor = "§e";
                break;
        }
        String nickColor = "§f";
        switch (option.getCodi(player, "NickColor")) {
            case "White":
                nickColor = "§f";
                break;
            case "Green":
                nickColor = "§a";
                break;
            case "Skyblue":
                nickColor = "§b";
                break;
            case "Pink":
                nickColor = "§c";
                break;
            case "Magenta":
                nickColor = "§d";
                break;
            case "Yellow":
                nickColor = "§e";
                break;
        }
        String chatColor = "§f";
        switch (option.getCodi(player, "ChatColor")) {
            case "White":
                chatColor = "§f";
                break;
            case "Green":
                chatColor = "§a";
                break;
            case "Skyblue":
                chatColor = "§b";
                break;
            case "Pink":
                chatColor = "§c";
                break;
            case "Magenta":
                chatColor = "§d";
                break;
            case "Yellow":
                chatColor = "§e";
                break;
        }

        event.setFormat(borderColor + "[-" + prefixColor + prefix + borderColor + "-] [-" + rank + borderColor + "-] " + nickColor + playerName + borderColor + " : " + chatColor + message);

        // 채팅 소리 재생
        for (Player targetPlayer : Bukkit.getOnlinePlayers()) {
            targetPlayer.playSound(targetPlayer.getLocation(), Sound.BLOCK_LAVA_POP, 2.0f, 2.0f);
        }

    }

}
