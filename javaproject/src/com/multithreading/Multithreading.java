package com.multithreading;

class NumbersThread extends Thread {
    public void run() {
    	System.out.println("timer info called & name: "+Thread.currentThread().getName());
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);
          
        }
    }
}

class AlphabetsThread extends Thread {
    public void run() {
    	System.out.println("timer info called & name: "+Thread.currentThread().getName());
        for (char ch = 'A'; ch <= 'J'; ch++) {
            System.out.println("Alphabet: " + ch);
            
        }
    }
}

class SpecialCharThread extends Thread {
    public void run() {
    	System.out.println("timer info called & name: "+Thread.currentThread().getName());
        char[] symbols = {'!', '@', '#', '$', '%', '^', '&', '*', '(', ')'};
        for (char c : symbols) {
            System.out.println("Special Character: " + c);
          
        }
    }
}

public class Multithreading {
    public static void main(String[] args) {
        NumbersThread t1 = new NumbersThread();
        AlphabetsThread t2 = new AlphabetsThread();
        SpecialCharThread t3 = new SpecialCharThread();

        t1.start();
        t2.start();
        t3.start();
    }
}