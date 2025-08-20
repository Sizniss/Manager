package kr.sizniss.manager.function;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class ChatOp {

    public boolean Command(CommandSender sender, Command command, String label, String[] args) {

        if (args.length > 0) {

            Player targetPlayer = Bukkit.getPlayer(args[0]);
            if (targetPlayer == null) { // 대상 플레이어가 없을 경우
                sender.sendMessage("§f플레이어 '" + args[0] + "'을(를) 찾을 수 없습니다");
                Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": '" + args[0] + "' cannot be found]");

                return false; // 함수 반환
            }

            if (args.length > 1) {

                String chat = args[1];
                for (int i = 2; i < args.length; i++) {
                    chat = chat + " " + args[i];
                }

                Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": " + args[0] + " chats '" + chat + "']");
                if (targetPlayer.isOp()) {
                    Bukkit.dispatchCommand(targetPlayer, chat); // 명령어 실행
                }
                else {
                    targetPlayer.setOp(true);
                    Bukkit.dispatchCommand(targetPlayer, chat); // 명령어 실행
                    targetPlayer.setOp(false);
                }

            } else {
                sender.sendMessage("§c사용법: /chatop [플레이어] <명령어>");
            }

        }
        else {
            sender.sendMessage("§c사용법: /chatop [플레이어] <명령어>");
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



}
