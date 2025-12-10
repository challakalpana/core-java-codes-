package com.fileio;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class Testfiledemo9caseStudy {

	    public static void main(String[] args) {
	        //String fileName = "C:\\kalpanajava\\abhi.txt";  // Input file
	        int lineCount = 0;
	        int wordCount = 0;
	        int charCount = 0;

	        try (BufferedReader br = new BufferedReader(new FileReader("C:\\kalpanajava\\abhi.txt"))) {
	            String line;

	            // Read file line by line
	            while ((line = br.readLine()) != null) {
	                lineCount++;  // Count lines
	                charCount += line.length();  // Count characters

	                // Split line into words (by spaces)
	                String[] words = line.trim().split("\\s+");
	                if (!line.trim().isEmpty()) {
	                    wordCount += words.length;  // Count words
	                }
	            }

	            // Print results
	            System.out.println("Total Lines: " + lineCount);
	            System.out.println("Total Words: " + wordCount);
	            System.out.println("Total Characters: " + charCount);

	        } catch (IOException e) {
	            System.out.println("Error reading file: " + e.getMessage());
	        }
	    }
	}