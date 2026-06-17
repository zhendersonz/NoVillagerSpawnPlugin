package com.hendi.novillagerspawn;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class NoVillagerSpawn extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        removeExistingVillagers();
        getLogger().info("NoVillagerSpawn ativado - novos aldeoes serao bloqueados!");
    }

    private void removeExistingVillagers() {
        int total = 0;
        for (World world : Bukkit.getWorlds()) {
            for (Entity entity : world.getEntitiesByClass(Entity.class)) {
                if (entity.getType() == EntityType.VILLAGER) {
                    entity.remove();
                    total++;
                }
            }
        }
        if (total > 0) {
            getLogger().info(total + " aldeoes existentes foram removidos.");
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("removevillagers")) {
            removeExistingVillagers();
            sender.sendMessage("§aAldeoes removidos!");
            return true;
        }
        return false;
    }

    @EventHandler
    public void onChunkLoad(ChunkLoadEvent event) {
        for (Entity entity : event.getChunk().getEntities()) {
            if (entity.getType() == EntityType.VILLAGER) {
                entity.remove();
            }
        }
    }

    @EventHandler
    public void onCreatureSpawn(CreatureSpawnEvent event) {
        if (event.getEntityType() == EntityType.VILLAGER) {
            event.setCancelled(true);
        }
    }
}
