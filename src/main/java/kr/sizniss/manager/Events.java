package kr.sizniss.manager;

import kr.sizniss.weapon.Weapon;
import kr.sizniss.weapon.weapon.IWeapon;
import kr.sizniss.zombieSurvival.Data;
import kr.sizniss.zombieSurvival.ZombieSurvival;
import kr.sizniss.zombieSurvival.customevent.DefaultConvertEvent;
import kr.sizniss.zombieSurvival.customevent.HumanConvertEvent;
import kr.sizniss.zombieSurvival.customevent.TimerEvent;
import kr.sizniss.zombieSurvival.customevent.ZombieConvertEvent;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.*;
import org.bukkit.event.server.PluginEnableEvent;
import org.bukkit.event.server.ServerListPingEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;

import static kr.sizniss.manager.Manager.*;

public class Events implements Listener {

    String serverTitle = variable.getServerTitle();
    String serverMotd = variable.getServerMotd();


    // 플러그인 활성화
    @EventHandler
    private void PluginEnableEvent(PluginEnableEvent event) {

        if (event.getPlugin().getName().equals("Manager")) {

            World world = Bukkit.getWorld("world");

            // 세계 규칙 설정
            world.setGameRule(GameRule.ANNOUNCE_ADVANCEMENTS, false); // 발전 과제 알림 비활성화
            world.setGameRule(GameRule.BLOCK_EXPLOSION_DROP_DECAY, true);
            world.setGameRule(GameRule.COMMAND_BLOCK_OUTPUT, true);
            world.setGameRule(GameRule.COMMAND_MODIFICATION_BLOCK_LIMIT, 32768);
            world.setGameRule(GameRule.DISABLE_ELYTRA_MOVEMENT_CHECK, false);
            world.setGameRule(GameRule.DISABLE_PLAYER_MOVEMENT_CHECK, false);
            world.setGameRule(GameRule.DISABLE_RAIDS, false);
            world.setGameRule(GameRule.DO_DAYLIGHT_CYCLE, true);
            world.setGameRule(GameRule.DO_ENTITY_DROPS, true);
            world.setGameRule(GameRule.DO_FIRE_TICK, false); // 불 번짐 비활성화
            world.setGameRule(GameRule.DO_INSOMNIA, false); // 팬텀 생성 비활성화
            world.setGameRule(GameRule.DO_IMMEDIATE_RESPAWN, true); // 즉시 부활 활성화
            world.setGameRule(GameRule.DO_LIMITED_CRAFTING, false);
            world.setGameRule(GameRule.DO_MOB_LOOT, false); // 몬스터의 아이템 및 경험치 드롭 비활성화
            world.setGameRule(GameRule.DO_MOB_SPAWNING, false); // 자연적인 몬스터 생성 비활성화
            world.setGameRule(GameRule.DO_PATROL_SPAWNING, false); // 약탈자, 정찰대 생성 비활성화
            world.setGameRule(GameRule.DO_TILE_DROPS, false); // 블럭 파괴 시 아이템 및 경험치 드롭 비활성화
            world.setGameRule(GameRule.DO_TRADER_SPAWNING, false); // 떠돌이 상인 생성 비활성화
            world.setGameRule(GameRule.DO_VINES_SPREAD, false); // 덩굴 번짐 비활성화
            world.setGameRule(GameRule.DO_WEATHER_CYCLE, true);
            world.setGameRule(GameRule.DO_WARDEN_SPAWNING, false); // 워든 생성 비활성화
            world.setGameRule(GameRule.DROWNING_DAMAGE, true);
            world.setGameRule(GameRule.ENDER_PEARLS_VANISH_ON_DEATH, true);
            world.setGameRule(GameRule.FALL_DAMAGE, false); // 추락 피해 비활성화
            world.setGameRule(GameRule.FIRE_DAMAGE, true);
            world.setGameRule(GameRule.FORGIVE_DEAD_PLAYERS, true);
            world.setGameRule(GameRule.FREEZE_DAMAGE, true);
            world.setGameRule(GameRule.GLOBAL_SOUND_EVENTS, true);
            world.setGameRule(GameRule.KEEP_INVENTORY, true); // 인벤토리 보존 활성화
            world.setGameRule(GameRule.LAVA_SOURCE_CONVERSION, false);
            world.setGameRule(GameRule.LOG_ADMIN_COMMANDS, true);
            world.setGameRule(GameRule.MAX_COMMAND_CHAIN_LENGTH, 65536);
            world.setGameRule(GameRule.MAX_COMMAND_FORK_COUNT, 65536);
            world.setGameRule(GameRule.MAX_ENTITY_CRAMMING, 50); // 겹쳐지는 최대 엔티티 수
            world.setGameRule(GameRule.MINECART_MAX_SPEED, 8);
            world.setGameRule(GameRule.MOB_EXPLOSION_DROP_DECAY, true);
            world.setGameRule(GameRule.MOB_GRIEFING, false); // 몬스터의 블럭 파괴 및 아이템 상호작용 비활성화
            world.setGameRule(GameRule.NATURAL_REGENERATION, true);
            world.setGameRule(GameRule.PLAYERS_NETHER_PORTAL_CREATIVE_DELAY, 1);
            world.setGameRule(GameRule.PLAYERS_NETHER_PORTAL_DEFAULT_DELAY, 80);
            world.setGameRule(GameRule.PLAYERS_SLEEPING_PERCENTAGE, 100);
            world.setGameRule(GameRule.PROJECTILES_CAN_BREAK_BLOCKS, false); // 투사체의 블럭 파괴 비활성화
            world.setGameRule(GameRule.RANDOM_TICK_SPEED, 3);
            world.setGameRule(GameRule.REDUCED_DEBUG_INFO, true); // 디버그 화면 간략화 활성화
            world.setGameRule(GameRule.SEND_COMMAND_FEEDBACK, true);
            world.setGameRule(GameRule.SHOW_DEATH_MESSAGES, false); // 사망 메시지 비활성화
            world.setGameRule(GameRule.SNOW_ACCUMULATION_HEIGHT, 1);
            world.setGameRule(GameRule.SPAWN_CHUNK_RADIUS, 2);
            world.setGameRule(GameRule.SPAWN_RADIUS, 10);
            world.setGameRule(GameRule.SPECTATORS_GENERATE_CHUNKS, false); // 관전자 플레이어의 청크 로드 비활성화
            world.setGameRule(GameRule.TNT_EXPLOSION_DROP_DECAY, false);
            world.setGameRule(GameRule.UNIVERSAL_ANGER, false);
            world.setGameRule(GameRule.WATER_SOURCE_CONVERSION, true);

        }

    }


    // 서버 목록 핑
    @EventHandler
    private void ServerListPingEvent(ServerListPingEvent event) {
        event.setMotd(serverTitle + " §f" + serverMotd);
    }


    // 플레이어 입장
    @EventHandler
    private void PlayerJoinEvent(PlayerJoinEvent event) {

        Player player = event.getPlayer();

        // 입장 메시지
        event.setJoinMessage(serverTitle + " §6§l" + player.getName() + "§f§l님께서 서버에 입장하셨습니다.");

        // 플레이어를 로비로 위치 이동
        player.teleport(ZombieSurvival.data.getLobbyLocation());

    }


    // 플레이어 퇴장
    @EventHandler
    private void PlayerQuitEvent(PlayerQuitEvent event) {

        Player player = event.getPlayer();

        // 퇴장 메시지
        event.setQuitMessage(serverTitle + " §6§l" + player.getName() + "§f§l님께서 서버에서 퇴장하셨습니다.");

    }


    // 플레이어 부활
    @EventHandler
    private void PlayerRespawnEvent(PlayerRespawnEvent event) {

        Player player = event.getPlayer();
        kr.sizniss.zombieSurvival.Manager manager = ZombieSurvival.manager;
        Data data = ZombieSurvival.data;

        // 플레이어가 좀비 서바이벌 게임에 참여 중일 경우
        if (manager.getPlayerList().contains(player)) {
            return;
        }

        // 부활 위치 설정
        event.setRespawnLocation(data.getLobbyLocation());

    }


    // 플레이어의 경험치 변동
    @EventHandler
    private void PlayerExpChangeEvent(PlayerExpChangeEvent event) {
        event.setAmount(0);
    }


    // 플레이어의 아이템 내구도 손상
    @EventHandler
    private void PlayerItemDamageEvent(PlayerItemDamageEvent event) {
        event.setCancelled(true);
    }


    // 플레이어의 손 전환
    @EventHandler
    private void PlayerSwapHandItemsEvent(PlayerSwapHandItemsEvent event) {
        event.setCancelled(true);
    }


    // 플레이어의 커맨드 입력
    @EventHandler
    private void PlayerCommandPreprocessEvent(PlayerCommandPreprocessEvent event) {

        Player player = event.getPlayer();
        String[] command = event.getMessage().split(" ");

        // '?' 명령어 금지
        if (command[0].toLowerCase().equals("/?")) {
            if (!player.hasPermission("manager.op")) {
                event.setCancelled(true);
            }
        }

        // 'about' 명령어 금지
        else if (command[0].toLowerCase().equals("/about")) {
            if (!player.hasPermission("manager.op")) {
                event.setCancelled(true);
            }
        }

        // 'help' 명령어 금지
        else if (command[0].toLowerCase().equals("/help")) {
            if (!player.hasPermission("manager.op")) {
                event.setCancelled(true);
            }
        }

        // 'pl' 명령어 금지
        else if (command[0].toLowerCase().equals("/pl")) {
            if (!player.hasPermission("manager.op")) {
                event.setCancelled(true);
            }
        }

        // 'plugins' 명령어 금지
        else if (command[0].toLowerCase().equals("/plugins")) {
            if (!player.hasPermission("manager.op")) {
                event.setCancelled(true);
            }
        }

        // 'ver' 명령어 금지
        else if (command[0].toLowerCase().equals("/ver")) {
            if (!player.hasPermission("manager.op")) {
                event.setCancelled(true);
            }
        }

        // 'version' 명령어 금지
        else if (command[0].toLowerCase().equals("/version")) {
            if (!player.hasPermission("manager.op")) {
                event.setCancelled(true);
            }
        }


        // 'minecraft' 명령어 금지
        else if (command[0].toLowerCase().contains("/minecraft")) {
            if (!player.hasPermission("manager.op")) {
                event.setCancelled(true);
            }
        }

        // 'me' 명령어 금지
        else if (command[0].toLowerCase().equals("/me")) {
            if (!player.hasPermission("manager.op")) {
                event.setCancelled(true);
            }
        }

        // 'msg' 명령어 금지
        else if (command[0].toLowerCase().contains("/msg")) {
            if (!player.hasPermission("manager.op")) {
                event.setCancelled(true);
            }
        }

        // 'tell' 명령어 금지
        else if (command[0].toLowerCase().equals("/tell")) {
            if (!player.hasPermission("manager.op")) {
                event.setCancelled(true);
            }
        }

    }


    // 허기 레벨 변경
    @EventHandler
    private void FoodLevelChangeEvent(FoodLevelChangeEvent event) {
        event.setCancelled(true);
    }


    // 엔티티 피해
    @EventHandler
    private void EntityDamageEvent(EntityDamageEvent event) {

        // 엔티티 타입이 플레이어가 아닐 경우
        if (event.getEntityType() != EntityType.PLAYER) {
            return;
        }

        Player player = (Player) event.getEntity();


        // 공허에 피해를 입은 것이 아닐 경우
        if (event.getCause() != EntityDamageEvent.DamageCause.VOID) {
            return;
        }


        kr.sizniss.zombieSurvival.Manager manager = ZombieSurvival.manager;

        // 좀비 서바이벌 게임에 참여 중일 경우
        if (manager.getPlayerList().contains(player)) {

            kr.sizniss.zombieSurvival.Manager.GameProgress gameProgress = manager.getGameProgress();

            // 게임 진행 상태가 운휴 중이거나 대기 중일 경우
            if (gameProgress == kr.sizniss.zombieSurvival.Manager.GameProgress.IDLE
                    || gameProgress == kr.sizniss.zombieSurvival.Manager.GameProgress.WAITING) {

                // 이벤트 취소
                event.setCancelled(true);

                // 플레이어를 대기실로 위치 이동
                Data data = ZombieSurvival.data;
                player.teleport(data.getWaitingRoomLocation());

            }

        }

        // 좀비 서바이벌 게임에 참여 중이 아닐 경우
        else {

            // 이벤트 취소
            event.setCancelled(true);

            // 플레이어를 로비로 위치 이동
            Data data = ZombieSurvival.data;
            player.teleport(data.getLobbyLocation());

        }

    }


    // 라운드 시작
    @EventHandler
    private void TimerEvent(TimerEvent event) {

        kr.sizniss.zombieSurvival.Manager manager = ZombieSurvival.manager;
        kr.sizniss.zombieSurvival.Manager.GameProgress gameProgress = manager.getGameProgress();
        
        // 게임 진행 상태가 게임 중일 경우
        if (gameProgress == kr.sizniss.zombieSurvival.Manager.GameProgress.READY
                || gameProgress == kr.sizniss.zombieSurvival.Manager.GameProgress.GAME) {

            ArrayList<Location> mapLocation = manager.getMapLocation();
            Location location = utility.getMiddleLocation(mapLocation);
            World world = location.getWorld();

            int range = 25;

            // 위치
            for (int x = -range * 2; x <= range * 2; x += range) {
                for (int z = -range * 2; z <= range * 2; z += range) {

                    if (x == 0 && z == 0) {
                        continue;
                    }

                    // 개수
                    for (int i = 0; i < (int) (Math.random() * 4); i++) {

                        // 아머스탠드 생성
                        ArmorStand armorStand = (ArmorStand) world.spawnEntity(
                                new Location(world,
                                        location.getX() + x,
                                        location.getY(),
                                        location.getZ() + -z),
                                EntityType.ARMOR_STAND);

                        // 아머스탠드 옵션 설정
                        armorStand.setMarker(true);
                        armorStand.setSmall(true);
                        armorStand.setVisible(false);

                        // 아머스탠드 제거
                        Bukkit.getScheduler().runTaskLater(plugin, () -> {
                            if (armorStand != null && !armorStand.isDead()) {
                                armorStand.remove();
                            }
                        }, (int) (Math.random() * 2 + 1) * 20);

                    }

                }
            }
            
        }

    }


    // 기본 변환
    @EventHandler
    private void DefaultConvertEvent(DefaultConvertEvent event) {

        Player player = event.getPlayer();

        // 체력 설정
        double maxHealth = 20;
        player.getAttribute(Attribute.MAX_HEALTH).setBaseValue(maxHealth);
        player.setHealth(maxHealth);

        // 이동 속도 설정
        double moveSpeed = 0.1;
        player.getAttribute(Attribute.MOVEMENT_SPEED).setBaseValue(moveSpeed);

        // 포션 효과 초기화
        Bukkit.getScheduler().runTaskLater(plugin, () -> { for (PotionEffect potion : player.getActivePotionEffects()) player.removePotionEffect(potion.getType()); }, 0);

    }


    // 인간 변환
    @EventHandler
    private void HumanConvertEvent(HumanConvertEvent event) {

        // 이벤트 취소
        event.setCancelled(true);

        Player player = event.getPlayer();

        // 갑옷 초기화
        player.getInventory().setHelmet(new ItemStack(Material.AIR));
        player.getInventory().setChestplate(new ItemStack(Material.AIR));
        player.getInventory().setLeggings(new ItemStack(Material.AIR));
        player.getInventory().setBoots(new ItemStack(Material.AIR));
        
        // 인간의 주 무기 지급
        try {
            String[] mainWeapons = { "MP5", "SPAS-12", "Steyr Scout", "P90 베놈", "KRISS Vector 스컬", "AR-57 플라즈마", "M1928 Thompson 실버", "M16A4 프리즈", "M1887 Winchester 실버", "M134 Minigun", "석궁", "RPG-7", "화염 방사기", "Barret M99" };
            IWeapon weaponInstance = Weapon.weaponClasses.get(mainWeapons[(int) (Math.random() * mainWeapons.length)]).getDeclaredConstructor().newInstance();
            Weapon.weaponInstances.add(weaponInstance);
            ItemStack mainWeapon = weaponInstance.getWeapon();
            player.getInventory().setItem(0, mainWeapon);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        
        // 인간의 보조 무기 지급
        try {
            String[] subWeapons = { "HK USP", "Desert Eagle", "Beretta M93R", "M79 소드오프", "덕 풋", "토치" };
            IWeapon weaponInstance = Weapon.weaponClasses.get(subWeapons[(int) (Math.random() * subWeapons.length)]).getDeclaredConstructor().newInstance();
            Weapon.weaponInstances.add(weaponInstance);
            ItemStack subWeapon = weaponInstance.getWeapon();
            player.getInventory().setItem(1, subWeapon);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }

        // 인간의 검 지급
        ItemStack sword = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta swordMeta = sword.getItemMeta();
        swordMeta.setDisplayName("§9인간의 검");
        sword.setItemMeta(swordMeta);
        player.getInventory().setItem(2, sword);

        // 체력 설정
        double maxHealth = 20;
        player.getAttribute(Attribute.MAX_HEALTH).setBaseValue(maxHealth);
        player.setHealth(maxHealth);

        // 이동 속도 설정
        double moveSpeed = 0.1;
        player.getAttribute(Attribute.MOVEMENT_SPEED).setBaseValue(moveSpeed);

        // 포션 효과 초기화
        Bukkit.getScheduler().runTaskLater(plugin, () -> { for (PotionEffect potion : player.getActivePotionEffects()) player.removePotionEffect(potion.getType()); }, 0);


        // 모험 모드로 변경
        player.setGameMode(GameMode.ADVENTURE);

    }


    // 좀비 변환
    @EventHandler
    private void ZombieConvertEvent(ZombieConvertEvent event) {

        // 이벤트 취소
        event.setCancelled(true);

        Player player = event.getPlayer();

        // 좀비의 머리 지급
        ItemStack head = new ItemStack(Material.JACK_O_LANTERN);
        ItemMeta headMeta = head.getItemMeta();
        headMeta.setDisplayName("§c좀비의 머리");
        head.setItemMeta(headMeta);
        player.getInventory().setHelmet(head);

        // 갑옷 지급
        player.getInventory().setChestplate(new ItemStack(Material.CHAINMAIL_CHESTPLATE));
        player.getInventory().setLeggings(new ItemStack(Material.CHAINMAIL_LEGGINGS));
        player.getInventory().setBoots(new ItemStack(Material.CHAINMAIL_BOOTS));

        // 좀비의 손 지급
        ItemStack hand = new ItemStack(Material.NETHER_WART);
        ItemMeta handMeta = hand.getItemMeta();
        handMeta.setDisplayName("§c좀비의 손");
        hand.setItemMeta(handMeta);
        player.getInventory().setItem(0, hand);

        player.getInventory().setItem(1, new ItemStack(Material.AIR));

        player.getInventory().setItem(2, new ItemStack(Material.AIR));

        // 체력 설정
        double maxHealth = 100;
        player.getAttribute(Attribute.MAX_HEALTH).setBaseValue(maxHealth);
        player.setHealth(maxHealth);

        // 이동 속도 설정
        double moveSpeed = 0.1;
        player.getAttribute(Attribute.MOVEMENT_SPEED).setBaseValue(moveSpeed);

        // 포션 효과 적용
        PotionEffectType regenerationType = PotionEffectType.REGENERATION;
        int regenerationDuration = Integer.MAX_VALUE;
        int regenerationLevel = 4;
        PotionEffect regenerationPotion = new PotionEffect(regenerationType, regenerationDuration, regenerationLevel - 1, true, false);
        Bukkit.getScheduler().runTaskLater(plugin, () -> player.addPotionEffect(regenerationPotion), 0);

        PotionEffectType resistanceType = PotionEffectType.RESISTANCE;
        int resistanceDuration = Integer.MAX_VALUE;
        int resistanceLevel = 3;
        PotionEffect resistancePotion = new PotionEffect(resistanceType, resistanceDuration, resistanceLevel - 1, true, false);
        Bukkit.getScheduler().runTaskLater(plugin, () -> player.addPotionEffect(resistancePotion), 0);

        PotionEffectType speedType = PotionEffectType.SPEED;
        int speedDuration = Integer.MAX_VALUE;
        int speedLevel = 2;
        PotionEffect speedPotion = new PotionEffect(speedType, speedDuration, speedLevel - 1, true, false);
        Bukkit.getScheduler().runTaskLater(plugin, () -> player.addPotionEffect(speedPotion), 0);


        // 모험 모드로 변경
        player.setGameMode(GameMode.ADVENTURE);

    }

}
