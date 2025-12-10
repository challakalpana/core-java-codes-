package com.InterviewProgramms;

import java.util.ArrayList;
import java.util.Scanner;

public class UserRegistrationSystem {
    public static void main(String[] args) {
        ArrayList<String> users = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a username (or type 'exit' to quit): ");
            String username = sc.nextLine();

            if (username.equalsIgnoreCase("exit")) {
                System.out.println("Exiting... Thank you!");
                break;
            }

            boolean exists = false;
            for (String user : users) {
                if (user.equalsIgnoreCase(username)) {
                    exists = true;
                    break;
                }
            }

            if (exists) {
                System.out.println("Username already taken. Please choose a different one.\n");
            } else {
                users.add(username);
                System.out.println("Username registered successfully!\n");
            }
        }

        System.out.println("All registered users:");
        for (String user : users) {
            System.out.println("- " + user);
        }

        sc.close();
    }
}