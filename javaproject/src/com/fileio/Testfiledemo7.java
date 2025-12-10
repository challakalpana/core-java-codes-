package com.fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Testfiledemo7 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		FileWriter fw=new FileWriter("C:\\kalpanajava\\kammu.txt");
		BufferedWriter bw= new BufferedWriter(fw);
		bw.write(97);
		//bw.write();
		bw.write(112);
		bw.write(34);
		bw.write('a');
		bw.write('b');
		bw.write('c');
		bw.write('d');
		
		bw.flush();
		bw.close();
		fw.close();
	}

}
