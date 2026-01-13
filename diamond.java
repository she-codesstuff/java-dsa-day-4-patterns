package patterns;

import java.util.Scanner;

public class diamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int nsp = n - 1;
        int nst = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= nsp; j++) {//lines
                System.out.print(" " + " ");//spaces
            }
            for (int j = 1; j <= nst; j++) {
                System.out.print("*" + " ");
            }

            nsp--;
            nst += 2;
            System.out.println();
        }

        nsp = 1;
        nst = 2 * n - 3;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= nsp; j++) {//lines
                System.out.print(" " + " ");//spaces
            }
            for (int j = 1; j <= nst; j++) {
                System.out.print("*" + " ");
            }

            nsp++;
            nst -= 2;
            System.out.println();
        }


    }
}
/* for starting pyramid
nsp = n-1 to nsp --
nst = 1 to nst +=2

for down pyramid
nsp = 1 to nsp --
nst = 2n-3 to nst -=2

 */