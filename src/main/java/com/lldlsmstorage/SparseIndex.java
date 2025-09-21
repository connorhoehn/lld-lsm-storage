package com.lldlsmstorage;

import java.util.Map;
import java.util.TreeMap;

public class SparseIndex {
    private TreeMap<String, Integer> index = new TreeMap<>();

    public void addEntry(String key, Integer value) {
        index.put(key, value);
    }

    public Integer findOffset(String key) {
        Map.Entry<String, Integer> floor = index.floorEntry(key);
        return floor != null ? floor.getValue() : 0;
    }
}
