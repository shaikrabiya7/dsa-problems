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
