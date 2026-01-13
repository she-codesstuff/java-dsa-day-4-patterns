package patterns;

import java.util.Scanner;

public class rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
           int row = sc.nextInt();
           int coloumn = sc.nextInt();
           for(int i = 1; i<=row;i++){ // how many lines will be there
               for(int j =1;j<=coloumn;j++) { // how many stars will be printed in each line
                   System.out.print("* ");
               }
               System.out.println();
           }

    }
}
