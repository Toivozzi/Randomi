package me.Toivow.randomi;

import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class Randomi extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @Override
    public void onDisable() {
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Material[] materials = Material.values();
        Material randomMaterial;

        do {
            randomMaterial = materials[
                    ThreadLocalRandom.current().nextInt(materials.length)
                    ];
        } while (!randomMaterial.isItem()
                || randomMaterial == Material.AIR);

        event.setDropItems(false);

        ItemStack drop = new ItemStack(randomMaterial);

        event.getBlock().getWorld().dropItemNaturally(
                event.getBlock().getLocation().add(0.5, 0.5, 0.5),
                drop
        );
    }
}