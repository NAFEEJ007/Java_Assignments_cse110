import java.util.*;
public class task2 {
    public static void main(String[] args) {
        System.out.print("Sir, please enter your favourite car's name: ");
        Scanner sc1 = new Scanner(System.in);
        String car = sc1.next();
        System.out.print("Sir, please enter the number of times you want to print: ");
        Scanner sc2 = new Scanner(System.in);
        int times = sc2.nextInt();
        for (int i = 0; i < times; i++) {
            System.out.println(car);
        }
    sc1.close(); 
    sc2.close();   
    }
}
