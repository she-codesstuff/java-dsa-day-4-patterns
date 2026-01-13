package patterns;

import java.util.Scanner;

public class alphabetsintriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1;i<=n;i++){
            for(int j = 1;j <= i;j++){
                System.out.print((char)('a' +i-1)+" ");
            }
            System.out.println();
        }
    }
}
