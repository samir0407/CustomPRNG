package com.mycompany.customprng;

public class MainClass {
    public static void main(String[] args) {

        System.out.println("Custom Random Integer     : " + MyRandomGenerator.rand());
        System.out.println("Random Integer (1–50)     : " + MyRandomGenerator.rand(1, 50));
        System.out.println("Custom Random Float       : " + MyRandomGenerator.randFloat());
        System.out.println("Custom Random Double      : " + MyRandomGenerator.randDouble());
        System.out.println("Custom Random Long        : " + MyRandomGenerator.randLong());
        System.out.println("Random Mixed (-1000–1000) : " + MyRandomGenerator.randMixed());
    }
}
