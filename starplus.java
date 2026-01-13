package patterns;

import java.util.Scanner;

public class starplus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        for(int i = 1; i<=m;i++){
            for(int j = 1;j<=n;j++ ){
                if(i == m - (m / 2)||j == n -(n/2) )
                    System.out.print("* ");
                else System.out.print("  ");
            }

            System.out.println();
        }
    }
} //mid = (n/2)+1
