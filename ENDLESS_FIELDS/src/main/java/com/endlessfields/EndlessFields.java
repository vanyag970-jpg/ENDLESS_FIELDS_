package com.endlessfields;

import com.endlessfields.command.LevelCommands;
import com.endlessfields.event.LevelEvents;
import com.endlessfields.particle.ModParticles;
import com.endlessfields.registry.ModSounds;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(EndlessFields.MODID)
public class EndlessFields {
    public static final String MODID = "endlessfields";

    public EndlessFields() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModParticles.register(modBus);
        ModSounds.register(modBus);
        MinecraftForge.EVENT_BUS.register(new LevelCommands());
        MinecraftForge.EVENT_BUS.register(new LevelEvents());
    }
}
