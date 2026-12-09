class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character,Set<Character>> mp=new HashMap<>();
        for(char[] arr:mappings){
            char ch1=arr[0];
            char ch2=arr[1];
            Set<Character> st=mp.getOrDefault(ch2,new HashSet<>());
            st.add(ch1);
            mp.put(ch2,st);
        }

        int n =s.length();
        int m=sub.length();
        for(int i=0;i<=n-m;i++){
            for(int j=0;j<=m;j++){
                if(j==m){
                    return true;
                }
                if(s.charAt(i+j)==sub.charAt(j)){
                    continue;
                }
                Set<Character> st=mp.getOrDefault(s.charAt(i+j),new HashSet<>());
                if(!st.contains(sub.charAt(j))){
                    break;
                }
            }
        }
        return false;
    }
}