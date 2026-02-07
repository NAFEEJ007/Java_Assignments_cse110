// question: Write a Python program that reads a line from the user and prints the first character of the given
// input.

// //Sample Input
// The quick brown fox jumps over the lazy dog 

// //Sample Output
// T

// //Sample Input
// Python is an interpreted language 

// //Sample Output
// P




import java.util.*;
public class task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Sir, please enter a sentence: ");
        String line = sc.nextLine();
        char firstCharacter = line.charAt(0);
        System.out.print("The first character is: "+firstCharacter);
    sc.close();    
    }
}
