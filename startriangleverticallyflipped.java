package patterns;

import java.util.Scanner;

public class startriangleverticallyflipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= n; j++) {
//                if (i + j > n) System.out.print("* ");
//                else System.out.print("  ");
//            }
//            System.out.println();
//        }

        /*modular code*/
        for (int i = 1; i <= n; i++) {
            for(int j = 1; j <= n-i; j++){//spaces
                System.out.print("# ");
            }
            for (int j = 1; j <= i; j++) {//stars
                System.out.print(j+ " ");
            }
            System.out.println();
        }
    }
}

    /*
         *
       * *
     * * *
   * * * *

    */

