
package assignments;

import java.util.Scanner;

// Q7
class Q7 {
    void question7(Scanner sc) {

 System.out.println("Enter three numbers:");
int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();

System.out.println("Numbers are: " + a + " " + b + " " + c);
if (a>=b && a>=c){
    System.out.println(a+"number is greatest among all");
} else if(b>=a && b>=c){
    System.out.println(b+"number is greatest");
}else{
    System.out.println(c+"number is greatest");
}

    }
}

// Q8(grades according to marks)
class Q8 {
    void question8(Scanner sc) {
    System.out.println("enter your marks");
    int marks = sc.nextInt();
    if (marks>=90&& marks<=100){
        System.out.println("Grade A");
    }else if (marks>=50&&marks<=90){
        System.out.println("Grade B");
    }else{
        System.out.println("FAIL H LAUNDA");
    }
        // Write Q8 code here

    }
}

// Q9(simple calculator)
class Q9 {
    void question9(Scanner sc) {

        // Write Q9 code here

    }
}

// Q10
class Q10 {
    void question10(Scanner sc) {

        // Write Q10 code here

    }
}

// Q11
class Q11 {
    void question11(Scanner sc) {

        // Write Q11 code here

    }
}

// Main class
public class q7to11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Q7 obj1 = new Q7();
        Q8 obj2 = new Q8();
        Q9 obj3 = new Q9();
        Q10 obj4 = new Q10();
        Q11 obj5 = new Q11();

        obj1.question7(sc);
        obj2.question8(sc);
        obj3.question9(sc);
        obj4.question10(sc);
        obj5.question11(sc);

        sc.close();
    }
}
