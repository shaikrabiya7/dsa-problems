# Non-decreasing Subsequences

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums`, return *all the different possible non-decreasing subsequences of the given array with at least two elements*. You may return the answer in **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums = [4,6,7,7]
Output: [[4,6],[4,6,7],[4,6,7,7],[4,7],[4,7,7],[6,7],[6,7,7],[7,7]]

```

 **Example 2:** 

```
Input: nums = [4,4,3,2,1]
Output: [[4,4]]

```

 

 **Constraints:** 

- `1 <= nums.length <= 15`
- `-100 <= nums[i] <= 100`

## Solution

**Language:** Java  
**Runtime:** 52 ms (beats 5.04%)  
**Memory:** 53.1 MB (beats 15.90%)  
**Submitted:** 2026-12-25T16:37:15.246Z  

```java
class Solution {
    public List<List<Integer>> findSubsequences(int[] nums) {
        int n=nums.length;
         List<List<Integer>> ans=new ArrayList<>();
         Set<List<Integer>> set = new HashSet<>();
        for(int m=1;m<(1<<n);m++) {
            ArrayList<Integer> subs=new ArrayList<>();
            for(int bpos=0;bpos<n;bpos++) {
                if((m&(1<<bpos))!=0) {
                    subs.add(nums[bpos]);
                }
            }
                boolean rsub=true;
                if(subs.size()<2) {
                rsub=false;
                }

                for(int i=1;i<subs.size();i++) {
                    if(subs.get(i-1)>subs.get(i)) {
                        rsub=false;
                        break;
                    }
                }
                if(rsub) {
                    set.add(subs);
                }
        }
            ans.addAll(set);
        
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/non-decreasing-subsequences/)