package com.InterviewProgramms;

public class Garbagecollector {

	public static void main(String[] args) {
		Garbagecollector obj1 = new Garbagecollector();
		Garbagecollector obj2 = new Garbagecollector();

        obj1 = null;   // obj1 eligible for GC
        obj2 = null;   // obj2 also eligible for GC
        
        System.gc();   // GC కు request (compulsory కాదు)
    }

    @Override
    protected void finalize() {
        System.out.println("Object removed by Garbage Collector");
   }
}
	