package kr.sizniss.manager.kit.ability;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;

import static kr.sizniss.manager.Manager.plugin;

public class Rush extends Ability {

    public static String abilityName = "돌진";

    private double duration = 2.5;


    public Rush() {

        super(
                abilityName,
                Material.RAW_GOLD,
                15
        );

    }


    public double getDuration() {
        return duration;
    }


    protected void Use(Player player) {

        player.sendMessage("Test: 돌진 능력 사용");

        player.getAttribute(Attribute.KNOCKBACK_RESISTANCE).setBaseValue(0.75);


        Bukkit.getScheduler().runTaskLater(plugin, () -> {

            player.getAttribute(Attribute.KNOCKBACK_RESISTANCE).setBaseValue(0);

        }, (int) (duration * 20));

    }

}
