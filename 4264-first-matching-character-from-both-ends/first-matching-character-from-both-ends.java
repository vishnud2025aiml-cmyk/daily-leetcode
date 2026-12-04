class Solution {
    public int firstMatchingIndex(String s) {
        int l=0;
        int r=s.length()-1;
        while(l<=r){
            char ch1=s.charAt(l);
            char ch2=s.charAt(r);
            if(ch1==ch2){
                return l;
            }
            l++;
            r--;
        }
        return -1;
    }
}