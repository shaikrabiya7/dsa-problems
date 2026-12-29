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