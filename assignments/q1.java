/*Q1. Even or Odd
Write a Java program to accept an integer from the user and check whether the number is even or odd.*/


package assignments;

import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an integer");
        int n = sc.nextInt();

        if (n % 2 == 0) {
            System.out.println(n + " is even");
        } else {
            System.out.println(n + " is odd");
        }

        sc.close();
    }
}

    

