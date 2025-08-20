package kr.sizniss.manager.kit.ability;

import kr.sizniss.manager.kit.Kit;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCreativeEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import static kr.sizniss.manager.Manager.plugin;

public abstract class Ability extends Kit {

    private double maxCooldown;
    private double currentCooldown;


    public Ability(String abilityName,
                   Material abilityType,
                   double maxCooldown) {

        super(
                abilityName,
                abilityType
        );

        this.maxCooldown = maxCooldown;
        this.currentCooldown = 0;

    }


    public double getMaxCooldown() {
        return maxCooldown;
    }
    public double getCurrentCooldown() {
        return currentCooldown;
    }


    // 사용
    protected abstract void Use(Player player);

    // 재사용 대기시간
    protected void Cooldown(Player player, int slot, double cooldown) {

        ItemStack ability = player.getInventory().getItem(slot);

        // 키트 식별
        if (!checkKit(ability)) return;


        // 재사용 대기 시간이 진행 중일 경우
        if (currentCooldown > 0) return;


        currentCooldown = maxCooldown;

        ability.setType(Material.BARRIER);
        ability.setAmount((int) Math.ceil(currentCooldown));


        Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, new BukkitRunnable() { @Override public void run() {

            // 능력 식별
            if (!player.getInventory().getItem(slot).equals(ability)) return;


            currentCooldown -= 0.05;

            if (currentCooldown > 0) {
                if (currentCooldown % 1 == 0) {
                    ability.setAmount((int) Math.ceil(currentCooldown));
                }
            }

            else {

                ability.setType(getKitType());
                ability.setAmount(1);

                // 반복 중단
                cancel();

            }

        } }, 1, 1);

    }


    // 플레이어 상호작용
    protected void PlayerInteractEvent(PlayerInteractEvent event) {

        // 우클릭한 것이 아닐 경우
        Action action = event.getAction();
        if (action != Action.RIGHT_CLICK_AIR
                && action != Action.RIGHT_CLICK_BLOCK) return;

        Player player = event.getPlayer();
        int slot = player.getInventory().getHeldItemSlot();


        ItemStack ability = player.getInventory().getItem(slot);

        // 키트 식별
        if (ability == null
                || !checkKit(ability)) return;


        // 사용
        Use(player);

        // 재사용 대기시간
        Cooldown(player, slot, maxCooldown);

    }

    // 플레이어 아이템 버리기
    protected void PlayerDropItemEvent(PlayerDropItemEvent event) {

        ItemStack ability = event.getItemDrop().getItemStack();

        // 키트 식별
        if (!checkKit(ability)) return;


        // 이벤트 취소
        event.setCancelled(true);

    }

    // 인벤토리 클릭
    protected void InventoryClickEvent(InventoryClickEvent event) {

        ItemStack newCursorAbility = event.getCurrentItem();
        ItemStack oldCursorAbility = event.getClick() == ClickType.NUMBER_KEY ? event.getWhoClicked().getInventory().getItem(event.getHotbarButton()) : null;

        // 키트 식별
        if (!checkKit(newCursorAbility)
                && !checkKit(oldCursorAbility)) return;


        // 이벤트 취소
        event.setCancelled(true);

    }

    // 인벤토리 크리에이티브
    protected void InventoryCreativeEvent(InventoryCreativeEvent event) {

        ItemStack cursorAbility = event.getCursor();

        // 키트 식별
        if (!checkKit(cursorAbility)) return;


        // 이벤트 취소
        event.setCancelled(true);

    }

}
