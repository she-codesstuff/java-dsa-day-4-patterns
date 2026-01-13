package patterns;
import java.util.Scanner;
public class flippedtriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        for(int i = n;i>0;i-- ){
//            for(int j = 1;j<=i;j++){
//                System.out.print("*"+" ");
//            }
//            System.out.println();
//        }
        for(int i = 1; i <= n;i++ ){
            for(int j = 1;j<=n+1-i;j++){
               /*for stars
                System.out.print("*"+" ");
                */
               /*for numbers
                System.out.print(j+" ");
                */
                /* for alphabets
                System.out.print((char)('a'+j-1)+" ");
            */
                /* for alphabets in rows*/
                System.out.print(((char)('A'+i-1)+" "));

            }
            System.out.println();
        }

    }
}/*j is from i to n+1-i*/
