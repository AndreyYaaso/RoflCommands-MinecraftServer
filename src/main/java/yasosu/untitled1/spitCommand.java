package yasosu.untitled1;

import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.LlamaSpit;
import org.bukkit.event.EventHandler;

import org.bukkit.util.Vector;

public class spitCommand implements CommandExecutor, Listener {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        Player player = (Player) commandSender;
        LlamaSpit spit = player.launchProjectile(LlamaSpit.class);
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_LLAMA_SPIT, 1,1);
        return true;
    }

    @EventHandler
    public void onSpitHit(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof LlamaSpit) {
            LlamaSpit spit = (LlamaSpit) event.getDamager();

            if (spit.getShooter() instanceof Player) {
                event.setDamage(0);
                Player shooter = (Player) spit.getShooter();
                Player victim = (Player) event.getEntity();
                shooter.sendMessage(ChatColor.GREEN + "Удачный плевок! Ты попал в " + victim.getName());
                victim.sendMessage(ChatColor.GREEN + "В тебя попал " + shooter.getName());
            }
        }
    }
}






