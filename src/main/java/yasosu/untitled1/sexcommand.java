package yasosu.untitled1;

import org.bukkit.ChatColor;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;

public class sexcommand implements CommandExecutor {

    private final Untitled1 plugin;
    public sexcommand(Untitled1 plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        Player player = (Player) commandSender;
        Player targetPlayer = getTargetPlayer(player);
        switch (command.getName().toLowerCase()) {
            case "sex":
                if (targetPlayer == null) {
                    player.sendMessage("§cВы должны смотреть на другого игрока!");
                    return true;
                }

                player.sendMessage(ChatColor.GREEN + "Запрос отправлен!");
                targetPlayer.sendMessage(ChatColor.GREEN + "Вам был отправлен запрос...");

                TextComponent yes = new TextComponent(ChatColor.GREEN + "Да");
                TextComponent no = new TextComponent(ChatColor.RED + "Нет");
                yes.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/yescommand"));
                no.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/nocommand"));

                targetPlayer.spigot().sendMessage(yes, new TextComponent(" | "), no);
                return true;

            case "yescommand":
                Player target = getTargetPlayer(player); // можно использовать saved target из HashMap для точности
                if (target == null) {
                    player.sendMessage(ChatColor.RED + "Игрок не найден!");
                    return true;
                }

                new BukkitRunnable() {
                    int counter = 7;
                    @Override
                    public void run() {
                        //эфекты которые даем до
                        player.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 40, 255));
                        target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 40, 255));
                        player.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 40, 255));
                        target.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 40, 255));

                        if (counter > 0) {
                            //партиклы
                            player.getWorld().spawnParticle(Particle.HEART, player.getLocation(), 10, 0.5, 0.5, 0.5, 0.05);
                            target.getWorld().spawnParticle(Particle.HEART, target.getLocation(), 10, 0.5, 0.5, 0.5, 0.05);
                            //звуки
                            player.playSound(player.getLocation(), Sound.ENTITY_TROPICAL_FISH_FLOP, 1,1);
                            target.playSound(target.getLocation(), Sound.ENTITY_ZOMBIE_ATTACK_WOODEN_DOOR, 1,1);
                            counter--;
                        } else {
                            this.cancel();
                            //оКОНЧАНИЕ
                            player.getWorld().spawnParticle(Particle.CLOUD, player.getLocation(), 10, 0.5, 0.5, 0.5, 0.05);
                        }
                    }
                }.runTaskTimer(plugin, 0L, 20L);
                return true;

            case "nocommand":
                player.sendMessage(ChatColor.RED + "Вам отказано");
                return true;
        }

        return true;
    }

    //берем игрока в прицеле
    private Player getTargetPlayer(Player player) {
        var result = player.getWorld().rayTraceEntities(
                player.getEyeLocation(),
                player.getEyeLocation().getDirection(),
                3,
                0.5,
                entity -> (entity instanceof Player && !entity.equals(player))
        );
        if (result != null && result.getHitEntity() instanceof Player) {
            return (Player) result.getHitEntity();
        }
        return null;
    }

}

