// question2: Write the Java code of a program that reads two numbers from the user, and prints their sum,
// product, and difference.

// Sample Input:
// 30
// 2
// Sample Output:
// Sum = 32
// Product = 60
// Difference = 28

import java.util.*;
public class task1 {
    public static void main(String[] args) {
        Scanner sc1 = new Scanner(System.in);
        System.out.print("Sir, please enter the first number: ");
        int num1 = sc1.nextInt();
        Scanner sc2 = new Scanner(System.in);
        System.out.print("Sir, please enter the second number: ");
        int num2 = sc1.nextInt();
        int add = num1 + num2;
        int product = num1*num2;
        int subtract = num1 - num2;
        System.out.println("Sum = "+add);    
        System.out.println("Product = "+product);  
        System.out.println("Difference = "+subtract);          

    sc1.close();
    sc2.close();    
    }
}
