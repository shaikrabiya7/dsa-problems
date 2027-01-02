class Solution {
    public int secondHighest(String s) {
        int f=-1;
        int l=-1;
         for(char c:s.toCharArray()) {
            if(Character.isDigit(c)) {
                int ch=c-'0';
                if(ch>f) {
                    l=f;
                    f=ch;
                }
                else if(ch<f && ch>l) {
                    l=ch;
                }
            }
         }
         return l;
        
    }
}