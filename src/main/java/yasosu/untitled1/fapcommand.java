package yasosu.untitled1;

import java.util.*;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.jetbrains.annotations.NotNull;

public class fapcommand  implements CommandExecutor, Listener {
    private final Map<UUID, Integer> clickCounter = new HashMap<>(); //считаем клики
    private final Set<UUID> activePlayers = new HashSet<>();

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        Player player = (Player) commandSender;
        UUID uuid = player.getUniqueId();

        activePlayers.add(uuid);
        clickCounter.put(uuid, 0);
        player.sendMessage("§aКликайте!");

        return true;
    }

    @EventHandler
    public void whenLeft(PlayerInteractEvent event){
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();

        if (!activePlayers.contains(uuid)) return;
        if (event.getAction() == Action.LEFT_CLICK_AIR || event.getAction() == Action.LEFT_CLICK_BLOCK){
            int clicks = clickCounter.getOrDefault(uuid, 0);
            clicks++;
            clickCounter.put(uuid, clicks);
            player.playSound(player.getLocation(), Sound.ENTITY_TROPICAL_FISH_FLOP, 1,1);
            if (clicks == 8){
                player.launchProjectile(Snowball.class);
                player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1,1);
                clickCounter.remove(uuid);
                activePlayers.remove(uuid);
            }
        }
    }
}
