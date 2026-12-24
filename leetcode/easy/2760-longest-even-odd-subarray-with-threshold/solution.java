class Solution {
    public int longestAlternatingSubarray(int[] nums, int threshold) {
    //    int l=0;
      int n=nums.length;
       int res=0;
        for(int i=0;i<nums.length;i++) {
           if(nums[i]%2==0&&nums[i]<=threshold) {
            int j=i+1;
            while(j<n&& (nums[j]%2!=nums[j-1]%2) && nums[j]<=threshold) {
               j++; 
            }
            
            res=Math.max(res,j-i);
           }
        //    else continue;
        }
        return res;

    }
}