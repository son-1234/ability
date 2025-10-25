package son.ability.abilities.skills;

import org.bukkit.World;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.Player;

public class Fire implements Skill{
    @Override
    public void use(Player player){
        if (!canUse(player)) return;

        World world = player.getWorld();
        Fireball fireball = world.spawn(player.getEyeLocation().add(player.getLocation().getDirection().multiply(2)), Fireball.class);
        fireball.setShooter(player);
        fireball.setVelocity(player.getLocation().getDirection().multiply(1.5));
        fireball.setYield(3F);
        fireball.setIsIncendiary(false);

        //player.sendMessage("§c§l[Ability] §f파이어볼을 발사했습니다!");

    }
    @Override
    public String getName(){
        return "§c파이어볼";
    }
    @Override
    public String getDescription(){
        return "파이어볼 발사";
    }
    @Override
    public long getCooldown(){
        return 5000;
    }

}
