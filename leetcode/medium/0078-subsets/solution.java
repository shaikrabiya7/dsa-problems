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