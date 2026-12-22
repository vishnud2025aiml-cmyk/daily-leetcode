class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        List<Integer> ans=new ArrayList<>();
        int count=0;
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                ans.add(freq[i]);
                count++;
            }
        }

        if(count<=k){
            return 0;
        }

        Collections.sort(ans);
        int res=0;

        for(int i=0;i<ans.size();i++){
            if(count<=k){
                break;
            }
            res+=ans.get(i);
            count--;
        }
        return res;

    }
}