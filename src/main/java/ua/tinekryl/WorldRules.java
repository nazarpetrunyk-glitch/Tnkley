package ua.tinekryl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;

/** Висиджування яйця над багаттям (1 хв) і видалення елітр з гри. */
public final class WorldRules {
    private static final int HATCH_TICKS = 1 * 60 * 20;
    private static final int CHECK_INTERVAL = 20;
    private static final int CHUNK_RADIUS = 4;

    /** Прогрес висиджування. Скидається при перезапуску сервера. */
    private static final Map<String, Integer> PROGRESS = new HashMap<>();

    private WorldRules() {}

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % CHECK_INTERVAL != 0) {
                return;
            }
            Set<String> seen = new HashSet<>();
            for (ServerLevel level : server.getAllLevels()) {
                tickEggs(level, seen);
            }
            PROGRESS.keySet().retainAll(seen);

            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                removeElytra(player);
            }
        });
    }

    private static void tickEggs(ServerLevel level, Set<String> seen) {
        Set<Long> visitedChunks = new HashSet<>();
        for (ServerPlayer player : level.players()) {
            int pcx = player.blockPosition().getX() >> 4;
            int pcz = player.blockPosition().getZ() >> 4;
            for (int cx = pcx - CHUNK_RADIUS; cx <= pcx + CHUNK_RADIUS; cx++) {
                for (int cz = pcz - CHUNK_RADIUS; cz <= pcz + CHUNK_RADIUS; cz++) {
                    long key = (((long) cx) << 32) ^ (cz & 0xFFFFFFFFL);
                    if (!visitedChunks.add(key)) {
                        continue;
                    }
                    LevelChunk chunk = level.getChunkSource().getChunkNow(cx, cz);
                    if (chunk == null) {
                        continue;
                    }
                    List<BlockEntity> entities = new ArrayList<>(chunk.getBlockEntities().values());
                    for (BlockEntity be : entities) {
                        if (be instanceof CampfireBlockEntity) {
                            checkCampfire(level, be.getBlockPos(), seen);
                        }
                    }
                }
            }
        }
    }

    private static void checkCampfire(ServerLevel level, BlockPos pos, Set<String> seen) {
        var fire = level.getBlockState(pos);
        BlockPos eggPos = pos.above();
        if (!fire.hasProperty(CampfireBlock.LIT) || !fire.getValue(CampfireBlock.LIT)
                || !level.getBlockState(eggPos).is(Blocks.DRAGON_EGG)) {
            return;
        }
        String id = level.dimension().identifier() + "@" + pos.asLong();
        seen.add(id);
        int progress = PROGRESS.merge(id, CHECK_INTERVAL, Integer::sum);

        level.sendParticles(ParticleTypes.SMOKE, eggPos.getX() + 0.5, eggPos.getY() + 1.0,
                eggPos.getZ() + 0.5, 2, 0.2, 0.1, 0.2, 0.01);

        if (progress >= HATCH_TICKS) {
            PROGRESS.remove(id);
            seen.remove(id);
            hatch(level, eggPos);
        }
    }

    private static void hatch(ServerLevel level, BlockPos eggPos) {
        level.removeBlock(eggPos, false);
        TinekrylEntity baby = TinekrylMod.TINEKRYL.create(level, EntitySpawnReason.TRIGGERED);
        if (baby != null) {
            baby.setPos(eggPos.getX() + 0.5, eggPos.getY(), eggPos.getZ() + 0.5);
            baby.setAge(-TinekrylEntity.GROW_TICKS);
            level.addFreshEntity(baby);
        }
        level.playSound(null, eggPos, SoundEvents.TURTLE_EGG_HATCH, SoundSource.BLOCKS, 1.0F, 0.8F);
        level.sendParticles(ParticleTypes.POOF, eggPos.getX() + 0.5, eggPos.getY() + 0.5,
                eggPos.getZ() + 0.5, 20, 0.3, 0.3, 0.3, 0.05);
    }

    private static void removeElytra(ServerPlayer player) {
        Inventory inv = player.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) {
            if (inv.getItem(i).is(Items.ELYTRA)) {
                inv.setItem(i, ItemStack.EMPTY);
            }
        }
    }
}
