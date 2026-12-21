class Solution {
    public int numWaterBottles(int n, int Ex) {
        int res=n;
        while(n>=Ex){
            int ans=n/Ex;
            res+=ans;
            n=ans+(n%Ex);
        }   
        return res;
    }
}