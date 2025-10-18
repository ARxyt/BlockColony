package com.iicsadog.blocksblocks.core.manager.data;

import com.iicsadog.blocksblocks.BlocksBlocks;
import com.iicsadog.blocksblocks.api.manager.AbstractDataManager;
import com.iicsadog.blocksblocks.core.data.BlockmanData;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

public class BlockmanDataManager extends AbstractDataManager {
    private final Map<UUID, BlockmanData> blockmen = new HashMap<>();
    private final Map<UUID, UUID> colonyBlockmen = new HashMap<>();

    public BlockmanDataManager() {}

    private static BlockmanDataManager load(CompoundTag tag, HolderLookup.Provider provider) {
        BlockmanDataManager manager = new BlockmanDataManager();
        if (tag.contains("blockmen")) {
            CompoundTag blockmenTag = tag.getCompound("blockmen");
            for (String key : blockmenTag.getAllKeys()) {
                CompoundTag colonyTag = blockmenTag.getCompound(key);
                BlockmanData data = new BlockmanData();
                data.load(colonyTag);
                manager.blockmen.put(UUID.fromString(key), data);
            }
        }

        if (tag.contains("colony_block")) {
            CompoundTag colonyBlockmenTag = tag.getCompound("player_colonies");
            for (String key : colonyBlockmenTag.getAllKeys()) {
                manager.colonyBlockmen.put(UUID.fromString(key), colonyBlockmenTag.getUUID(key));
            }
        }
        return manager;
    }

    @Override
    protected Factory<? extends SavedData> getFactory() {
        return new Factory<>(BlockmanDataManager::new, BlockmanDataManager::load);
    }

    @Override
    protected ResourceLocation getManagerName() {
        return ResourceLocation.fromNamespaceAndPath(BlocksBlocks.MODID, "blockman");
    }

    @Override
    @NotNull
    public CompoundTag save(@NotNull CompoundTag tag, @NotNull HolderLookup.Provider provider) {
        CompoundTag blockmenTag = new CompoundTag();
        for (Map.Entry<UUID, BlockmanData> entry : blockmen.entrySet()) {
            CompoundTag colonyTag = entry.getValue().save(new CompoundTag());
            blockmenTag.put(entry.getKey().toString(), colonyTag);
        }
        tag.put("blockmen", blockmenTag);

        CompoundTag colonyBlockmenTag = new CompoundTag();
        for (Map.Entry<UUID, UUID> entry : colonyBlockmen.entrySet()) {
            blockmenTag.putUUID(entry.getKey().toString(), entry.getValue());
        }
        tag.put("colony_blockmen", colonyBlockmenTag);
        return tag;
    }
}
