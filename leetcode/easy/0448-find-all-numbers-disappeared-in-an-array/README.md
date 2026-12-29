# Find All Numbers Disappeared in an Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `nums` of `n` integers where `nums[i]` is in the range `[1, n]`, return *an array of all the integers in the range* `[1, n]` *that do not appear in* `nums`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [4,3,2,7,8,2,3,1]
Output: [5,6]

```

 **Example 2:** 

```
Input: nums = [1,1]
Output: [2]

```

 

 **Constraints:** 

- `n == nums.length`
- `1 <= n <= 105`
- `1 <= nums[i] <= n`

 

 **Follow up:** Could you do it without extra space and in `O(n)` runtime? You may assume the returned list does not count as extra space.

## Solution

**Language:** Java  
**Runtime:** 26 ms (beats 8.34%)  
**Memory:** 70.8 MB (beats 33.41%)  
**Submitted:** 2026-12-29T16:55:30.363Z  

```java
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> l1=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=1;i<nums.length;i++) {
        int prev=nums[i-1];
        int curr=nums[i];
        if(curr-prev>1) {
             for(int j=prev+1;j<curr;j++) {
                l1.add(j);
             }
        }
          
    }
    for(int j=nums[nums.length-1]+1;j<=nums.length;j++) {
        l1.add(j);
    }
    for(int j=1;j<nums[0];j++) {
        l1.add(j);
    }
    return l1;
    }
}
    // static int solve(int[] nums,int n,int ind) {
    //     //base condition
    //     if(ind==n) {
    //         return -1;
    //     }

    //      solve(nums,n,ind+1);
    // }

```

---

[View on LeetCode](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/)