package com.lldlsmstorage;

// import java.nio.channels.FileChannel;

public class SSTable<T> {

    private BloomFilter bloomFilter = new BloomFilter();
    private SparseIndex sparseIndex = new SparseIndex();
    // private FileChannel file;

    public SSTable() {
        sparseIndex.addEntry("food1", 100);
        sparseIndex.addEntry("food2", 200);
    }

    public Boolean mightContain(String key) {

        int keyToInt = 0;
        for (char c: key.toCharArray()) {
            keyToInt += (int) c;
        }

        return this.bloomFilter.mightContain(keyToInt);
    }

    public T lookup(String key) {
        Integer blockOffset = sparseIndex.findOffset(key);
        System.out.println("Seek to block offset" + blockOffset);
        return scanBlockForKey(key, blockOffset);
    }

    private T scanBlockForKey(String key, Integer blockOffset) {
        System.out.println("Scanning block offset " + blockOffset + " for key " + key);
        return null;
    }
}
