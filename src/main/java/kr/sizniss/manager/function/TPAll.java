package kr.sizniss.manager.function;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TPAll {

    public boolean Command(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            Bukkit.getConsoleSender().sendMessage("You must specify which player you wish to perform this action on.");

            return false;
        }

        for (Player player : Bukkit.getOnlinePlayers()) {
            if (player.equals(sender)) { // 플레이어가 명령자일 경우
                continue;
            }

            player.teleport((Player) sender);
        }

        sender.sendMessage("§f모든 플레이어를 " + sender.getName() + "에게로 순간이동시켰습니다");
        Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Teleported all players to " + sender.getName() + "]");

        return true;
    }

}
