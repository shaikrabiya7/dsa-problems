# FLOW007 - Rating 420

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Reverse The Number

Given an Integer **N**, write a program to reverse it.

### Input

The first line contains an integer **T**, total number of testcases. Then follow **T** lines, each line contains an integer **N**.

### Output

For each test case, display the reverse of the given number **N**, in a new line.

### Constraints
- 1 **≤** **T** **≤** 1000
- 1 **≤** **N** **≤** 1000000
### Sample 1:
Input
Output
```
4
12345
31203
2123
2300
```
```
54321
30213
3212
32
```

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T14:34:43.232Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            int rev = 0;

            while (N > 0) {
                rev = rev * 10 + (N % 10);
                N /= 10;
            }

            System.out.println(rev);
        }
        sc.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/FLOW007)