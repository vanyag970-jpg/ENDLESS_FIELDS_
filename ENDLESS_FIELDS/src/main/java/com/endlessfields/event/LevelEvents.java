package com.endlessfields.event;

import com.endlessfields.EndlessFields;
import com.endlessfields.command.LevelCommands;
import com.endlessfields.particle.ModParticles;
import com.endlessfields.registry.ModSounds;
import com.endlessfields.world.LevelGenerator;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class LevelEvents {
    @SubscribeEvent
    public void onChunkLoad(ChunkEvent.Load event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (!level.dimension().equals(LevelCommands.ENDLESS_LEVEL)) return;
        LevelGenerator.generateChunk(level, event.getChunk());
    }

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.player instanceof ServerPlayer player)) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (!level.dimension().equals(LevelCommands.ENDLESS_LEVEL)) return;

        long started = player.getPersistentData().getLong("endlessfields_start");
        if (started <= 0L || player.getPersistentData().getBoolean("endlessfields_whale_seen")) return;
        if (level.getGameTime() - started < 6000L) return; // about five minutes after entry

        player.getPersistentData().putBoolean("endlessfields_whale_seen", true);
        double yaw = Math.toRadians(player.getYRot());
        double x = player.getX() - Math.sin(yaw) * 92.0;
        double z = player.getZ() + Math.cos(yaw) * 92.0;
        double y = 42.0;
        level.sendParticles(player, ModParticles.WHALE.get(), true, x, y, z, 1, 0, 0, 0, 0);
        player.playNotifySound(ModSounds.WHALE_CALL.get(), SoundSource.AMBIENT, 2.2F, 0.78F);
    }
}
