package kr.sizniss.manager.function;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GM {

    public boolean Command(CommandSender sender, Command command, String label, String[] args) {
        if (args.length > 0) {
            GameMode gameMode;

            if (args.length > 1) {

                Player targetPlayer = Bukkit.getPlayer(args[1]);
                if (targetPlayer == null) { // 대상 플레이어가 없을 경우
                    sender.sendMessage("§f플레이어 '" + args[1] + "'을(를) 찾을 수 없습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Player '" + args[1] + "' cannot be found");

                    return false; // 함수 반환
                }

                if (args[0].equalsIgnoreCase("0") || args[0].equalsIgnoreCase("Survival")) {
                    gameMode = GameMode.SURVIVAL;
                    targetPlayer.sendMessage("§f게임 모드가 서바이벌 모드로 갱신되었습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set " + args[1] + "'s game mode to Survival Mode]");
                } else if (args[0].equalsIgnoreCase("1") || args[0].equalsIgnoreCase("Creative")) {
                    gameMode = GameMode.CREATIVE;
                    targetPlayer.sendMessage("§f게임 모드가 크리에이티브 모드로 갱신되었습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set " + args[1] + "'s game mode to Creative Mode]");
                } else if (args[0].equalsIgnoreCase("2") || args[0].equalsIgnoreCase("Adventure")) {
                    gameMode = GameMode.ADVENTURE;
                    targetPlayer.sendMessage("§f게임 모드가 모험 모드로 갱신되었습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set " + args[1] + "'s game mode to Adventure Mode]");
                } else if (args[0].equalsIgnoreCase("3") || args[0].equalsIgnoreCase("Spectator")) {
                    gameMode = GameMode.SPECTATOR;
                    targetPlayer.sendMessage("§f게임 모드가 관전 모드로 갱신되었습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set " + args[1] + "'s game mode to Spectator Mode]");
                } else {
                    gameMode = GameMode.SURVIVAL;
                    targetPlayer.sendMessage("§f게임 모드가 서바이벌 모드로 갱신되었습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set " + args[1] + "'s game mode to Survival Mode]");
                }

                targetPlayer.setGameMode(gameMode);

            }
            else {

                if (args[0].equalsIgnoreCase("0") || args[0].equalsIgnoreCase("Survival")) {
                    gameMode = GameMode.SURVIVAL;
                    sender.sendMessage("§f게임 모드가 서바이벌 모드로 갱신되었습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set own game mode to Survival Mode]");
                } else if (args[0].equalsIgnoreCase("1") || args[0].equalsIgnoreCase("Creative")) {
                    gameMode = GameMode.CREATIVE;
                    sender.sendMessage("§f게임 모드가 크리에이티브 모드로 갱신되었습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set own game mode to Creative Mode]");
                } else if (args[0].equalsIgnoreCase("2") || args[0].equalsIgnoreCase("Adventure")) {
                    gameMode = GameMode.ADVENTURE;
                    sender.sendMessage("§f게임 모드가 모험 모드로 갱신되었습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set own game mode to Adventure Mode]");
                } else if (args[0].equalsIgnoreCase("3") || args[0].equalsIgnoreCase("Spectator")) {
                    gameMode = GameMode.SPECTATOR;
                    sender.sendMessage("§f게임 모드가 관전 모드로 갱신되었습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set own game mode to Spectator Mode]");
                } else {
                    gameMode = GameMode.SURVIVAL;
                    sender.sendMessage("§f게임 모드가 서바이벌 모드로 갱신되었습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set own game mode to Survival Mode]");
                }

                ((Player) sender).setGameMode(gameMode);

            }
        }
        else {
            sender.sendMessage("§c사용법: /gm <모드> [플레이어]");
        }

        return true;
    }

    public List<String> TabComplete(CommandSender sender, Command command, String label, String[] args) {

        if (args.length == 1) {
            return Arrays.asList("0", "1", "2", "3");
        }

        else if (args.length == 2) {
            List<String> playerList = new ArrayList<String>();
            for (Player player : Bukkit.getOnlinePlayers()) {
                playerList.add(player.getName());
            }

            return playerList;
        }

        return null;
    }

}
