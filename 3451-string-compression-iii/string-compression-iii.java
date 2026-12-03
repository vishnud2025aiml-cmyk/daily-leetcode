class Solution {
    public String compressedString(String word) {
        StringBuilder res=new StringBuilder();
        char prev=word.charAt(0);
        int count=1;
        for(int i=1;i<word.length();i++){
            char ch=word.charAt(i);
            if(ch==prev){
                count++;
                if(count==9){
                    res.append(count);
                    res.append(prev);
                    count=0;
                }
            }
            
            else{
               if(count>0){
                res.append(count);
                res.append(prev);
               }
               prev=ch;
               count=1;
            }    
        }
        
        if(count>=1){
            res.append(count);
            res.append(prev);
        }

        return res.toString();
    }
}