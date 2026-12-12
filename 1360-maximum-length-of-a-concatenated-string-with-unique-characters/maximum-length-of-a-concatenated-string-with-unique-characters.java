class Solution {
    public int max=0;
    public int maxLength(List<String> arr) {
        StringBuilder str=new StringBuilder();
        backtrack(0,arr,str);
        return max;
    }

    public void backtrack(int idx,List<String> arr,StringBuilder str){
        if(str.length()>max){
            max=str.length();
        }
        if(idx==arr.size()){
            return ;
        }
        for(int i=idx;i<arr.size();i++){
            String word=arr.get(i);
            str.append(word);
            if(check(str.toString())){
                backtrack(i+1,arr,str);
            }
            str.delete(str.length()-word.length(),str.length());
        }
    }

    public boolean check(String str){
        int[] freq=new int[26];
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            freq[ch-'a']++;
            if(freq[ch-'a']>1){
                return false;
            }
        }
        return true;
    }

}