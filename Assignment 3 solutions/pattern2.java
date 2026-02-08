// howllow rectangle
// *****
// *   *
// *   *
// *****
public class pattern2 {
    public static void main(String[] args) {
        for (int i = 1; i <= 4; i++) {
            int count = 1;
            for (int j = 1; j <= 5 ; j++) {
                if (i == 1 || i == 4) {
                    System.out.print("*");
                }
                else{
                    if (count == 1 || count==5) {
                        System.out.print("*");
                        count++;
                    }
                    else{
                        System.out.print(" ");
                        count++;
                    }
                }
                
            }
            System.out.println();
        }
    }
}
