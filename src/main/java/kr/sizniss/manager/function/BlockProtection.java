package kr.sizniss.manager.function;

import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.*;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class BlockProtection implements Listener {


    // 블럭 파괴
    @EventHandler
    private void BlockBreakEvent(BlockBreakEvent event) {

        Player player = event.getPlayer();

        // 권한이 있을 경우
        if(player.hasPermission("manager.op")) {

            // 크리에이티브 모드가 아닐 경우
            if (player.getGameMode() != GameMode.CREATIVE) {
                event.setCancelled(true);
            }

        }

        // 권한이 없을 경우
        else {
            event.setCancelled(true);
        }

    }


    // 블럭 설치
    @EventHandler
    private void BlockPlaceEvent(BlockPlaceEvent event) {

        Player player = event.getPlayer();

        // 권한이 있을 경우
        if(player.hasPermission("manager.op")) {

            // 크리에이티브 모드가 아닐 경우
            if (player.getGameMode() != GameMode.CREATIVE) {
                event.setCancelled(true);
            }

        }

        // 권한이 없을 경우
        else {
            event.setCancelled(true);
        }

    }


    // 블럭 번짐
    @EventHandler
    private void BlockSpreadEvent(BlockSpreadEvent event) {
        event.setCancelled(true);
    }


    // 블럭에 불 붙기
    @EventHandler
    private void BlockBurnEvent(BlockBurnEvent event) {
        event.setCancelled(true);
    }


    // 블럭 폭발
    @EventHandler
    private void BlockExplodeEvent(BlockExplodeEvent event) {
        event.blockList().clear();
    }


    // 엔티티 폭발
    @EventHandler
    private void EntityExplodeEvent(EntityExplodeEvent event) {
        event.blockList().clear();
    }


    // 플레이어의 양동이 비우기
    @EventHandler
    private void PlayerBucketEmptyEvent(PlayerBucketEmptyEvent event) {

        Player player = event.getPlayer();

        // 권한이 있을 경우
        if(player.hasPermission("manager.op")) {

            // 크리에이티브 모드가 아닐 경우
            if (player.getGameMode() != GameMode.CREATIVE) {
                event.setCancelled(true);
            }

        }

        // 권한이 없을 경우
        else {
            event.setCancelled(true);
        }

    }


    // 플레이어의 양동이 채우기
    @EventHandler
    private void PlayerBucketFillEvent(PlayerBucketFillEvent event) {

        Player player = event.getPlayer();

        // 권한이 있을 경우
        if(player.hasPermission("manager.op")) {

            // 크리에이티브 모드가 아닐 경우
            if (player.getGameMode() != GameMode.CREATIVE) {
                event.setCancelled(true);
            }

        }

        // 권한이 없을 경우
        else {
            event.setCancelled(true);
        }

    }


    // 플레이어 상호작용
    @EventHandler
    private void PlayerInteractEvent(PlayerInteractEvent event) {

        // 블럭을 우클릭하였을 경우
        if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {

            Player player = event.getPlayer();

            // 권한이 있을 경우
            if (player.hasPermission("manager.op")) {

                // 크리에이티브 모드가 아닐 경우
                if (player.getGameMode() != GameMode.CREATIVE) {
                    event.setCancelled(true);
                }

            }

            // 권한이 없을 경우
            else {
                event.setCancelled(true);
            }

        }

    }


}
