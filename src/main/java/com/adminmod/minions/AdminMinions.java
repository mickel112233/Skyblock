package com.adminmod.minions;
import com.adminmod.minions.api.*;
import com.adminmod.minions.gui.*;
import com.adminmod.minions.item.*;
import com.adminmod.minions.util.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.item.Item;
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
    public static final Item BOOSTER_COOKIE = new BoosterCookieItem(new Item.Settings());
    public static final Item SKYBLOCK_MENU = new SkyblockMenuItem(new Item.Settings().maxCount(1));

    @Override public void onInitialize() {
        LOGGER.info("Initializing Admin Minions Mod...");
        StorageUtils.load();
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "wheat_minion_1"), WHEAT_MINION_1);
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "booster_cookie"), BOOSTER_COOKIE);
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "skyblock_menu"), SKYBLOCK_MENU);
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("admin").then(CommandManager.literal("gui").executes(context -> {
                new AdminGui(context.getSource().getPlayer()).open();
                return 1;
            })));
            dispatcher.register(CommandManager.literal("rank").then(CommandManager.literal("gui").executes(context -> {
                new RankGui(context.getSource().getPlayer()).open();
                return 1;
            })));
        });
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            server.getWorlds().forEach(world -> {
                MinionRegistry.getAll().values().forEach(instance -> instance.tick(world, null));
            });
        });
    }
}
