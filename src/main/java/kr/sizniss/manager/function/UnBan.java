package kr.sizniss.manager.function;

import org.bukkit.BanList;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class UnBan {

    public boolean Command(CommandSender sender, Command command, String label, String[] args) {

        if (args.length > 0) {

            String targetPlayerName = args[0];

            Bukkit.getBanList(BanList.Type.NAME).pardon(targetPlayerName);

            sender.sendMessage("§f플레이어 " + targetPlayerName + "의 차단을 해제하였습니다");
            Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Unban " + targetPlayerName + "]");

        }
        else {
            sender.sendMessage("§c사용법: /unban [플레이어]");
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
