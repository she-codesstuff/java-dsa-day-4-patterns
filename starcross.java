package patterns;

import java.util.Scanner;

public class starcross {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        for (int i = 1; i <= m; i++) {
            //only take odd input
            for (int j = 1; j <= n; j++) {
                if (i == j||j == n+1-i) System.out.print("* ");
                else System.out.print("# ");
            }
                System.out.println();

        }
    }
}