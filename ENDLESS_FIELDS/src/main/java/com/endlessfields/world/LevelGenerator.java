package com.endlessfields.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class LevelGenerator {
    private static final int GROUND_Y = 4;
    private static final int WHEAT_Y = 5;
    private static final BlockState AIR = Blocks.AIR.defaultBlockState();
    private static final BlockState RED = Blocks.RED_CONCRETE.defaultBlockState();
    private static final BlockState WHITE = Blocks.WHITE_CONCRETE.defaultBlockState();
    private static final BlockState IRON = Blocks.IRON_BARS.defaultBlockState();
    private static final BlockState CHAIN = Blocks.CHAIN.defaultBlockState();

    public static void generateChunk(ServerLevel level, ChunkAccess chunk) {
        ChunkPos cp = chunk.getPos();
        int minX = cp.getMinBlockX();
        int minZ = cp.getMinBlockZ();
        RandomSource random = RandomSource.create((((long) cp.x) << 32) ^ (cp.z & 0xffffffffL) ^ 0x5EEDBEEFL);

        for (int x = minX; x < minX + 16; x++) {
            for (int z = minZ; z < minZ + 16; z++) {
                if (insideBarn(x, z) || nearPylon(x, z)) continue;
                if (random.nextFloat() < 0.94F) {
                    level.setBlock(new BlockPos(x, GROUND_Y, z), Blocks.FARMLAND.defaultBlockState(), 2);
                    level.setBlock(new BlockPos(x, WHEAT_Y, z), Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 7), 2);
                }
            }
        }

        buildBarn(level, minX, minZ);
        buildPowerLines(level, minX, minZ);
    }

    private static boolean insideBarn(int x, int z) {
        return x >= 188 && x <= 212 && z >= -9 && z <= 9;
    }

    private static boolean nearPylon(int x, int z) {
        if (Math.abs(z - 55) > 5) return false;
        for (int px = 80; px <= 272; px += 64) if (Math.abs(x - px) <= 5) return true;
        return false;
    }

    private static void buildBarn(ServerLevel level, int minX, int minZ) {
        int bx1 = Math.max(minX, 188), bx2 = Math.min(minX + 15, 212);
        int bz1 = Math.max(minZ, -9), bz2 = Math.min(minZ + 15, 9);
        if (bx1 > bx2 || bz1 > bz2) return;
        for (int x = bx1; x <= bx2; x++) {
            for (int z = bz1; z <= bz2; z++) {
                for (int y = GROUND_Y + 1; y <= 12; y++) {
                    boolean outer = x == 188 || x == 212 || z == -9 || z == 9;
                    boolean wall = outer && y <= 10;
                    boolean trim = (y == 5 || y == 10) && outer;
                    boolean roof = y == 11 || (y == 12 && x >= 198 && x <= 202);
                    BlockState state = AIR;
                    if (wall) state = RED;
                    if (trim) state = WHITE;
                    if (roof) state = RED;
                    // Wide front opening; interior remains empty.
                    if (z == -9 && x >= 198 && x <= 202 && y >= 5 && y <= 8) state = AIR;
                    // White corner/door-frame accents.
                    if ((x == 188 || x == 212) && (z == -9 || z == 9) && y >= 5 && y <= 10) state = WHITE;
                    level.setBlock(new BlockPos(x, y, z), state, 2);
                }
            }
        }
        // Clear the barn floor and interior so no wheat remains inside.
        for (int x = 189; x < 212; x++) for (int z = -8; z < 9; z++) {
            level.setBlock(new BlockPos(x, WHEAT_Y, z), AIR, 2);
        }
        // A simple white lintel above the entrance.
        for (int x = 198; x <= 202; x++) level.setBlock(new BlockPos(x, 9, -9), WHITE, 2);
    }

    private static void buildPowerLines(ServerLevel level, int minX, int minZ) {
        // Do not touch chunks outside the narrow strip occupied by the pylons and cables.
        if (minZ > 62 || minZ + 15 < 48) return;
        // Four tall, repeated lattice pylons on the right-hand side of the player's view.
        for (int px = 80; px <= 272; px += 64) {
            if (px < minX - 6 || px > minX + 21) continue;
            int pz = 55;
            for (int y = 5; y <= 29; y++) {
                for (int dz : new int[]{-4, 4}) {
                    level.setBlock(new BlockPos(px - 4, y, pz + dz), IRON, 2);
                    level.setBlock(new BlockPos(px + 4, y, pz + dz), IRON, 2);
                }
                if (y % 3 == 0) {
                    for (int dx = -4; dx <= 4; dx++) {
                        level.setBlock(new BlockPos(px + dx, y, pz - 4), IRON, 2);
                        level.setBlock(new BlockPos(px + dx, y, pz + 4), IRON, 2);
                    }
                }
            }
            for (int dx = -7; dx <= 7; dx++) {
                level.setBlock(new BlockPos(px + dx, 22, pz - 7), IRON, 2);
                level.setBlock(new BlockPos(px + dx, 22, pz + 7), IRON, 2);
            }
            level.setBlock(new BlockPos(px, 30, pz), Blocks.LIGHTNING_ROD.defaultBlockState(), 2);
        }
        // Three taut, dark cable runs between the towers; each segment is generated with its chunk.
        int cableStart = Math.max(minX, 80), cableEnd = Math.min(minX + 15, 272);
        for (int x = cableStart; x <= cableEnd; x++) {
            if ((x - 80) % 64 == 0) continue;
            for (int z : new int[]{48, 55, 62}) level.setBlock(new BlockPos(x, 24, z), CHAIN, 2);
        }
    }

    private LevelGenerator() {}
}
