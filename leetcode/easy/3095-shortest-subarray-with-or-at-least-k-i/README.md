# Shortest Subarray With OR at Least K I

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array `nums` of **non-negative** integers and an integer `k`.

An array is called **special** if the bitwise `OR` of all of its elements is **at least** `k`.

Return *the length of the **shortest** **special** **non-empty** subarray of* `nums`, *or return* `-1` *if no special subarray exists*.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,2,3], k = 2

 **Output:** 1

 **Explanation:** 

The subarray `[3]` has `OR` value of `3`. Hence, we return `1`.

Note that `[2]` is also a special subarray.

 **Example 2:** 

 **Input:** nums = [2,1,8], k = 10

 **Output:** 3

 **Explanation:** 

The subarray `[2,1,8]` has `OR` value of `11`. Hence, we return `3`.

 **Example 3:** 

 **Input:** nums = [1,2], k = 0

 **Output:** 1

 **Explanation:** 

The subarray `[1]` has `OR` value of `1`. Hence, we return `1`.

 

 **Constraints:** 

- `1 <= nums.length <= 50`
- `0 <= nums[i] <= 50`
- `0 <= k < 64`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 43.8 MB (beats 35.37%)  
**Submitted:** 2026-12-24T21:01:22.616Z  

```java
class Solution {
    public int minimumSubarrayLength(int[] nums, int k) {
       int ans=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++) {
             int or=0;
             for(int j=i;j<nums.length;j++) {
                or|=nums[j];
                if(or>=k) {
                    ans=Math.min(ans,j-i+1);
                }
             }

        }
        if(ans==Integer.MAX_VALUE) {
            return -1;
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-i/)