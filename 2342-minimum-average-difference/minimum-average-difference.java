class Solution {
    public int minimumAverageDifference(int[] nums) {
        int res=0;
        long total=0;
        for(int x:nums){
            total+=x;
        }

        int n=nums.length;
        long val=0;
        int count=1;
        long max=Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            val+=nums[i];
            long rightAvg=(i==n-1)?0:((total-val)/(n-count));
            long check=Math.abs((val/count) - rightAvg);
            if(check<max){
                max=check;
                res=i;
            }
            count++;
        }
        return res;

    }
}