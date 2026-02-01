package yasosu.untitled1;

import org.bukkit.plugin.java.JavaPlugin;

public final class Untitled1 extends JavaPlugin {
    @Override
    public void onEnable() {
        getCommand("spit").setExecutor(new spitCommand());
        getServer().getPluginManager().registerEvents(new spitCommand(), this);
        //
        getCommand("pee").setExecutor(new peeComand(this));
        //
        getCommand("poop").setExecutor(new poopComand(this));
        //
        fapcommand fapInstance = new fapcommand();
        getCommand("fap").setExecutor(fapInstance);
        getServer().getPluginManager().registerEvents(fapInstance, this);

        //
        sexcommand myExecutor = new sexcommand(this);
        getCommand("sex").setExecutor(myExecutor);
        getCommand("yescommand").setExecutor(myExecutor);
        getCommand("nocommand").setExecutor(myExecutor);
    }

}
