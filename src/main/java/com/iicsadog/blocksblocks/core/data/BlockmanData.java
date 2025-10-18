package com.iicsadog.blocksblocks.core.data;

import com.iicsadog.blocksblocks.api.data.IData;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;

public class BlockmanData implements IData<BlockmanData> {

    private UUID id;
    private String name;
    private final Set<String> rejectedBlocks = new HashSet<>();
    private final Set<String> acceptedBlocks = new HashSet<>();


    public BlockmanData load(final CompoundTag tag) {
        BlockmanData data = new BlockmanData();
        data.id = tag.getUUID("id");
        data.name = tag.getString("name");
        data.rejectedBlocks.clear();
        ListTag rejectedBlocksList = tag.getList("rejectedBlocks", Tag.TAG_STRING);
        rejectedBlocksList.forEach(element -> {
            if (element instanceof StringTag) {
                this.rejectedBlocks.add(element.getAsString());
            }
        });
        data.acceptedBlocks.clear();
        ListTag acceptedBlocksList = tag.getList("acceptedBlocks", Tag.TAG_STRING);
        acceptedBlocksList.forEach(element -> {
            if (element instanceof StringTag) {
                this.acceptedBlocks.add(element.getAsString());
            }
        });
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        tag.putUUID("id", this.id);
        tag.putString("name", this.name);
        ListTag rejectedBlocks = new ListTag();
        this.rejectedBlocks.forEach(block -> rejectedBlocks.add(StringTag.valueOf(block)));
        ListTag acceptedBlocks = new ListTag();
        this.acceptedBlocks.forEach(block -> acceptedBlocks.add(StringTag.valueOf(block)));
        tag.put("rejected_blocks", rejectedBlocks);
        tag.put("accepted_blocks", acceptedBlocks);
        return null;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<String> getRejectedBlocks() {
        return rejectedBlocks;
    }

    public Set<String> getAcceptedBlocks() {
        return acceptedBlocks;
    }
}
