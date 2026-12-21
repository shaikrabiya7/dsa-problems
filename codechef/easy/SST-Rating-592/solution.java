import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            int A = sc.nextInt();
            int B = sc.nextInt();

            int v1 = 10 * A;
            int v2 = 5 * B;

            if (v1 > v2) {
                System.out.println("FIRST");
            } else if (v2 > v1) {
                System.out.println("SECOND");
            } else {
                System.out.println("ANY");
            }
        }
        sc.close();
    }
}