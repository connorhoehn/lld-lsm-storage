package com.lldlsmstorage;

import java.util.List;
import java.util.Arrays;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class LSMStore<T> {
    private Memtable<T> memtable = new Memtable<>();

    private List<SSTable<T>> ssTables = Arrays.asList(new SSTable<T>());

    public Boolean put(String key, T value) {
        memtable.put(key, value);
        return true;
    }

    public T get(String key) {
        // Check mem table
        if (memtable.contains(key)) {
            System.out.println("Found in Memtable");
            return memtable.get(key);
        }

        for (SSTable<T> sst: ssTables) {

            if (!sst.mightContain(key)) {
                System.out.println("Not in sstable");
                continue;
            }
            
            T value = sst.lookup(key);

            return value;
        }

        return null;
    }
}
