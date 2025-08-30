package com.example.headplugin;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class HeadPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("HeadPlugin が有効になりました！");
    }

    @Override
    public void onDisable() {
        getLogger().info("HeadPlugin が無効になりました。");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("このコマンドはプレイヤーのみ実行できます！");
            return true;
        }

        if (command.getName().equalsIgnoreCase("head")) {
            ItemStack hand = player.getInventory().getItemInMainHand();

            if (hand == null || hand.getType() == Material.AIR) {
                player.sendMessage("§c手にアイテムを持ってください！");
                return true;
            }

            // 現在のヘルメットを退避
            ItemStack oldHelmet = player.getInventory().getHelmet();

            // 手に持っているアイテムをヘルメットに装備
            player.getInventory().setHelmet(hand);

            // 手に持っていたアイテムを消す
            player.getInventory().setItemInMainHand(null);

            // 元のヘルメットがあれば手に戻す
            if (oldHelmet != null && oldHelmet.getType() != Material.AIR) {
                player.getInventory().setItemInMainHand(oldHelmet);
            }

            player.sendMessage("§aアイテムを頭に装備しました！");
            return true;
        }

        return false;
    }
}
