package kr.sizniss.manager;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.*;
import java.nio.charset.StandardCharsets;

import static kr.sizniss.manager.Manager.plugin;

public class Config {

    private JsonObject config;


    public Config() {

        // 콘피그 불러오기
        LoadConfig();

    }


    public JsonObject getConfig() {
        return config;
    }

    public String getServerTitle() {
        return config.get("ServerTitle").getAsString();
    }

    public String getServerMotd() {
        return config.get("ServerMotd").getAsString();
    }


    // 콘피그 불러오기
    public void LoadConfig() {

        File file = new File(plugin.getDataFolder(), "config.json");
        if (!file.exists()) {
            plugin.saveResource("config.json", false);
        }

        try {

            InputStream inputStream = new FileInputStream(file);
            Reader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);

            JsonParser parser = new JsonParser();
            config = parser.parse(reader).getAsJsonObject();

            reader.close();
            inputStream.close();

        }
        catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    // 콘피그 저장
    public void SaveConfig() {

        File file = new File(plugin.getDataFolder(), "config.json");
        if (!file.exists()) {
            plugin.saveResource("config.json", false);
        }

        try {

            Writer writer = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8);

            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(config, writer);
            writer.append(System.lineSeparator());
            writer.flush();

            writer.close();

        }
        catch (IOException ex) {
            ex.printStackTrace();
        }

    }

}
