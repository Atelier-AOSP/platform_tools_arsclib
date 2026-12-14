package org.grapheneos.arsclib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConversionCommand {
    String aapt2Path;
    String unpackedOsImageDir;

    List<ApkConverter.SyntheticOverlaySpec> syntheticOverlays = new ArrayList<>();

    // Overlay target package renames, e.g. from a stock Google package to its AOSP variant
    Map<String, String> packageNameMap = new HashMap<>();

    Filters pkgExclusionFilters;
    Filters exclusionFilters = new Filters();
    Filters inclusionFilters = new Filters();
    String outDir;
    String outModuleListPath;
}
