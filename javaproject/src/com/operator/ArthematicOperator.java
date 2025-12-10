package com.operator;
import java.util.Scanner;

public class ArthematicOperator {
    // Static method for calculation
    public static double calculateStatic(double num1, double num2, char operator) {
        switch (operator) {
            case '+':
                return num1 + num2;
            case '-':
                return num1 - num2;
            case '*':
                return num1 * num2;
            case '/':
                if (num2 != 0) {
                    return num1 / num2;
                } else {
                    System.out.println("Error: Division by zero");
                    return 0;
                }
            case '%':
                if (num2 != 0) {
                    return num1 % num2;
                } else {
                    System.out.println("Error: Modulus by zero");
                    return 0;
                }
            default:
                System.out.println("Invalid operator");
                return 0;
        }
    }

    // Instance method for calculation
    public double calculateInstance(double num1, double num2, char operator) {
        return calculateStatic(num1, num2, operator);
    }

    // Method to display the result
    public void display(double num1, double num2, char operator, double result) {
        System.out.println(num1 + " " + operator + " " + num2 + " = " + result);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArthematicOperator cal = new ArthematicOperator();

        System.out.println("Enter the first number:");
        double num1 = scanner.nextDouble();
        System.out.println("Enter the second number:");
        double num2 = scanner.nextDouble();
        System.out.println("Enter the operator (+, -, *, /, %):");
        char operator = scanner.next().charAt(0);

        double resultStatic = calculateStatic(num1, num2, operator);
        cal.display(num1, num2, operator, resultStatic);

        double resultInstance = cal.calculateInstance(num1, num2, operator);
        cal.display(num1, num2, operator, resultInstance);
    }
 }


