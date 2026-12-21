
package com.nanu.traplibrary;

public final class TrapBlueprintManager {

    private static final BlueprintLibrary LIBRARY =
        TrapBlueprints.createLibrary();

    private TrapBlueprintManager() {
    }

    public static BlueprintLibrary getLibrary() {
        return LIBRARY;
    }

    public static Blueprint find(String id) {
        return LIBRARY.findById(id).orElse(null);
    }

    public static int getBlueprintCount() {
        return LIBRARY.size();
    }
}
