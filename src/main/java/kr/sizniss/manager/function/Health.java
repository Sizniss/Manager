package kr.sizniss.manager.function;

import org.bukkit.Bukkit;
import org.bukkit.attribute.Attribute;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class Health {

    public boolean Command(CommandSender sender, Command command, String label, String[] args) {
        if (args.length > 0) {
            Double amount;
            Double maxHealth;

            if (args.length > 1) {
                amount = Double.parseDouble(args[0]);
                if (amount.isNaN()) { // 값이 숫자가 아닐 경우
                    sender.sendMessage("§f'" + args[0] + "'은(는) 올바른 숫자가 아닙니다.");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Player '" + args[0] + "' is not a valid number]");

                    return false; // 함수 반환
                }

                Player targetPlayer = Bukkit.getPlayer(args[1]);
                if (targetPlayer == null) { // 대상 플레이어가 없을 경우
                    sender.sendMessage("§f플레이어 '" + args[1] + "'을(를) 찾을 수 없습니다");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": '" + args[1] + "' cannot be found]");

                    return false; // 함수 반환
                }

                maxHealth = targetPlayer.getAttribute(Attribute.MAX_HEALTH).getValue();
                if (amount > maxHealth) { // 값이 최대 체력보다 클 경우
                    amount = maxHealth; // 값을 최대 체력으로 변경
                }

                Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set " + args[1] + "'s health to " + amount + "]");
                if (!targetPlayer.isDead()) {
                    targetPlayer.setHealth(amount);
                }
            }
            else {
                amount = Double.parseDouble(args[0]);
                if (amount.isNaN()) { // 값이 숫자가 아닐 경우
                    sender.sendMessage("§f'" + args[0] + "'은(는) 올바른 숫자가 아닙니다.");
                    Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": '" + args[0] + "' is not a valid number]");

                    return false; // 함수 반환
                }

                maxHealth = ((Player) sender).getAttribute(Attribute.MAX_HEALTH).getValue();
                if (amount > maxHealth) { // 값이 최대 체력보다 클 경우
                    amount = maxHealth; // 값을 최대 체력으로 변경
                }

                Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Set own health to " + amount + "]");
                if (!((Player) sender).isDead()) {
                    ((Player) sender).setHealth(amount);
                }
            }
        }
        else {
            sender.sendMessage("§c사용법: /health <양> [플레이어]");
        }

        return true;
    }

    public List<String> TabComplete(CommandSender sender, Command command, String label, String[] args) {

        if (args.length == 2) {
            List<String> playerList = new ArrayList<String>();
            for (Player player : Bukkit.getOnlinePlayers()) {
                playerList.add(player.getName());
            }

            return playerList;
        }

        return null;
    }

}
