package com.pluralsight;

import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {
        //creates scanner to answer user input
        Scanner myScanner = new Scanner(System.in);

        System.out.println("enter the first number");
        double firstNumber = myScanner.nextDouble();
        System.out.println("enter the second number");
        double secondNumber = myScanner.nextDouble();

        myScanner.nextLine(); //holds enter for line input
// Ask user for operation
        System.out.println("what do you want to do? : add, subtract, multiply , divide");

        String action = myScanner.nextLine();

        if (action.equals("add")) {
            System.out.println(firstNumber + secondNumber);
        } else if (action.equals("subtract")) {
            System.out.println(firstNumber - secondNumber);
        } else if (action.equals("multiply")) {
            System.out.println(firstNumber * secondNumber);
        } else if (action.equals("divide")) {
            System.out.println(firstNumber / secondNumber);        }
    }
}