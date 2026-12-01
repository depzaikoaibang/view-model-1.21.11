package ru.harimasa.viewmodel.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class VMConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File FILE = FabricLoader.getInstance().getConfigDir().resolve("viewmodel.json").toFile();

    public boolean enabled = true;
    public int swingSpeed = 6;

    public float mainX = 0.0f;
    public float mainY = 0.0f;
    public float mainZ = 0.0f;
    public float mainRotX = 0.0f;
    public float mainRotY = 0.0f;
    public float mainRotZ = 0.0f;
    public float mainScale = 1.0f;

    public float offX = 0.0f;
    public float offY = 0.0f;
    public float offZ = 0.0f;
    public float offRotX = 0.0f;
    public float offRotY = 0.0f;
    public float offRotZ = 0.0f;
    public float offScale = 1.0f;

    public void reset() {
        enabled = true;
        swingSpeed = 6;
        mainX = mainY = mainZ = 0.0f;
        mainRotX = mainRotY = mainRotZ = 0.0f;
        mainScale = 1.0f;
        offX = offY = offZ = 0.0f;
        offRotX = offRotY = offRotZ = 0.0f;
        offScale = 1.0f;
        save();
    }

    public static VMConfig load() {
        if (FILE.exists()) {
            try (FileReader reader = new FileReader(FILE)) {
                VMConfig cfg = GSON.fromJson(reader, VMConfig.class);
                if (cfg != null) return cfg;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        VMConfig defaultCfg = new VMConfig();
        defaultCfg.save();
        return defaultCfg;
    }

    public void save() {
        try (FileWriter writer = new FileWriter(FILE)) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
