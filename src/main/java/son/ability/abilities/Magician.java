package son.ability.abilities;

import son.ability.manager.AbstractAbility;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import son.ability.manager.AbstractAbility;

public class Magician extends AbstractAbility {
    public Magician() {
        super("마법사", "마법사");
    }

    @Override
    public void active(Player player) {
        ItemStack fireballStick = new ItemStack(Material.STICK);
        ItemMeta meta = fireballStick.getItemMeta();

        if (meta != null) {
            meta.setDisplayName("§c파이어볼"); // 이름 설정
            fireballStick.setItemMeta(meta);
        }

        // 플레이어 인벤토리 첫 번째 칸에 지급
        player.getInventory().addItem(fireballStick);
        player.sendMessage(" 파이어볼 막대기를 지급했습니다!");
    }


    @Override
    public void passive(org.bukkit.entity.Player player) {
        // Passive ability logic for Magician
    }
}
