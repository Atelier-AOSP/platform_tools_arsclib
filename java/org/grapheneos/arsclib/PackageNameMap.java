// SPDX-License-Identifier: MIT

package org.grapheneos.arsclib;

import java.util.Map;

/** Overlay target package renames, set once from the conversion command before processing. */
final class PackageNameMap {
    private static volatile Map<String, String> map = Map.of();

    private PackageNameMap() {}

    static void set(Map<String, String> newMap) {
        map = Map.copyOf(newMap);
    }

    static Map<String, String> get() {
        return map;
    }
}
