package net.mofusya.randomly_exploding_mobs.config;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.mofusya.randomly_exploding_mobs.C;
import net.mofusya.ornatelib.config.JsonConfig;

public class ServerConfig {

    public static final JsonConfig SERVER = new JsonConfig(C.MOD_ID + "-server", () -> {
        JsonObject json = new JsonObject();

        json.addProperty(C.EXPLODE_MIN_TICk, 200);
        json.addProperty(C.EXPLODE_MAX_TICk, 2400);

        JsonArray excludedMobsArray = new JsonArray();
        excludedMobsArray.add("minecraft:ender_dragon");
        json.add(C.EXCLUDED_MOBS, excludedMobsArray);

        return json;
    });
}
