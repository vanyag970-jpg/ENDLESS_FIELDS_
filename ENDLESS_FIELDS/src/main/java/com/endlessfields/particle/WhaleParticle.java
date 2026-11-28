package com.endlessfields.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;

public class WhaleParticle extends TextureSheetParticle {
    protected WhaleParticle(ClientLevel level, double x, double y, double z, SpriteSet sprites) {
        super(level, x, y, z);
        this.setSprite(sprites.get(0, 1));
        this.xd = 0.12;
        this.yd = 0.0;
        this.zd = 0.0;
        this.quadSize = 26.0F;
        this.lifetime = 260;
        this.gravity = 0.0F;
        this.hasPhysics = false;
        this.alpha = 0.58F;
    }

    @Override public void tick() {
        super.tick();
        float fadeIn = Mth.clamp(age / 35.0F, 0.0F, 1.0F);
        float fadeOut = Mth.clamp((lifetime - age) / 65.0F, 0.0F, 1.0F);
        this.alpha = 0.58F * Math.min(fadeIn, fadeOut);
        this.quadSize = 26.0F + Mth.sin(age * 0.025F) * 0.12F;
    }

    @Override public ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }

    public record Provider(SpriteSet sprites) implements ParticleProvider<SimpleParticleType> {
        @Override public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z,
                                                 double dx, double dy, double dz) {
            return new WhaleParticle(level, x, y, z, sprites);
        }
    }
}
