package com.lldlsmstorage;


public class Main {
    public static void main(String[] args) {

        LSMStore<String> lsmStore = new LSMStore<String>();
        lsmStore.put("food1", "apple");

        System.out.println(lsmStore.get("food1"));
        System.out.println(lsmStore.get("food2"));
    }
}