class Solution {
    public int[] numsSameConsecDiff(int n, int k) {
        int[] arr={0,1,2,3,4,5,6,7,8,9};
        StringBuilder str=new StringBuilder();
        List<Integer> ans=new ArrayList<>();
        backtrack(n,k,arr,str,ans);
        int[] res=new int[ans.size()];
        for(int i=0;i<ans.size();i++){
            res[i]=ans.get(i);
        }
        return res;
    }

    public void backtrack(int n,int k,int[] arr,StringBuilder str,List<Integer> ans){
        if(str.length()==n){
            ans.add(Integer.parseInt(str.toString()));
            return ;
        }
        for(int i=0;i<arr.length;i++){
            str.append(arr[i]);
            if(str.charAt(0)!='0'){
                if(str.length()>=2){
                    int val1=str.charAt(str.length()-2)-'0';
                    int val2=str.charAt(str.length()-1)-'0';
                    if(Math.abs(val1-val2)==k){
                       backtrack(n,k,arr,str,ans);
                    }
                }
                else{
                    backtrack(n,k,arr,str,ans);
                }
            }
            str.deleteCharAt(str.length()-1);
        }
    }

}