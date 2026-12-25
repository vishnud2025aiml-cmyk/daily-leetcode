class Solution {
    public int maxSum(int[] nums) {
        Map<Integer,List<Integer>> mp=new HashMap<>();
        for(int n:nums){
            int max=0;
            int d=1;
            while(d<=n){
                max=Math.max(max,(n/d)%10);
                d*=10;
            }
            if(!mp.containsKey(max)){
                mp.put(max,new ArrayList<>());
            }
            mp.get(max).add(n);   
        }
        
        int res=-1;
        for(int key:mp.keySet()){
            List<Integer> ans=mp.get(key);
            int sum=0;
            if(ans.size()>1){
                Collections.sort(ans);
                int len=ans.size();
                res=Math.max(res,ans.get(len-1)+ans.get(len-2));
            }
        }
        return res;
    }
}