package yasosu.untitled1;

import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;

public class poopComand implements CommandExecutor {

    private final Untitled1 plugin;
    public poopComand(Untitled1 plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        Player player = (Player) commandSender;
        player.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 90, 255));

        new BukkitRunnable() {
            int count = 0;

            @Override
            public void run() {
                if (count >= 9) {
                    this.cancel();
                    return;
                }
                ItemStack govno = new ItemStack(Material.BROWN_CONCRETE, 4);
                Item droppedItem = player.getWorld().dropItem(player.getLocation().add(0, 0.2, 0), govno);
                Vector direction = player.getLocation().getDirection().multiply(0.5);
                player.playSound(player.getLocation(), Sound.BLOCK_COMPOSTER_FILL, 1.0f, 1.0f);

                droppedItem.setVelocity(direction);
                droppedItem.setPickupDelay(1000);

                new BukkitRunnable() {
                    @Override
                    public void run() {
                        if (droppedItem.isValid()) {
                            droppedItem.remove();
                        }
                    }
                }.runTaskLater(plugin, 60L);
                count++;
            }
        }.runTaskTimer(plugin, 0L, 5L);
        return true;
    }
}

