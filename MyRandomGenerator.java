package com.mycompany.customprng;

public class MyRandomGenerator {

    private static long seed = System.currentTimeMillis();
    private static final long a = 1103515245;
    private static final long c = 12345;
    private static final long m = (1L << 31);

    private static long nextSeed() {
        seed = (a * seed + c) % m;
        return seed;
    }

    public static int rand() {
        return (int) nextSeed();
    }

    public static int rand(int min, int max) {
        return (int) (min + (nextSeed() % (max - min + 1)));
    }

    public static float randFloat() {
        return nextSeed() / (float) m;
    }

    public static double randDouble() {
        return nextSeed() / (double) m;
    }

    public static long randLong() {
        return nextSeed();
    }

    public static int randMixed() {
        long value = nextSeed();
        return (int) (value % 2000 - 1000);
    }
}
