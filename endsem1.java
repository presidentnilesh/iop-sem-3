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

// import java.util.Scanner;

// public class endsem1 {
//     static String reverseWord(String str){
//         if(str.isEmpty()){
//             return str ;
//         }
//         else{
//             return reverseWord(str.substring(1)) + str.charAt(0);
//             }
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter the string you want to reverse : ");
//         String str = sc.nextLine();

//         System.out.println("the reverse of the given string is : " + reverseWord(str) );

//     }
// }

// Write a Java program that computes the sum of all elements in an integer array using a recursive method.

// class endsem1 {
//     static int arraySum(int[] arr, int index){
//         if(index== arr.length){ // base case
//             return 0 ;
//         }
//         else{
//             return arr[index] + arraySum(arr, index+1);
//         }
// }
// public static void main(String[] args){
//         int[] number = { 10, 20,30,40,50};
//         System.out.println("the sum of all the values of aray :" + arraySum(number, 0));
// }
// }

// Write a Java program that counts how many zeros appear in a positive integer using recursion.

// class endsem1 {
//     static int countZeros(int n) {
//         if (n == 0) {
//             return 1;
//         }
//         if (n < 10) {
//             return 0;
//         } else {
//             int count = (n % 10 == 0) ? 1 : 0;
//             return count + countZeros(n / 10);
//         }
//     }

//     public static void main(String[] args) {
//         System.out.println("the numer of zeros are :" + countZeros(40000));
//     }

// }

        //Write a Java program that prints the binary representation of a positive decimal integer using a recursive method.

// class endsem1 {
//     static void binary(int n){
//         if(n==0){
//             return ;
//         }
//         else {
//             binary(n/2);
//             System.out.println(n%2);
//         }
//     }

//     public static void main(String[] args){
//         System.out.println("the binary of 13 is :" );
//         binary(13);


//         System.out.println("The binary of 23 is :");
//         binary(23);
//     }
// }

        //Write a Java program that searches for a target value in a sorted integer array using recursive binary search and returns its index (or -1 if not found).

// class endsem1{
//     static int shortest(int[] arr ,int low ,int high , int target){
//         if(low>high){
//             return -1 ;
//         };
//         int mid = low + (high-low)/2;

//         if(arr[mid]== target){
//             return mid ;
//         }
//         else if (target < arr[mid]){
//             return shortest(arr, low, mid -1 , target );
//         }
//         else{
//             return shortest(arr, mid +1, high , target);
//         }
//     }
//     public static void main (String[] args){
//         int[] arr = {3, 8, 15, 23, 42, 56, 71};
//         System.out.println("the index of 1 is :" + shortest(arr, 0, arr.length -1, 71));
//         System.out.println("the index of 1 is :" + shortest(arr, 0, arr.length -1, 15));
//     }
// }

        // Write a Java program that finds and returns the largest element in an integer array using a recursive method.

// class endsem1 {
//     static int largestElem(int[] arr , int index){
//         if(index== arr.length -1){
//             return arr[index] ;
//         }
//         else {
//             int maxOfrest = largestElem(arr, index+1);
//             return Math.max(arr[index] , maxOfrest);
//         }
//     }

//     public static  void main (String[] args){
//         int[] arr = {4 ,79,31,56,43,9};
//         System.out.println("the larget number from the array is :" + largestElem(arr, 0));
//     }
// }


        // Write a Java program with a recursive boolean method isSorted() that checks whether an integer array is sorted in ascending order.

// class endsem1{
//     static boolean isShorted(int[] arr , int index){
//         if(index >= arr.length - 1){
//             return true ;
//         }
//         if( arr[index] > arr[index + 1]){
//             return false;
//         }
//         return isShorted(arr , index+1);
//     }
//     public static void main(String[] args){
//         int[]a = {2, 5, 8, 12, 19};
//         int[] b = {2, 9, 4, 12, 19};
//         System.out.println("Array is shorted ? " + isShorted(a, 0));
//         System.out.println("Array is shorted ? " + isShorted(b, 0));
//     }
// }


        // Write a Java program that counts how many times a target character appears in a given string using recursion.

class endsem1{
    static int count(String str , char target ){
        if(str.isEmpty()){
            return 0 ;
        }
        else {
            int match = (str.charAt(0)==target) ? 1 : 0 ;
            return match + count(str.substring(1), target);
        }
    }
    public static void main(String[] args){
        String str = "nilesh is my name" ;
        System.out.println(" the numner of n is : " + count(str, 'n'));
        System.out.println(" the numner of n is : " + count(str, 'm'));
    }
}