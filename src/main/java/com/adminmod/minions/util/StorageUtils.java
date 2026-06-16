package com.adminmod.minions.util;
import com.adminmod.minions.api.MinionRegistry;
import com.adminmod.minions.entity.MinionInstance;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
public class StorageUtils {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File DATA_FILE = FabricLoader.getInstance().getConfigDir().resolve("admin-minions.json").toFile();
    public static void save() {
        try (Writer writer = new OutputStreamWriter(new FileOutputStream(DATA_FILE), StandardCharsets.UTF_8)) {
            List<MinionSaveData> list = new ArrayList<>();
            MinionRegistry.getAll().values().forEach(m -> list.add(new MinionSaveData(m.getUuid(), m.getType(), m.getTier(), m.getOwner(), m.getPos().asLong())));
            GSON.toJson(list, writer);
        } catch (IOException e) { e.printStackTrace(); }
    }
    public static void load(MinecraftServer server) {
        if (!DATA_FILE.exists()) return;
        try (Reader reader = new InputStreamReader(new FileInputStream(DATA_FILE), StandardCharsets.UTF_8)) {
            MinionSaveData[] data = GSON.fromJson(reader, MinionSaveData[].class);
            if (data != null) {
                for (MinionSaveData d : data) {
                    MinionRegistry.register(new MinionInstance(server.getOverworld(), BlockPos.fromLong(d.pos), d.type, d.tier, d.owner, d.uuid));
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
    private static class MinionSaveData {
        UUID uuid; String type; int tier; UUID owner; long pos;
        public MinionSaveData(UUID u, String t, int tr, UUID o, long p) { uuid=u; type=t; tier=tr; owner=o; pos=p; }
    }
}
