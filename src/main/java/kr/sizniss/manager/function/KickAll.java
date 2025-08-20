package kr.sizniss.manager.function;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class KickAll {

    public boolean Command(CommandSender sender, Command command, String label, String[] args) {

        String reason;

        if (args.length > 0) {

            reason = args[0];
            for (int i = 1; i < args.length; i++) {
                reason = reason + " " + args[i];
            }

            for (Player player : Bukkit.getOnlinePlayers()) {
                if (player.equals(sender)) { // 플레이어가 명령자일 경우
                    continue;
                }

                player.kickPlayer(reason);
            }

            sender.sendMessage("§f모든 플레이어를 추방하였습니다");
            Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Kicked all players from the game: '" + reason + "']");
        }

        else {

            reason = "Kicked by an operator.";

            for (Player player : Bukkit.getOnlinePlayers()) {
                if (player.equals(sender)) { // 플레이어가 명령자일 경우
                    continue;
                }

                player.kickPlayer(reason);
            }

            sender.sendMessage("§f모든 플레이어를 추방하였습니다");
            Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Kicked all players from the game]");
        }

        return true;
    }

}
