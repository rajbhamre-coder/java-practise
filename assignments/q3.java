package assignments;

import java.util.Scanner;


public class q3 {
    public static void main(String[] args) {
        Scanner sc= new  Scanner(System.in);
        
        System.out.println("enter your first number.");
        int a= sc.nextInt();

        System.out.println("enter second number");
        int b= sc.nextInt();

        if (a>b){
            System.out.println(a+ " is greater");

        } else if(b>a){
            System.out.println(b + "greater");

        } else{
            System.out.println("number are equal");

        }
    }

    
}
