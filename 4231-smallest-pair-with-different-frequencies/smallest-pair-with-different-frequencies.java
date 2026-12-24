class Solution {
    public int[] minDistinctFreqPair(int[] nums) {
        int[] freq=new int[101];
        int min=Integer.MAX_VALUE;
        for(int x:nums){
            freq[x]++;
            min=Math.min(min,x);
        }
        int val=min;
        int count=freq[min];
        for(int i=1;i<101;i++){
            if(freq[i]!=0 && count!=freq[i]){
                return new int[]{val,i};
            }
        }
        return new int[]{-1,-1};
    }
}