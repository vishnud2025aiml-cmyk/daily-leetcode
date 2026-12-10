class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }

        for(int i=0;i<operations.length;i++){
            int x=operations[i][0];
            int y=operations[i][1];
            if(mp.containsKey(x)){
                int idx=mp.get(x);
                nums[idx]=y;
                mp.remove(x);
                mp.put(y,idx);
            }
            
        }
        return nums;

    }
}