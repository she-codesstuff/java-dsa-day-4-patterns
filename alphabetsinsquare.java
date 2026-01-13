package patterns;

import java.util.Scanner;

public class alphabetsinsquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int digits = sc.nextInt();
        for(int i = 1;i<=digits;i++){
            for(int j = 0;j<digits;j++){
                /*for capital*/
//                System.out.print((char)(j+64)+" ");
                /* for small*/
                System.out.print((char)('a'+j)+" ");
            }
            System.out.println();
        }
    }
}
