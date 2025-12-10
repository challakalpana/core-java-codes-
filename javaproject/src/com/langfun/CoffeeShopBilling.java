package com.langfun;

import java.util.Scanner;

public class CoffeeShopBilling {
    private String customerName;
    private String customerNumber;
    private String coffeeName;
    private double price;
    private int quantity;

    public void customerDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Customer Name: ");
        customerName = sc.nextLine();
        System.out.print("Enter Customer Number: ");
        customerNumber = sc.nextLine();
    }

    public void coffeeDetails() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Coffee Name: ");
        coffeeName = scanner.nextLine();
        System.out.print("Enter Price per Coffee: ");
        price = scanner.nextDouble();
        System.out.print("Enter Quantity: ");
        quantity = scanner.nextInt();
    }
    
    public double calculateBill() {
        return price * quantity;
    }

    public void printBill() {
        double totalBill = calculateBill();
        System.out.println("***************Bill Details**************");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Customer Number: " + customerNumber);
        System.out.println("Coffee Name: " + coffeeName);
        System.out.println("Price per Coffee: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: " + totalBill);
    }

    public static void main(String[] args) {
        CoffeeShopBilling coffeeShopBilling = new CoffeeShopBilling();
        coffeeShopBilling.customerDetails();
        coffeeShopBilling.coffeeDetails();
        coffeeShopBilling.printBill();
    }
}
