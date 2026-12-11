package assignments;

import java.util.Scanner;

// Q4 class
class Q4 {
    void voting() {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter person age>?");
        int age= sc.nextInt();

        if(age>=18){
            System.out.println("youre eligible");

        }else {
            System.out.println("youre not aligible");
        }
    }
}

// Q5 class
class Q5 {
    void rectangle() {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter yout length");
        int l= sc.nextInt();
        System.out.println("enter yout breadth");
        int b= sc.nextInt();
        int area= l*b;

        System.out.println("aread will be"+ area);
       if (area > 100) {
            System.out.println("Area is greater than 100");
        } else {
            System.out.println("Area is not greater than 100");
        }
    }
}

// Q6 class
class Q6 {
    void divisibility() { 
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter you nummber");

        int num=sc.nextInt();
        boolean check=(num%5==0&&num%11==0);
        if(check){
            System.out.println("number is divisible");
        }else {
            System.out.println("not divisible");
        }
        
    }
}

// MAIN CLASS — write at the bottom
public class q4to6 {

    public static void main(String[] args) {

        Q4 obj1 = new Q4();
        Q5 obj2 = new Q5();
        Q6 obj3 = new Q6();

        obj1.voting();
        obj2.rectangle();
        obj3.divisibility();
    }
}