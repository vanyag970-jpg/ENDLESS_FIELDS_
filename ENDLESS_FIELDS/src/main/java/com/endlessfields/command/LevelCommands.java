package com.endlessfields.command;

import com.endlessfields.EndlessFields;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class LevelCommands {
    public static final ResourceKey<Level> ENDLESS_LEVEL = ResourceKey.create(Registries.DIMENSION,
            new ResourceLocation(EndlessFields.MODID, "endless_fields"));

    @SubscribeEvent
    public void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("endlessfields")
                .then(Commands.literal("enter").executes(ctx -> enter(ctx.getSource().getPlayerOrException())))
                .then(Commands.literal("exit").executes(ctx -> exit(ctx.getSource().getPlayerOrException()))));
    }

    private int enter(ServerPlayer player) {
        ServerLevel target = player.getServer().getLevel(ENDLESS_LEVEL);
        if (target == null) {
            player.sendSystemMessage(Component.literal("ENDLESS FIELDS dimension is not available. Check the mod datapack resources."));
            return 0;
        }
        player.getPersistentData().putLong("endlessfields_start", target.getGameTime());
        player.getPersistentData().putBoolean("endlessfields_whale_seen", false);
        player.teleportTo(target, 0.5, 5.0, 0.5, -90.0F, 0.0F);
        player.sendSystemMessage(Component.literal("ENDLESS FIELDS — first test build"));
        return 1;
    }

    private int exit(ServerPlayer player) {
        ServerLevel target = player.getServer().overworld();
        player.teleportTo(target, target.getSharedSpawnPos().getX() + 0.5,
                target.getSharedSpawnPos().getY() + 1.0, target.getSharedSpawnPos().getZ() + 0.5,
                player.getYRot(), player.getXRot());
        return 1;
    }
}
