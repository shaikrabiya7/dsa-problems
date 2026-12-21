import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            int X = sc.nextInt();

            int needed = Math.max(0, N - X);
            int packets = (needed + 3) / 4;
            System.out.println(packets);
        }
        sc.close();
    }
}