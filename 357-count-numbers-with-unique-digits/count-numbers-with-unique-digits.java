class Solution {
    public int count=0;
    public int countNumbersWithUniqueDigits(int n) {
        if(n==0){
            return 1;
        }
        int[] arr={0,1,2,3,4,5,6,7,8,9};
        Set<Integer> set=new HashSet<>();
        StringBuilder s=new StringBuilder();
        backtrack(n,arr,set,s);
        return count;
    }
    public void backtrack(int n,int[] arr,Set<Integer> set,StringBuilder s){
        if(s.length()>0 && (s.charAt(0)!='0' || s.length()==1)){
            count++;
        }
        if(s.length()==n){
            return ;
        }

        for(int i=0;i<arr.length;i++){
            int val=arr[i];
            if(!set.contains(val)){
                set.add(val);
                s.append(val);
                backtrack(n,arr,set,s);
                set.remove(val);
                s.deleteCharAt(s.length()-1);
            }
        }
    }
}