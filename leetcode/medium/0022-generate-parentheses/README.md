# Generate Parentheses

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given `n` pairs of parentheses, write a function to *generate all combinations of well-formed parentheses*.

 

Original
Java
 **Example 1:** 

```
Input: n = 3
Output: ["((()))","(()())","(())()","()(())","()()()"]

```

 **Example 2:** 

```
Input: n = 1
Output: ["()"]

```

 

 **Constraints:** 

- `1 <= n <= 8`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 23.11%)  
**Memory:** 44.4 MB (beats 27.31%)  
**Submitted:** 2026-12-29T18:09:25.493Z  

```java
class Solution {
    public List<String> generateParenthesis(int n) {
      List<String> list=new ArrayList<>();
      solve(n,0,0,"",list);
      return list;
    }
    static void solve(int n,int op,int clo,String cu,List<String>list) {
    //   int op=0;
    //    int clo=0;
    if(cu.length()==2*n) {
        list.add(cu);
        // return cu;
    }
       if(op<n) {
        solve(n,op+1,clo,cu+"(",list);
       }
       if(clo<op) {
        solve(n,op,clo+1,cu+")",list);
       }
    } 
}
```

---

[View on LeetCode](https://leetcode.com/problems/generate-parentheses/)