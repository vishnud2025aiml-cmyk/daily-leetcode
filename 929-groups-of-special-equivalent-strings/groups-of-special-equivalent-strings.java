class Solution {
    public int numSpecialEquivGroups(String[] words) {
        Set<String> res=new HashSet<>();
        for(String word:words){
            int[] odd=new int[26];
            int[] even=new int[26];
            for(int i=0;i<word.length();i++){
                char ch=word.charAt(i);
                if(i%2==0){
                    even[ch-'a']++;
                }
                else{
                    odd[ch-'a']++;
                }
            }
            String ans=Arrays.toString(odd)+Arrays.toString(even);
            res.add(ans);
        }
        return res.size();
    }
}