class Solution {
    public long maximumImportance(int n, int[][] roads) {
        long res=0;
        int[] city=new int[n];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(b[1],a[1]));
        for(int[] x:roads){
            int u=x[0];
            int v=x[1];
            city[u]++;
            city[v]++;
        }
        for(int i=0;i<n;i++){
            pq.add(new int[]{i,city[i]});
        }
        int val=n;
        while(!pq.isEmpty()){
            int[] ans=pq.poll();
            city[ans[0]]=val--;
        }

        for(int[] x:roads){
            res+=city[x[0]]+city[x[1]];
        }

        return res;

    }
}