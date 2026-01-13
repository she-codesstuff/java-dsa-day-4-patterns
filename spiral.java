package patterns;

import java.util.Scanner;

import static java.lang.Math.min;

public class spiral {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= 2*n-1 ; i++) {
            for (int j = 1; j <= 2*n-1; j++) {
                int a = i,b=j;
                if(i>n) a = 2*n-i;
                if(j>n) b = 2*n-j;
                System.out.print(min(a, b)+" ");
            }
            System.out.println();
        }
    }
}
/*
11111
12222
12333
12344
12345
*/
/*minimum of 2 numbers*/

/* concept of fake values means see 5th column
will be same as 3rd column*/
