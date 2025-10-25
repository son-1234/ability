package son.ability.abilities.skills;

import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.ItemStack;
import son.ability.abilities.skills.Skill;
import son.ability.abilities.skills.Fire;




public class SkillListener implements Listener{
    private  Skill fireball = new Fire();

    @EventHandler
    public void onPlayerUse(PlayerInteractEvent event) {
        if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            ItemStack item = event.getPlayer().getInventory().getItemInMainHand();
            if (item != null && item.hasItemMeta() &&
                    item.getItemMeta().hasDisplayName() &&
                    item.getItemMeta().getDisplayName().equals(fireball.getName())) {

                fireball.use(event.getPlayer());
            }
        }
    }
}

