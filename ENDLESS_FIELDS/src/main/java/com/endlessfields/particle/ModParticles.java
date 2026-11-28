package com.endlessfields.particle;

import com.endlessfields.EndlessFields;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.eventbus.api.IEventBus;

public final class ModParticles {
    public static final DeferredRegister<net.minecraft.core.particles.ParticleType<?>> TYPES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, EndlessFields.MODID);
    public static final RegistryObject<SimpleParticleType> WHALE = TYPES.register("whale", () -> new SimpleParticleType(false));
    public static void register(IEventBus bus) { TYPES.register(bus); }
    private ModParticles() {}
}
