package net.mofusya.randomly_exploding_mobs;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.mofusya.randomly_exploding_mobs.config.ServerConfig;
import org.slf4j.Logger;

@Mod(RandomlyExplodingMobs.MOD_ID)
public class RandomlyExplodingMobs
{
    public static final String MOD_ID = "randomly_exploding_mobs";
    private static final Logger LOGGER = LogUtils.getLogger();

    public RandomlyExplodingMobs()
    {
        ServerConfig.SERVER.load();

        MinecraftForge.EVENT_BUS.register(this);
    }
}
