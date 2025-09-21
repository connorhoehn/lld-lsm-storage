package com.lldlsmstorage;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class BloomFilter {

    static int SIZE = 100;

    private boolean[] data = new boolean[SIZE];

    public BloomFilter() {
        for (int i = 0; i < SIZE; i++) {
            this.data[i] = false;
        }
    }

    public Integer hashOne(Integer value) {
        return value % SIZE;
    }

    public Integer hashTwo(Integer value) {
        return value * 10 % SIZE;
    }

    public void put(Integer key) {
        Integer hashOne = this.hashOne(key);
        Integer hashTwo = this.hashTwo(key);

        this.data[hashOne] = true;
        this.data[hashTwo] = true;
    }

    public boolean mightContain(Integer key) {

        if (this.data[this.hashOne(key)] && this.data[this.hashTwo(key)]) {
            return true;
        }

        return false;
    }
}
