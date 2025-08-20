package kr.sizniss.manager.function;

import org.bukkit.Bukkit;
import org.bukkit.attribute.Attribute;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;

import java.util.ArrayList;
import java.util.List;

public class Heal {

    public boolean Command(CommandSender sender, Command command, String label, String[] args) {
        Double maxHealth;

        if (args.length > 0) {

            Player targetPlayer = Bukkit.getPlayer(args[0]);
            if (targetPlayer == null) { // 대상 플레이어가 없을 경우
                sender.sendMessage("§f플레이어 '" + args[0] + "'을(를) 찾을 수 없습니다");
                Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": '" + args[0] + "' cannot be found]");

                return false; // 함수 반환
            }

            maxHealth = targetPlayer.getAttribute(Attribute.MAX_HEALTH).getValue();

            targetPlayer.sendMessage("§f회복되었습니다");
            Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Heal " + args[0] + "]");

            // 포션 효과 초기화
            for (PotionEffect effect : targetPlayer.getActivePotionEffects()) {
                targetPlayer.removePotionEffect(effect.getType());
            }
            if (!targetPlayer.isDead()) {
                targetPlayer.setHealth(maxHealth); // 체력 초기화
            }

        } else {

            maxHealth = ((Player) sender).getAttribute(Attribute.MAX_HEALTH).getValue();

            sender.sendMessage("§f회복되었습니다");
            Bukkit.getConsoleSender().sendMessage("[" + sender.getName() + ": Heal own]");

            // 포션 효과 초기화
            for (PotionEffect effect : ((Player) sender).getActivePotionEffects()) {
                ((Player) sender).removePotionEffect(effect.getType());
            }
            if (!((Player) sender).isDead()) {
                ((Player) sender).setHealth(maxHealth); // 체력 초기화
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

}
