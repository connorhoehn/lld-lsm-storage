package com.lldlsmstorage;

import java.util.HashMap;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class Memtable <T> {

    @Getter
    private Map<String, T> store = new HashMap<String, T>();

    public void put(String key, T value) {
        this.store.put(key, value);
    }

    public T get(String key) {
        return this.store.get(key);
    }

    public boolean contains(String key) {
        return store.containsKey(key);
    }

}