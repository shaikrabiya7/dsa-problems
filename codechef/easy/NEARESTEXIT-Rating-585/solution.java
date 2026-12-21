import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            int X = sc.nextInt();

            if (X - 1 < 100 - X) {
                System.out.println("LEFT");
            } else {
                System.out.println("RIGHT");
            }
        }
        sc.close();
    }
}