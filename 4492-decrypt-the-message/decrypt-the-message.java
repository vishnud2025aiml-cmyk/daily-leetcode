class Solution {
    public String decryptMessage(String s) {
        String[] str=s.split(" ");
        StringBuilder res=new StringBuilder();
        for(String word:str){
            StringBuilder ans=new StringBuilder();
            String[] check=word.split("#");
            int val=Integer.parseInt(check[1])%26;
            for(int i=0;i<check[0].length();i++){
                char ch=check[0].charAt(i);
                ans.append((char) ('a'+(ch-'a'-val+26)%26));
            }
            if(res.length()>0){
                res.append(" ");
            }
            res.append(ans);
            
        }
        return res.toString();
    }
}