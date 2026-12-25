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