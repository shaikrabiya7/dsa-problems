# Maximum Number of Vowels in a Substring of Given Length

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s` and an integer `k`, return *the maximum number of vowel letters in any substring of* `s` *with length* `k`.

 **Vowel letters** in English are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

 

Original
Java
 **Example 1:** 

```
Input: s = "abciiidef", k = 3
Output: 3
Explanation: The substring "iii" contains 3 vowel letters.

```

 **Example 2:** 

```
Input: s = "aeiou", k = 2
Output: 2
Explanation: Any substring of length 2 contains 2 vowels.

```

 **Example 3:** 

```
Input: s = "leetcode", k = 3
Output: 2
Explanation: "lee", "eet" and "ode" contain 2 vowels.

```

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s` consists of lowercase English letters.
- `1 <= k <= s.length`

## Solution

**Language:** Java  
**Runtime:** 12 ms (beats 83.68%)  
**Memory:** 46.1 MB (beats 23.84%)  
**Submitted:** 2026-12-27T18:10:49.491Z  

```java
class Solution {
    public int maxVowels(String s, int k) {
        int c=0,max=0;
        for(int i=0;i<k;i++) {
            char ch=s.charAt(i);
            if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u') {
                c++;
            }
        }
        max=c;
            for(int i=k;i<s.length();i++) {
                char ch1=s.charAt(i-k);
                   if(ch1=='a'|| ch1=='e'||ch1=='i'||ch1=='o'||ch1=='u') {
                   c--;

            }
            char ch2=s.charAt(i);
                if(ch2=='a'|| ch2=='e'||ch2=='i'||ch2=='o'||ch2=='u') {
                    c++;
        }
            
            max=Math.max(max,c);
            }
            return max;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/)