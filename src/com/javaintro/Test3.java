package com.javaintro;

import java.util.Scanner;

public class Test3 {

    static Scanner sc = new Scanner(System.in);

    // 1️⃣ No Arguments, No Return
    static void sayWelcome() {
        System.out.println("=== Welcome to Method Types Example ===");
    }

    // 2️⃣ Arguments, No Return
    static void displayAll(byte b, short s, int i, long l, float f, double d, char c, boolean bool, String name) {
        System.out.println("\n--- You Entered ---");
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + bool);
        System.out.println("String: " + name);
    }

    // 3️⃣ No Arguments, With Return
    static int getRandomNumber() {
        return 42; // Just returning a fixed number for example
    }

    // 4️⃣ Arguments, With Return
    static double sumOfNumbers(int a, double b) {
        return a + b;
    }

    public static void main(String[] args) {

        // Calling method type 1
        sayWelcome();

        // Taking input for all types
        System.out.print("Enter byte value: ");
        byte b = sc.nextByte();

        System.out.print("Enter short value: ");
        short s = sc.nextShort();

        System.out.print("Enter int value: ");
        int i = sc.nextInt();

        System.out.print("Enter long value: ");
        long l = sc.nextLong();

        System.out.print("Enter float value: ");
        float f = sc.nextFloat();

        System.out.print("Enter double value: ");
        double d = sc.nextDouble();

        System.out.print("Enter a single character: ");
        char c = sc.next().charAt(0);

        System.out.print("Enter boolean value (true/false): ");
        boolean bool = sc.nextBoolean();

        sc.nextLine(); // clear newline
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Calling method type 2
        displayAll(b, s, i, l, f, d, c, bool, name);

        // Calling method type 3
        getRandomNumber();
        System.out.println(getRandomNumber());


        // Calling method type 4
        double total = sumOfNumbers(i, d);
        System.out.println("Sum of int and double: " + total);

        sc.close();
    }
}
