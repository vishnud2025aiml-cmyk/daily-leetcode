class Solution {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
        Map<Character,Integer> mp=new HashMap<>();
        Map<String,Integer> res=new HashMap<>();
        int left=0;
        int max=0;

        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            mp.put(ch,mp.getOrDefault(ch,0)+1);

            while(mp.size()>maxLetters || (right-left+1>maxSize)){
                char c=s.charAt(left);
                mp.put(c,mp.getOrDefault(c,0)-1);
                if(mp.get(c)==0){
                    mp.remove(c);
                }
                left++;
            }
            int len=right-left+1;
            for(int i=minSize;i<=Math.min(maxSize,len);i++){
                String ans=s.substring(right-i+1,right+1);
                res.put(ans,res.getOrDefault(ans,0)+1);
            }
        }
        for(String key:res.keySet()){
            max=Math.max(max,res.get(key));
        }
        return max;
    }
}