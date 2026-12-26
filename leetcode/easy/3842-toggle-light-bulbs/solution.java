class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       boolean[] on=new boolean[101];
       for(int bu:bulbs) {
        on[bu]=!on[bu];
       } 
       List<Integer> res=new ArrayList<>();
       for(int bu=1;bu<=100;bu++) {
        if(on[bu]) {
            res.add(bu);
        }

       }
       return res;
    }
}