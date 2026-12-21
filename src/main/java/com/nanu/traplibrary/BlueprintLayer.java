
package com.nanu.traplibrary;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class BlueprintLayer {

    public record BlockEntry(
        int x,
        int z,
        String blockId
    ) {
        public BlockEntry {
            Objects.requireNonNull(blockId);

            if (blockId.isBlank()) {
                throw new IllegalArgumentException(
                    "Block ID cannot be empty"
                );
            }
        }
    }

    private final int layerNumber;
    private final String layerName;
    private final List<BlockEntry> blocks;

    public BlueprintLayer(
        int layerNumber,
        String layerName
    ) {
        if (layerNumber < 1) {
            throw new IllegalArgumentException(
                "Layer number must start at 1"
            );
        }

        this.layerNumber = layerNumber;
        this.layerName = Objects.requireNonNull(layerName);
        this.blocks = new ArrayList<>();
    }

    public void addBlock(
        int x,
        int z,
        String blockId
    ) {
        blocks.add(
            new BlockEntry(x, z, blockId)
        );
    }

    public int getLayerNumber() {
        return layerNumber;
    }

    public String getLayerName() {
        return layerName;
    }

    public List<BlockEntry> getBlocks() {
        return Collections.unmodifiableList(blocks);
    }

    public int getBlockCount() {
        return blocks.size();
    }
}
