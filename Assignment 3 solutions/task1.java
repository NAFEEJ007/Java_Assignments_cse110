// Write the python programs, which prints the following sequences of values in loops:
// a) 24, 18, 12, 6, 0, -6
// b) -10, -5, 0, 5, 10, 15, 20
// c) 18, 27, 36, 45, 54, 63
// d) 18, -27, 36, -45, 54, -63

//a
public class task1 {

    public static void main(String[] args) {
        System.out.print("a) ");
        for(int i = 24; i >= -6; i = i-6){
            if (i == -6) {
                System.out.println(i);
            }
            else{
                System.out.print(i+", ");
            }
        }

        //b
        int j = -2;
        System.out.print("b) ");
        while (j <= 4) {
            if (j == 4 ) {
                System.out.println(5*j);
            }
            else{
                System.out.print(5*j+", ");
            }
            j = j+1;
        }

        // d
        int  count = 0;
        int k = 2;
        System.out.print("c) ");
        while (k <= 7) {
            if (k == 7) {
                if (count % 2 != 0) {
                    System.out.print(-9*k);
                }
                else{
                    System.out.print(9*k);
                }   
            }
            else{
                if (count % 2 != 0) {
                    System.out.print(-9*k+", ");
                }
                else{
                    System.out.print(9*k+", ");
                } 
            }
        k = k+1;    
        count = count+1;
        }
        
    }
}
