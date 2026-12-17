class Solution {
    public int[] decimalRepresentation(int n) {
        List<Integer> ans=new ArrayList<>();
        int mul=1;
        while(n>0){
            if(n%10!=0){
                ans.add((n%10)*mul);
            }
            mul*=10;
            n/=10;
        }
        int[] res=new int[ans.size()];
        int index=0;
        for(int i=ans.size()-1;i>=0;i--){
            res[index++]=ans.get(i);
        }
         
        return res;
    }
}