class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> s=new HashSet<>();
        for(int x:nums){
            s.add(x);
        }
        for(int n:nums){
            int reversed=0;
            int res=n;
            while(n>0){
                int digit=n%10;
                reversed=reversed*10+digit;
                n/=10;
            }
            if(!s.contains(reversed)){
                return res;
            }
        }
        return -1;
    }
}