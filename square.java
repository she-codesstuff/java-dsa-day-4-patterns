package patterns;

import java.util.Scanner;

public class square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i<=n;i++){ // how many lines will be there
            for(int j =1;j<=n;j++) { // how many stars will be printed in each line
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}

