
package com.nanu.traplibrary;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Blueprint {

    private final String id;
    private final String name;
    private final String category;
    private final String description;

    private final List<BlueprintLayer> layers =
        new ArrayList<>();

    public Blueprint(
        String id,
        String name,
        String category,
        String description
    ) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.category = Objects.requireNonNull(category);
        this.description = Objects.requireNonNull(description);
    }

    public void addLayer(BlueprintLayer layer) {
        Objects.requireNonNull(layer);

        for (BlueprintLayer existing : layers) {
            if (existing.getLayerNumber()
                    == layer.getLayerNumber()) {
                throw new IllegalArgumentException(
                    "Duplicate layer number"
                );
            }
        }

        layers.add(layer);
        layers.sort(
            (a, b) -> Integer.compare(
                a.getLayerNumber(),
                b.getLayerNumber()
            )
        );
    }

    public Map<String, Integer> getMaterials() {
        Map<String, Integer> materials =
            new LinkedHashMap<>();

        for (BlueprintLayer layer : layers) {
            for (BlueprintLayer.BlockEntry block
                    : layer.getBlocks()) {

                materials.merge(
                    block.blockId(),
                    1,
                    Integer::sum
                );
            }
        }

        return Collections.unmodifiableMap(materials);
    }

    public int getWidth() {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (BlueprintLayer layer : layers) {
            for (BlueprintLayer.BlockEntry block
                    : layer.getBlocks()) {
                min = Math.min(min, block.x());
                max = Math.max(max, block.x());
            }
        }

        return min == Integer.MAX_VALUE ? 0 : max - min + 1;
    }

    public int getDepth() {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (BlueprintLayer layer : layers) {
            for (BlueprintLayer.BlockEntry block
                    : layer.getBlocks()) {
                min = Math.min(min, block.z());
                max = Math.max(max, block.z());
            }
        }

        return min == Integer.MAX_VALUE ? 0 : max - min + 1;
    }

    public int getHeight() {
        return layers.isEmpty()
            ? 0
            : layers.get(layers.size() - 1).getLayerNumber();
    }

    public int getTotalBlocks() {
        return getMaterials().values()
            .stream()
            .mapToInt(Integer::intValue)
            .sum();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public List<BlueprintLayer> getLayers() {
        return Collections.unmodifiableList(layers);
    }
}
