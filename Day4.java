
import java.util.Scanner;

public class Day4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // // ================== QUESTION 1 (POWER OF TWO) =========================
        // int n = 512;
        // for (int i = 0; i < 32; i++) {
        //     double val = Math.pow(2, i);
        //     if (val == n) {
        //         System.out.println(val + "is a power of 2"); 
        //     }else {
        //         System.out.println(val + "is NOT a power of 2");
        //     }
        // }
        // // ================== QUESTION 1 (POWER OF TWO) =========================
        // // ==================== QUESTION 2 (Water Tank) ===================
        // System.out.print("Enter the total water capacity: ");
        // int C = sc.nextInt();
        // System.out.print("Enter water added in oDD hrs: ");
        // int A = sc.nextInt();
        // System.out.print("Enter water added in EvEn hrs: ");
        // int B = sc.nextInt();
        // int hrs = 0;
        // int totalCapacity = 0;
        // while(totalCapacity < C) {
        //     hrs++;
        //     if(hrs % 2 == 0)
        //         totalCapacity += B;
        //     else
        //         totalCapacity += A;
        // }
        // System.out.println("Min no. of hrs = " + hrs);
        // // ==================== QUESTION 2 (Water Tank) ===================
        // // ========== QUESTION 3  (Pattern rightAngledTriangle) ====================
        // int n = 5;
        // for (int i = 0; i < n; i++) {
        //     for (int j = 0; j <= i; j++) {
        //             System.out.print((j+1) + " ");
        //     }
        //     System.out.println();
        // }
        // // ========== QUESTION 3  (Pattern rightAngledTriangle) ====================
        // // ==================== QUESTION 4  (Pattern X) ====================
        // int n = 5;
        // for (int i = 0; i < n; i++) {
        //     for (int j = 0; j < n; j++) {
        //         if (i == j || (i + j) == (n - 1)) {
        //             System.out.print("* "); 
        //         }else {
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }
        // // ==================== QUESTION 4  (Pattern X) ====================
        // // ==================== QUESTION 5  (Happy Number) ====================
        // int n = 12;
        // while (n >= 10) {
        //     int dup = n;
        //     int total = 0;
        //     while (dup != 0) {
        //         int r = dup % 10;
        //         total += (int) Math.pow(r, 2);
        //         dup /= 10;
        //     }
        //     n = total;
        // }
        // if (n == 1) {
        //     System.out.println("Happy");
        // } else {
        //     System.out.println("NOT Happy");
        // }
        // // ==================== QUESTION 5  (Happy Number) ====================
        // // ==================== QUESTION 6  (FizzBuzz LeetCode ) ====================
        // // // ==================== QUESTIONS  ====================
        // // int age = 78;
        // // if(age >= 18 && age < 60) {
        //     //     System.out.println("Adult");
        //     // }
        //     // else if(age >= 60){
        //         //     System.out.println("Senior Citizen");
        //         // }
        //         // else {
        //             //     System.out.println("Minor");
        //             // }
        //             int marks = 49;
        // if(marks >= 90 && marks <= 100)
        //     System.out.println("Grade A");
        // else if(marks > 80 && marks < 90)
        //     System.out.println("Grade B");
        // else if(marks > 70 && marks < 80)
        //     System.out.println("Grade C");
        // else 
        //     System.out.println("Grade Fail");
        // // // ==================== QUESTIONS  ====================
        // // // ==================== QUESTION (Two Sum) (BRUTE FORCE) ====================
        // int[] arr = {2, 7, 11, 15};
        // int target = 180;
        // boolean flag = false;
        // int a = 0;
        // int b = 0;
        // for (int i = 0; i < arr.length; i++) {
        //     for (int j = i+1; j < arr.length; j++) {
        //         if (arr[i] + arr[j] == target) 
        //         {
        //             a = i;
        //             b = j;
        //             flag = true;
        //             break;
        //         } 
        //     }
        // }
        // System.out.println(flag ? "Target Found at indexes = (" + a + ", " + b + ")" : "Target NOT found");
        // // // ==================== QUESTION (Two Sum) ====================
        // // // ==================== QUESTION (Two Sum) (HASHMAP) ====================
        // int[] arr = {2, 7, 11, 15};
        // int target = 9;
        // HashMap<Integer, Integer> hashMap = new HashMap<>();
        // for (int i = 0; i < arr.length; i++) {
        //     int diff = target - arr[i];
        //     if (hashMap.containsKey(diff)) {
        //         System.out.println("Target found by adding indexes = (" + i + ", " + (hashMap.get(diff)) + ")");
        //     }
        //     hashMap.put(arr[i], i);
        // // // ==================== QUESTION (Two Sum) (HASHMAP) ====================
        
    }
}
