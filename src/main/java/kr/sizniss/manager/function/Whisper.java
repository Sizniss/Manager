package kr.sizniss.manager.function;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

import static kr.sizniss.manager.Manager.variable;

public class Whisper {

    String serverTitle = variable.getServerTitle();

    public boolean Command(CommandSender sender, Command command, String label, String[] args) {

        if (args.length > 0) {
            
            Player targetPlayer = Bukkit.getPlayer(args[0]);

            // 타겟 플레이어가 없을 경우
            if (targetPlayer == null) {
                
                sender.sendMessage(serverTitle + " §f§l플레이어 '§6§l" + args[0] + "§f§l'을(를) 찾을 수 없습니다!");

                return false;
                
            }

            // 타겟 플레이어가 자기 자신일 경우
            if (sender == targetPlayer) {
                
                sender.sendMessage(serverTitle + " §f§l자기 자신에게는 귓속말을 보낼 수 없습니다!");

                return false;
                
            }

            if (args.length > 1) {

                String message = "";
                for (int i = 1; i < args.length; i++) {
                    message = message + args[i] + " ";
                }
                if (sender.hasPermission("manager.op")) {
                    message = message.replace("&", "§");
                }
                else {
                    message = message.replace("§", "&");
                }

                String address = "§7§l[ §f" + sender.getName() + " §7§l-> §f" + targetPlayer.getName() + " §7§l] §7";

                for (Player receiver : Bukkit.getOnlinePlayers()) {

                    if (!receiver.equals(sender)
                            && !receiver.equals(targetPlayer)
                            && !receiver.hasPermission("manager.op")) {
                        continue;
                    }

                    receiver.sendMessage(address + message);
                    receiver.playSound(receiver.getLocation(), Sound.BLOCK_LAVA_POP, 2.0f, 1.0f);

                }

                Bukkit.getConsoleSender().sendMessage(address + message);

                // 채팅 로그 전송
                /*
                JDA jda = variables.getJda();
                jda.getTextChannelById("1099973707058925588").sendMessage("[ " + sender.getName() + " -> " + targetPlayer.getName() + " ] " + message).queue();
                 */
            }
            
            else {
                
                sender.sendMessage("");
                sender.sendMessage(" " + serverTitle);
                sender.sendMessage(" §f§l/Whisper §e§l<Player> <Message>§7§l: §f플레이어에게 귓속말을 전송합니다.");
            
            }
            
        }
        
        else {
            
            sender.sendMessage("");
            sender.sendMessage(" " + serverTitle);
            sender.sendMessage(" §f§l/Whisper §e§l<Player> <Message>§7§l: §f플레이어에게 귓속말을 전송합니다.");
        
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
