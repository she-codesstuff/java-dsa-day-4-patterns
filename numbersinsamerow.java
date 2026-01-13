package patterns;

import java.util.Scanner;

public class numbersinsamerow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int digits = sc.nextInt();

        for(int i = 1;i<=digits;i++){
            for(int j = 1;j<=digits;j++){
                System.out.print(i+" ");

            }
            System.out.println();
        }
    }
}
