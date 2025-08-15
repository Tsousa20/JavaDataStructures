package org.example;

public class RecursionJava {
    public static void main(String[] args) {
        System.out.println("Factorial: " + factorial(7));
        System.out.println("Power: " + power(2, 8));
    }

    private static int factorial(int num) {
        if(num < 1) return 1; // base case

        return num * factorial(num - 1); // recursive case
    }

    private static int power(int base, int exp) {
        if (exp < 1) return 1; // base case

        return base * power(base, exp - 1); // recursive case
    }
}
