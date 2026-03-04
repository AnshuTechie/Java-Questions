// Print all prime numbers between 1 to 50

// Check if a number is prime or not

package org.example;

import java.util.Scanner;

public class prime_Numb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int count = 0;

        if (num == 0) {
            System.out.println("It's not prime number ");
        } else {

            for (int i = 2; i <= num; i++) {
                if (num % i == 0) {
                    count++;
                }
            }
            if (count > 1)
                System.out.println("It's not prime number ");
            else
                System.out.println(num + " is prime number");
        }
    }
}

/*
Time complexity : O(n)
Space Complexity : O(n)
 */