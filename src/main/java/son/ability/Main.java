package son.ability;

import org.bukkit.plugin.java.JavaPlugin;
import son.ability.abilities.skills.SkillListener;
import son.ability.manager.CommandHandler;
import son.ability.manager.AbilityManager;

public final class Main extends JavaPlugin {

    private AbilityManager abilityManager;

    @Override
    public void onEnable() {
        abilityManager = new AbilityManager();
        getCommand("ab").setExecutor(new CommandHandler(abilityManager));
        getServer().getPluginManager().registerEvents(new SkillListener(), this);
        getLogger().info("플러그인이 활성화되었습니다.");

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
