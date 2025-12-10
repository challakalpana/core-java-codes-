package com.stringhandling;


public class GCDemo {
    public static void main(String[] args) {
        GCDemo obj = new GCDemo();
        obj = null; // Eligible for GC

        // Suggest GC run
        System.gc();
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Garbage collector called and object deleted.");
    }
}

