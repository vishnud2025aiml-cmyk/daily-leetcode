class Solution {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        List<List<Integer>> res=new ArrayList<>();
        int[][] board=new int[8][8];
        for(int i=0;i<8;i++){
            Arrays.fill(board[i],-1);
        }
        for(int[] arr:queens){
            int u=arr[0];
            int v=arr[1];
            board[u][v]=1;
        }
        int[][] dir={{-1, 0},{1, 0},{0, -1},{0, 1},{-1, -1},{1, 1},{1, -1},{-1, 1}};

        for(int[] arr:dir){
            int u=king[0];
            int v=king[1];
            while(safe(u,v,board)){
                if(board[u][v]==1){
                    List<Integer> ans=new ArrayList<>();
                    ans.add(u);
                    ans.add(v);
                    res.add(ans);
                    break;
                }
                u+=arr[0];
                v+=arr[1];
            }
        }
        return res;
    }
    public boolean safe(int x,int y,int[][] board){
        if(x>=0 && x<board.length && y>=0 && y<board[0].length){
            return true;
        }
        return false;
    }
}