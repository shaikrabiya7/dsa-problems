# Subsets

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` of **unique** elements, return *all possible* *subsets* *(the power set)*.

The solution set **must not** contain duplicate subsets. Return the solution in **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3]
Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]

```

 **Example 2:** 

```
Input: nums = [0]
Output: [[],[0]]

```

 

 **Constraints:** 

- `1 <= nums.length <= 10`
- `-10 <= nums[i] <= 10`
- All the numbers of `nums` are **unique**.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 98.85%)  
**Memory:** 43.7 MB (beats 33.97%)  
**Submitted:** 2026-12-29T19:04:14.865Z  

```java
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>>nex=new ArrayList<>();
        solve(0,nums,0,new ArrayList<>(),nex);
        return nex;

    }
    static void solve(int ind,int[] nums,int n,List<Integer>pr,List<List<Integer>>nex) {
        // base condition
        if(ind==nums.length) {
            nex.add(new ArrayList<>(pr));
            return;
        }
        // choosing the elements from index 1 to n and reached its goal and at last index we have to do the backtracking so we have to remove the elements
        pr.add(nums[ind]);
        solve(ind+1,nums,n,pr,nex);

        pr.remove(pr.size()-1);
        solve(ind+1,nums,n,pr,nex);


    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/subsets/)