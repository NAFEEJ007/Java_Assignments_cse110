//    *
//   **
//  ***
// ****





public class invertedHalfPyramid_rotatedBy180 {
    
    public static void main(String[] args) {
        int n = 4;
        for (int i = 1; i <=4; i++) {
            // loop for row
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
                // loop for space
            }
            for (int k = 1; k<=i; k++){
                System.out.print("*");
                // loop for star
            }
            System.out.println(" ");
            //next line
        } 
    }
}
