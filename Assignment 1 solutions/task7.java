// question: Write a Python program that reads 3 integers A, B, and C respectively, and then reads a floating
// point number D. After reading, the program should print the result (as int) using the given
// formula below

// Formula:
// 𝐴^𝐶 + 𝐵 * 𝐴 − 𝐷/3


// Sample Input
// 2
// 6
// 8
// 1.3

// Sample Output
//267


// Sample Input
// 88
// 22
// 1
// 3.3

// Sample Output
//2022



import java.util.*;
public class task7 {
    public static void main(String[] args) {
        System.out.print("Sir, please enter the first Integer, A: ");
        Scanner sc1 = new Scanner(System.in);
        int A = sc1.nextInt();

        System.out.print("Sir, please enter the Second Integer, B: ");
        Scanner sc2 = new Scanner(System.in);
        int B = sc2.nextInt();

        System.out.print("Sir, please enter the Third Integer, C: ");
        Scanner sc3 = new Scanner(System.in);
        int C = sc3.nextInt();

        System.out.print("Sir, please enter a decimal number now, D: ");
        Scanner sc4 = new Scanner(System.in);
        double D = sc4.nextDouble(); 
        
        double result = Math.pow(A, C) + B*A - D/3;
        int finalResult = (int)result;
        System.out.println("The result is = "+finalResult);
        
        sc1.close();    
        sc2.close();
        sc3.close();
        sc4.close();

    }
}
