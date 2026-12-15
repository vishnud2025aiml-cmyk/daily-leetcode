class Solution {
    public int x1;
    public int y1;
    public int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n=land[0].length;
        boolean[][] visited=new boolean[m][n];
        List<int[]> ans=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1 && !visited[i][j]){
                    x1=i;
                    y1=j;
                    dfs(i,j,land,visited);
                    ans.add(new int[]{i,j,x1,y1});
                }
            }
        }

        int[][] res=new int[ans.size()][4];
        for(int i=0;i<ans.size();i++){
            res[i][0]=ans.get(i)[0];
            res[i][1]=ans.get(i)[1];
            res[i][2]=ans.get(i)[2];
            res[i][3]=ans.get(i)[3];
        }
        return res;

    }
    public void dfs(int x,int y,int[][] land,boolean[][] visited){
        if(!safe(x,y,land)){
            return ;
        }
        if(land[x][y]==0 || visited[x][y]){
            return ;
        }
        x1=Math.max(x1,x);
        y1=Math.max(y1,y);
        visited[x][y]=true;
        dfs(x-1,y,land,visited);
        dfs(x+1,y,land,visited);
        dfs(x,y-1,land,visited);
        dfs(x,y+1,land,visited);
    }
    public boolean safe(int x,int y,int[][] land){
        if(x>=0 && x<land.length && y>=0 && y<land[0].length){
            return true;
        }
        return false;
    }
}