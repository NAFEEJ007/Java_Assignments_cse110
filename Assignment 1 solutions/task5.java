// question
// Write a Python program that reads two integers M and N respectively and finds the value of M^N (or) and prints the value as shown in the example
// 


// Sample Input
// 2
// 3

// Sample Output
// 10^3: 1000

import java.util.*;
public class task5 {
    public static void main(String[] args) {
    System.out.print("Sir,please enter the first number: ");    
    Scanner sc1 = new Scanner(System.in);
    int num1 = sc1.nextInt();

    System.out.print("Sir,please enter the Second number: ");    
    Scanner sc2 = new Scanner(System.in);
    int num2 = sc2.nextInt();    
    double result = Math.pow(num1, num2);
    int finalResult = (int)result;
    System.out.println(num1 + "^"+num2+": "+finalResult); 

    sc1.close();     
    sc2.close();       
    }
    



}
