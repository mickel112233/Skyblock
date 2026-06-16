package com.adminmod.minions;

import com.adminmod.minions.api.*;
import com.adminmod.minions.gui.*;
import com.adminmod.minions.item.*;
import com.adminmod.minions.util.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.command.CommandManager;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AdminMinions implements ModInitializer {
    public static final String MOD_ID = "adminmod-minions";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item WHEAT_MINION_1 = new CustomMinionItem(new Item.Settings(), "Wheat", 1);
    public static final Item COBBLE_MINION_1 = new CustomMinionItem(new Item.Settings(), "Cobblestone", 1);
    public static final Item OAK_MINION_1 = new CustomMinionItem(new Item.Settings(), "Oak", 1);
    public static final Item DIAMOND_MINION_1 = new CustomMinionItem(new Item.Settings(), "Diamond", 1);

    @Override
    public void onInitialize() {
        registerMinion("wheat_minion_1", "Wheat", WHEAT_MINION_1);
        registerMinion("cobblestone_minion_1", "Cobblestone", COBBLE_MINION_1);
        registerMinion("oak_minion_1", "Oak", OAK_MINION_1);
        registerMinion("diamond_minion_1", "Diamond", DIAMOND_MINION_1);

        ServerLifecycleEvents.SERVER_STARTED.register(StorageUtils::load);
        ServerLifecycleEvents.SERVER_STOPPING.register(s -> StorageUtils.save());

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("minion")
                .requires(source -> source.hasPermissionLevel(4))
                .then(CommandManager.literal("give")
                    .then(CommandManager.literal("wheat").executes(c -> {
                        c.getSource().getPlayer().getInventory().insertStack(new ItemStack(WHEAT_MINION_1));
                        return 1;
                    }))
                    .then(CommandManager.literal("cobble").executes(c -> {
                        c.getSource().getPlayer().getInventory().insertStack(new ItemStack(COBBLE_MINION_1));
                        return 1;
                    }))
                )
                .then(CommandManager.literal("admin").executes(c -> {
                    new AdminGui(c.getSource().getPlayer()).open();
                    return 1;
                }))
            );
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            MinionRegistry.tickAll(server.getOverworld());
            if (server.getTicks() % 1200 == 0) {
                StorageUtils.save();
            }
        });

        LOGGER.info("Admin Minions Mod Fully Initialized.");
    }

    private void registerMinion(String id, String type, Item item) {
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, id), item);
        MinionRegistry.registerMinionItem(type, item);
    }
}
