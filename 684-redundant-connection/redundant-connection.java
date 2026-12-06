class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=edges.length;i++){
            adj.add(new ArrayList<>());
        }

        int[] res=new int[2];

        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];

            Queue<Integer> q=new LinkedList<>();
            boolean[] visited=new boolean[edges.length+1];
            q.add(u);
            visited[u]=true;
            boolean cycle=false;
            while(!q.isEmpty()){
                int curr=q.poll();
                if(curr==v){
                    cycle=true;  
                    break;
                }
                for(int nei:adj.get(curr)){
                    if(!visited[nei]){
                        q.add(nei);
                        visited[nei]=true;
                    }
                }
            }
            if(cycle){
                res=edges[i];
            }
            else{
                adj.get(u).add(v);
                adj.get(v).add(u);
            }
        }
        
        return res;

    }
}