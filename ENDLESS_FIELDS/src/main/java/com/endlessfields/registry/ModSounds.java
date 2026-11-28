package com.endlessfields.registry;

import com.endlessfields.EndlessFields;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.eventbus.api.IEventBus;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, EndlessFields.MODID);
    public static final RegistryObject<SoundEvent> WHALE_CALL = SOUND_EVENTS.register("whale_call",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(EndlessFields.MODID, "whale_call")));
    public static void register(IEventBus bus) { SOUND_EVENTS.register(bus); }
    private ModSounds() {}
}
