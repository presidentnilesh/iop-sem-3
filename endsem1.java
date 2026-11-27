// // Write a Java program that calculates the sum of all digits of a positive integer using a recursive method.

// import java.util.Scanner;

// public class endsem1 {

//     static int sumOfNumber(int n) {
//         if (n == 0) {
//             return 0;
//         } else {
//             return (n % 10) + (sumOfNumber(n / 10));
//         }
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         System.out.println("The sum of all number of 4564647 is :"+ sumOfNumber(n));
//     }
// }



    //Write a Java program that reverses a given string using a recursive method.

import java.util.Scanner;

public class endsem1 {
    static String reverseWord(String str){
        if(str.isEmpty()){
            return str ;
        }
        else{
            return reverseWord(str.substring(1)) + str.charAt(0);
            }
    }
}