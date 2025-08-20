package kr.sizniss.manager.function;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.ArrayList;
import java.util.List;

import static kr.sizniss.manager.Manager.plugin;

public class Vanish implements Listener {

    ArrayList<Player> vanishPlayers = new ArrayList<Player>();

    public boolean Command(CommandSender sender, Command command, String label, String[] args) {

        if (args.length > 0) {

            Player targetPlayer = Bukkit.getPlayer(args[0]);

            // 대상 플레이어가 없을 경우
            if (targetPlayer == null) {

                sender.sendMessage("§f플레이어 '" + args[0] + "'을(를) 찾을 수 없습니다");
                Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": '" + args[0] + "' cannot be found]");

                return false;

            }


            if (vanishPlayers.contains(targetPlayer)) {

                vanishPlayers.remove(targetPlayer);

                for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {

                    // 대상이 자신이거나 오피일 경우
                    if (onlinePlayer.equals(targetPlayer)
                            || onlinePlayer.hasPermission("manager.op")) {
                        continue;
                    }

                    // 플레이어 드러내기
                    onlinePlayer.showPlayer(plugin, targetPlayer);

                }

                // 게임 모드 변경
                targetPlayer.setGameMode(GameMode.ADVENTURE);

                targetPlayer.sendMessage("§f다른 플레이어로부터 모습을 드러냈습니다");
                Bukkit.getConsoleSender().sendMessage("[" + targetPlayer.getName() + ": Show own from other players]");

            }

            else {

                vanishPlayers.add(targetPlayer);

                for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {

                    // 대상이 자신이거나 오피일 경우
                    if (onlinePlayer.equals(targetPlayer)
                            || onlinePlayer.hasPermission("manager.op")) {
                        continue;
                    }

                    // 플레이어 감추기
                    onlinePlayer.hidePlayer(plugin, targetPlayer);
                }

                // 게임 모드 변경
                targetPlayer.setGameMode(GameMode.SPECTATOR);

                targetPlayer.sendMessage("§f다른 플레이어로부터 감춰졌습니다");
                Bukkit.getConsoleSender().sendMessage("[" + targetPlayer.getName() + ": Hide own from other players]");

            }

        }

        else {

            Player player = (Player) sender;

            if (vanishPlayers.contains(player)) {

                vanishPlayers.remove(player);

                for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {

                    // 대상이 자신이거나 오피일 경우
                    if (onlinePlayer.equals(player)
                            || onlinePlayer.hasPermission("manager.op")) {
                        continue;
                    }

                    // 플레이어 드러내기
                    onlinePlayer.showPlayer(plugin, player);

                }

                // 게임 모드 변경
                player.setGameMode(GameMode.ADVENTURE);

                sender.sendMessage("§f다른 플레이어로부터 모습을 드러냈습니다");
                Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Show own from other players]");
            }

            else {

                vanishPlayers.add(player);

                for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {

                    // 대상이 자신이거나 오피일 경우
                    if (onlinePlayer.equals(player) ||
                            onlinePlayer.hasPermission("manager.op")) {
                        continue;
                    }

                    onlinePlayer.hidePlayer(plugin, player); // 플레이어 감추기
                }

                player.setGameMode(GameMode.SPECTATOR); // 게임 모드 변경

                sender.sendMessage("§f다른 플레이어로부터 감춰졌습니다");
                Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Hide own from other players]");

            }

        }

        return true;

    }

    public List<String> TabComplete(CommandSender sender, Command command, String label, String[] args) {

        if (args.length == 1) {

            List<String> playerList = new ArrayList<String>();

            for (Player player : Bukkit.getOnlinePlayers()) {
                playerList.add(player.getName());
            }

            return playerList;
        }

        return null;

    }

    @EventHandler
    private void PlayerJoinEvent(PlayerJoinEvent event) {

        Player player = event.getPlayer();

        // 플레이어가 오피가 아닐 경우
        if (!player.hasPermission("manager.op")) {
            for (Player vanishPlayer : vanishPlayers) {
                player.hidePlayer(plugin, vanishPlayer);
            }
        }

    }

    @EventHandler
    private void PlayerQuitEvent(PlayerQuitEvent event) {

        Player player = event.getPlayer();

        if (vanishPlayers.contains(player)) {

            vanishPlayers.remove(player);

            for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {

                // 대상이 자신이거나 오피일 경우
                if (onlinePlayer.equals(player)
                        || onlinePlayer.hasPermission("manager.op")) {
                    continue;
                }

                // 플레이어 모습 드러내기
                player.showPlayer(plugin, onlinePlayer);

            }

            // 게임 모드 변경
            player.setGameMode(GameMode.ADVENTURE);

        }


        // 플레이어가 오피가 아닐 경우
        if (!player.hasPermission("manager.op")) {
            for (Player vanishPlayer : vanishPlayers) {
                player.showPlayer(plugin, vanishPlayer);
            }
        }

    }

}
