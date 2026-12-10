//to check is number positive,negative,nd zero//

package assignments;

import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter your number");
        int n= sc.nextInt();
        if (n>0){
            System.out.println(n+"number is positive");
        } else if(n<0){
            System.out.println(n+"is negative");
        }else {
            System.out.println("number is zero");
        }
    }

    
}
