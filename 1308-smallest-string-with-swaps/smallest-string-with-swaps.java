class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        char[] arr=s.toCharArray();

        List<List<Integer>> adj=new ArrayList<>();

        for(int i=0;i<s.length();i++){
            adj.add(new ArrayList<>());
        }
        
        for(int i=0;i<pairs.size();i++){
            int u=pairs.get(i).get(0);
            int v=pairs.get(i).get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited=new boolean[s.length()+1];

        for(int i=0;i<s.length();i++){
            if(!visited[i]){
                Queue<Integer> q=new LinkedList<>();
                List<Integer> indices=new ArrayList<>();
                List<Character> chars=new ArrayList<>();
                q.add(i);
                visited[i]=true;
                while(!q.isEmpty()){
                    int curr=q.poll();
                    indices.add(curr);
                    chars.add(arr[curr]);
                    for(int nei:adj.get(curr)){
                        if(!visited[nei]){
                            q.add(nei);
                            visited[nei]=true;
                        }
                    }
                }
                Collections.sort(indices);
                Collections.sort(chars);
                for(int j=0;j<indices.size();j++){
                    arr[indices.get(j)]=chars.get(j);
                }
            }
        }
        return new String(arr);
    }
}