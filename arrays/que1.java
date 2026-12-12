/*1. Java Program to Add Elements in an Array.
Input:  Array: [ 1 , 2 , 3 , 4 , 5 , 6 , 7 , 8 , 9 , 10 ]
      Element: 50

Output: Array: [ 1 , 2 , 3 , 4 , 5 , 6 , 7 , 8 , 9 , 10 , 50 ]
 */

class que1 {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int len = numbers.length;

        int[] newnumbers = new int[len + 1];
        for (int i = 0; i < len; i++) {
            newnumbers[i] = numbers[i];
        }
        newnumbers[len] = 50;

        for (int num : newnumbers) {
            System.out.print(num+ " ");
        }
    }
}