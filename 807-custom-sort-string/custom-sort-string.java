class Solution {
    public String customSortString(String order, String s) {
        int[] freq=new int[26];

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        String res="";
        for(int i=0;i<order.length();i++){
            char ch=order.charAt(i);
            if(freq[ch-'a']!=0){
                res+=String.valueOf(ch).repeat(freq[ch-'a']); 
                freq[ch-'a']=0;
            }
        }
        for(int i=0;i<26;i++){
            if(freq[i]!=0){
                res+=String.valueOf((char) (i+'a')).repeat(freq[i]);
            }
        }
        return res;
    }
}