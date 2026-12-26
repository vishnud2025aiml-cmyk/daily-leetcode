class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] check=new int[101];
        Arrays.fill(check,-1);
        for(int x:bulbs){
            if(check[x]==-1){
                check[x]=1;
            }
            else if(check[x]==1){
                check[x]=0;
            }
            else{
                check[x]=1;
            }
        }
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<=100;i++){
            if(check[i]==1){
                res.add(i);
            }
        }
        return res;
    }
}