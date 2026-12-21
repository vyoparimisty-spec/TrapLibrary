
package com.nanu.traplibrary;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BlueprintLibrary {

    private final Map<String, Blueprint> blueprints =
        new LinkedHashMap<>();

    public void add(Blueprint blueprint) {
        if (blueprint == null) {
            throw new IllegalArgumentException(
                "Blueprint cannot be null"
            );
        }

        if (blueprints.containsKey(blueprint.getId())) {
            throw new IllegalArgumentException(
                "Blueprint ID already exists: "
                + blueprint.getId()
            );
        }

        blueprints.put(blueprint.getId(), blueprint);
    }

    public Optional<Blueprint> findById(String id) {
        return Optional.ofNullable(blueprints.get(id));
    }

    public List<Blueprint> getAll() {
        return Collections.unmodifiableList(
            new ArrayList<>(blueprints.values())
        );
    }

    public List<Blueprint> search(String query) {
        String search = query.toLowerCase();

        List<Blueprint> results = new ArrayList<>();

        for (Blueprint blueprint : blueprints.values()) {
            if (blueprint.getName().toLowerCase().contains(search)
                || blueprint.getCategory().toLowerCase().contains(search)
                || blueprint.getDescription().toLowerCase().contains(search)) {

                results.add(blueprint);
            }
        }

        return results;
    }

    public List<Blueprint> getByCategory(String category) {
        List<Blueprint> results = new ArrayList<>();

        for (Blueprint blueprint : blueprints.values()) {
            if (blueprint.getCategory()
                    .equalsIgnoreCase(category)) {
                results.add(blueprint);
            }
        }

        return results;
    }

    public int size() {
        return blueprints.size();
    }

    public boolean isEmpty() {
        return blueprints.isEmpty();
    }
}
