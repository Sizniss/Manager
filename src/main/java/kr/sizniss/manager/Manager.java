package kr.sizniss.manager;

import kr.sizniss.manager.function.*;
import kr.sizniss.manager.function.Record;
import kr.sizniss.manager.map.*;
import kr.sizniss.weapon.Weapon;
import kr.sizniss.weapon.weapon.IWeapon;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public final class Manager extends JavaPlugin {

    public static Manager plugin;

    public static Config config;
    public static Variable variable;
    public static Utility utility;

    private BlockProtection blockProtection;
    private ChatOp chatOp;
    private Chatting chatting;
    private GM gm;
    private Heal heal;
    private Health health;
    private KickAll kickAll;
    private MaxHealth maxHealth;
    private PreventPVP preventPVP;
    private Record record;
    private Reward reward;
    private TPAll tpAll;
    private UnBan unBan;
    private Vanish vanish;
    private Whisper whisper;

    private Lobby lobby;

    @Override
    public void onEnable() {

        plugin = this;

        config = new Config();
        variable = new Variable();
        utility = new Utility();
        Bukkit.getPluginManager().registerEvents(new Events(), plugin);

        blockProtection = new BlockProtection();
        Bukkit.getPluginManager().registerEvents(blockProtection, plugin);
        chatOp = new ChatOp();
        chatting = new Chatting();
        Bukkit.getPluginManager().registerEvents(chatting, plugin);
        gm = new GM();
        heal = new Heal();
        health = new Health();
        kickAll = new KickAll();
        maxHealth = new MaxHealth();
        preventPVP = new PreventPVP();
        record = new Record();
        Bukkit.getPluginManager().registerEvents(record, plugin);
        reward = new Reward();
        Bukkit.getPluginManager().registerEvents(reward, plugin);
        Bukkit.getPluginManager().registerEvents(preventPVP, plugin);
        tpAll = new TPAll();
        unBan = new UnBan();
        vanish = new Vanish();
        Bukkit.getPluginManager().registerEvents(vanish, plugin);
        whisper = new Whisper();

        Bukkit.getPluginManager().registerEvents(new Assault(), plugin);
        Bukkit.getPluginManager().registerEvents(new Italy(), plugin);
        lobby = new Lobby();
        Bukkit.getPluginManager().registerEvents(lobby, plugin);
        Bukkit.getPluginManager().registerEvents(new Militia(), plugin);
        Bukkit.getPluginManager().registerEvents(new Mirage(), plugin);
        Bukkit.getPluginManager().registerEvents(new Nuke(), plugin);
        Bukkit.getPluginManager().registerEvents(new VampireLondon(), plugin);
        Bukkit.getPluginManager().registerEvents(new Vertigo(), plugin);
        Bukkit.getPluginManager().registerEvents(new WaitingRoom(), plugin);

    }

    @Override
    public void onDisable() {

        // 온라인 플레이어
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.closeInventory(); // 인벤토리 닫기
        }

    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        // 운영자 명령어
        if (sender.getName().equals("CONSOLE") || sender.getName().equals("S_Sasisa")) {

            if (command.getName().equalsIgnoreCase("Test")) {
                // TODO: Test 명령어
            }

        }


        // 관리자 명령어
        if (sender.hasPermission("manager.op")) {

            if (command.getName().equalsIgnoreCase("ChatOp")) {
                return chatOp.Command(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("GM")) {
                return gm.Command(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("Heal")) {
                return heal.Command(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("Health")) {
                return health.Command(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("KickAll")) {
                return kickAll.Command(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("MaxHealth")) {
                return maxHealth.Command(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("TPAll")) {
                return tpAll.Command(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("UnBan")) {
                return unBan.Command(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("Vanish")) {
                return vanish.Command(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("Kit")) {
                // TODO: Kit 명령어
            }

        }


        // 유저 명령어
        if (sender.hasPermission("manager.user")) {

            if (command.getName().equalsIgnoreCase("Whisper")) {
                return whisper.Command(sender, command, label, args);
            }

        }

        return false;

    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {

        // 운영자 명령어
        if (sender.getName().equals("CONSOLE") || sender.getName().equals("D_Selon")) {

        }

        // 관리자 명령어
        if (sender.hasPermission("manager.op")) {

            if (command.getName().equalsIgnoreCase("ChatOp")) {
                return chatOp.TabComplete(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("GM")) {
                return gm.TabComplete(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("Heal")) {
                return heal.TabComplete(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("Health")) {
                return health.TabComplete(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("MaxHealth")) {
                return maxHealth.TabComplete(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("UnBan")) {
                return unBan.TabComplete(sender, command, label, args);
            }
            else if (command.getName().equalsIgnoreCase("Vanish")) {
                return vanish.TabComplete(sender, command, label, args);
            }

        }

        // 유저 명령어
        if (sender.hasPermission("manager.user")) {

            if (command.getName().equalsIgnoreCase("Whisper")) {
                return whisper.TabComplete(sender, command, label, args);
            }

        }

        return null;

    }

}
