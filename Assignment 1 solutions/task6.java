// question: A sailor has a boat known as Téssares Boat, which has four corners. The boat is capable of
// carrying goods of any weight as long as there is equal distribution of loads on each corner of the
// boat- the center area has been occupied by the engine. The sailor needs your help to know the
// maximum amount of weight he can carry in each shipment.
// Write a Python program that reads the total weight of the shipment and prints the maximum load
// (or weight) the boat can take from the given shipment. We can assume that the weight of each
// good is exactly 1 unit, therefore, the weight of 5 units means there are 5 (loose) items in the
// shipment



// Sample Input
// 9
// Sample output
// 8


// Sample Input
// 23
// Sample output
// 20




import java.util.*;
public class task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Sir, please enter your desired weight: ");
        int userWeight = sc.nextInt();
        int remainder = userWeight % 4;
        int resultWeight = userWeight - remainder;
        System.out.println("Overall weight allowed: "+resultWeight);
    
    sc.close();    
    }
}
