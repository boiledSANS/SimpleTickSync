package loggamja.sync;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class TickSyncConfig {
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .registerTypeAdapter(TickSyncConfig.class, (InstanceCreator<TickSyncConfig>) type -> new TickSyncConfig())
            .create();
    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "simpleticksync-config.json");

    public boolean isTickSyncOn = true;
    public boolean useDebugScreen = false;

    // 고정 모드에서 쓰는 여유 시간(ms), 설정 화면 슬라이더로 1~50 조절
    public int marginMs = 10;
    // 싱크 보정 최소 간격(ms), 100~1000
    public int syncIntervalMs = 1000;

    // 싱글톤 (load()가 역직렬화된 인스턴스로 통째로 교체하므로 final이 아님)
    public static TickSyncConfig INSTANCE = new TickSyncConfig();

    public void load() {
        if (!CONFIG_FILE.exists()) return;

        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            TickSyncConfig loaded = GSON.fromJson(reader, TickSyncConfig.class);
            if (loaded != null) {
                INSTANCE = loaded;
            }
        } catch (IOException e) {
            TickSyncMain.LOGGER.error("Failed to load config", e);
        } catch (JsonParseException e) {
            TickSyncMain.LOGGER.error("Config file is malformed, falling back to defaults", e);
            INSTANCE = new TickSyncConfig();
        }
    }
    public void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            TickSyncMain.LOGGER.error("Failed to save config", e);
        }
    }
}
