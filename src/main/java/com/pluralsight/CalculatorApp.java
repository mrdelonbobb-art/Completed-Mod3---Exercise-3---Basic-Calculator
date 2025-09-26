package com.pluralsight;

import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {
        //creates scanner to answer user input
        Scanner myScanner= new Scanner(System.in);

        System.out.println("enter the first number");
        double firstNumber = myScanner.nextDouble();
        System.out.println("enter the second number");
        double secondNumber = myScanner.nextDouble();
// Ask user for operation
        System.out.println("Choose an operation: +, -, *, /");
        char operator = myScanner.next().charAt(0);

        double result;

        switch (operator) {
            case '+':
                result = firstNumber + secondNumber;
                System.out.println("Result: " + result);
                break;
            case '-':
                result = firstNumber - secondNumber;
                System.out.println("Result: " + result);
                break;
            case '*':
                result = firstNumber * secondNumber;
                System.out.println("Result: " + result);
                break;
            case '/':
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                    System.out.println("Result: " + result);
                } else {
                    System.out.println("Error: Division by zero is undefined.");
                }
                break;
        }

        // Close the scanner
        myScanner.close();


    }
}
